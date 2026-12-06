package net.royling.LushScentedParadise.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;
import net.minecraftforge.fml.common.Mod;
import net.royling.LushScentedParadise.LushScentedParadise;
import net.royling.LushScentedParadise.Registry.ModItems;
import net.royling.LushScentedParadise.loot.AddItemModifier;

@Mod.EventBusSubscriber(modid = LushScentedParadise.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class GlobalLootModifiers extends GlobalLootModifierProvider {
    public GlobalLootModifiers(PackOutput output) {
        super(output, LushScentedParadise.MODID);
    }

    @Override
    protected void start() {
        add("phantom_lotus_koi_form_fishing",new AddItemModifier(new LootItemCondition[]{
                LootItemRandomChanceCondition.randomChance(0.1f).build(),
                new LootTableIdCondition.Builder(ResourceLocation.fromNamespaceAndPath("minecraft","gameplay/fishing/fish")).build()
        }, ModItems.PHANTOM_LOTUS_KOI.get()));
        add("glowpetal_pigfish_form_fishing",new AddItemModifier(new LootItemCondition[]{
                LootItemRandomChanceCondition.randomChance(0.1f).build(),

                new LootTableIdCondition.Builder(ResourceLocation.fromNamespaceAndPath("minecraft","gameplay/fishing/fish")).build()
        }, ModItems.GLOWPETAL_PIGFISH.get()));
    }
}
