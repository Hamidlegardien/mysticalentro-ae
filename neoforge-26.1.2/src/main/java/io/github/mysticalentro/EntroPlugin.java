package io.github.mysticalentro;

import com.blakebr0.mysticalagriculture.api.IMysticalAgriculturePlugin;
import com.blakebr0.mysticalagriculture.api.MysticalAgriculturePlugin;
import com.blakebr0.mysticalagriculture.api.crop.Crop;
import com.blakebr0.mysticalagriculture.api.crop.CropModels;
import com.blakebr0.mysticalagriculture.api.crop.CropTier;
import com.blakebr0.mysticalagriculture.api.crop.CropType;
import com.blakebr0.mysticalagriculture.api.lib.LazyIngredient;
import com.blakebr0.mysticalagriculture.api.lib.PluginConfig;
import com.blakebr0.mysticalagriculture.api.registry.ICropRegistry;
import net.minecraft.resources.Identifier;

/**
 * 26.1 port: MA 9 renamed CropTextures to CropModels and Minecraft renamed ResourceLocation to Identifier.
 * Otherwise identical to the 1.21.1 plugin.
 */
@MysticalAgriculturePlugin
public final class EntroPlugin implements IMysticalAgriculturePlugin {
    public static final Crop ENTRO = new Crop(
            Identifier.fromNamespaceAndPath(MysticalEntro.MOD_ID, "entro"),
            CropTier.FIVE,
            CropType.RESOURCE,
            new CropModels(CropModels.FLOWER_INGOT_BLANK, CropModels.ESSENCE_GEM_BLANK),
            0x039B8F, // sampled from extendedae:textures/item/entro_crystal.png
            LazyIngredient.tag("c:gems/entro"));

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
