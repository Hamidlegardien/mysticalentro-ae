package io.github.mysticalentro;

import com.blakebr0.mysticalagriculture.api.IMysticalAgriculturePlugin;
import com.blakebr0.mysticalagriculture.api.MysticalAgriculturePlugin;
import com.blakebr0.mysticalagriculture.api.crop.Crop;
import com.blakebr0.mysticalagriculture.api.crop.CropTextures;
import com.blakebr0.mysticalagriculture.api.crop.CropTier;
import com.blakebr0.mysticalagriculture.api.crop.CropType;
import com.blakebr0.mysticalagriculture.api.lib.LazyIngredient;
import com.blakebr0.mysticalagriculture.api.lib.PluginConfig;
import com.blakebr0.mysticalagriculture.api.registry.ICropRegistry;
import net.minecraft.resources.ResourceLocation;

/**
 * Discovered by Mystical Agriculture through the annotation. MA registers the seeds, essence and crop
 * block, and generates the seed crafting/infusion/reprocessor recipes from the tier and material.
 */
@MysticalAgriculturePlugin
public final class EntroPlugin implements IMysticalAgriculturePlugin {
    // Tier 5 = 4 Entro Crystal + 4 Supremium Essence + Prosperity Seed Base, like every other tier 5 seed.
    public static final Crop ENTRO = new Crop(
            ResourceLocation.fromNamespaceAndPath(MysticalEntro.MOD_ID, "entro"),
            CropTier.FIVE,
            CropType.RESOURCE,
            new CropTextures(CropTextures.FLOWER_INGOT_BLANK, CropTextures.ESSENCE_GEM_BLANK),
            0x039B8F, // sampled from extendedae:textures/item/entro_crystal.png
            LazyIngredient.tag("c:gems/entro")); // ExtendedAE's tag for extendedae:entro_crystal

    @Override
    public void configure(PluginConfig config) {
        config.setModId(MysticalEntro.MOD_ID);
        // Infusion Altar only, even when a pack turns on MA's seedCraftingRecipes.
        config.disableDynamicSeedCraftingRecipes();
    }

    @Override
    public void onRegisterCrops(ICropRegistry registry) {
        registry.register(ENTRO);
    }
}
