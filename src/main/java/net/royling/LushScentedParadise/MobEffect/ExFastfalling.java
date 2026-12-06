package net.royling.LushScentedParadise.MobEffect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.royling.LushScentedParadise.LushScentedParadise;
import net.royling.LushScentedParadise.Registry.ModEffects;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Mod.EventBusSubscriber(modid = LushScentedParadise.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ExFastfalling extends MobEffect {
    // 摔落伤害阈值：fallDistance 超过 3.0 才会受到摔落伤害
    private static final float FALL_DAMAGE_THRESHOLD = 3.0F;
    // 落地后延迟清除该效果的 tick 数
    private static final int REMOVE_DELAY_TICKS = 5;
    // 记录「已从危险高度落地、等待清除」的实体及其剩余 tick 数
    private static final Map<UUID, Integer> PENDING_REMOVAL = new ConcurrentHashMap<>();

    public ExFastfalling() {
        super(MobEffectCategory.NEUTRAL, 0x5A1E1E);
        // buff 本身给加重力
        this.addAttributeModifier(ForgeMod.ENTITY_GRAVITY.get(), "e94cb864-8883-4a3a-959f-f0622da14cce", 0.15, AttributeModifier.Operation.ADDITION);
    }

    @Override
    public void applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        // 落地后的延迟清除倒计时
        if (!pLivingEntity.level().isClientSide()) {
            Integer remaining = PENDING_REMOVAL.get(pLivingEntity.getUUID());
            if (remaining != null) {
                remaining = remaining - 1;
                if (remaining <= 0) {
                    PENDING_REMOVAL.remove(pLivingEntity.getUUID());
                    pLivingEntity.removeEffect(ModEffects.FAST_FALLING.get());
                } else {
                    PENDING_REMOVAL.put(pLivingEntity.getUUID(), remaining);
                }
            }
        }
        super.applyEffectTick(pLivingEntity, pAmplifier);
    }

    @Override
    public void removeAttributeModifiers(LivingEntity entity, net.minecraft.world.entity.ai.attributes.AttributeMap attributeMap, int amplifier) {
        PENDING_REMOVAL.remove(entity.getUUID());
        super.removeAttributeModifiers(entity, attributeMap, amplifier);
    }

    @Override
    public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
        return true;
    }

    // 事件1：免疫摔落伤害
    @SubscribeEvent
    public static void onLivingFallImmune(LivingFallEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(ModEffects.FAST_FALLING.get())) {
            event.setDamageMultiplier(0.0f);
        }
    }

    // 事件2：从会造成摔伤的高度落地后，延迟 5 tick 清除整个 buff
    @SubscribeEvent
    public static void onLivingFallScheduleRemoval(LivingFallEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(ModEffects.FAST_FALLING.get())
                && !entity.level().isClientSide()
                && event.getDistance() > FALL_DAMAGE_THRESHOLD) {
            PENDING_REMOVAL.put(entity.getUUID(), REMOVE_DELAY_TICKS);
        }
    }
}
