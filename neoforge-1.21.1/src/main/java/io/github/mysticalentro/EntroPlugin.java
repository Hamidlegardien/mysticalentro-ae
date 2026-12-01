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
 * block. The seed is made on the Infusion Altar with our own recipe (data/mysticalentro/recipe/seed/infusion).
 */
@MysticalAgriculturePlugin
public final class EntroPlugin implements IMysticalAgriculturePlugin {
    // Tier 6 is registered by Mystical Agradditions; it is looked up in onPostRegisterCrops.
    private static final ResourceLocation TIER_SIX = ResourceLocation.fromNamespaceAndPath("mysticalagradditions", "6");

    public static final Crop ENTRO = new Crop(
            ResourceLocation.fromNamespaceAndPath(MysticalEntro.MOD_ID, "entro"),
            CropTier.FIVE, // placeholder until tier 6 exists, see onPostRegisterCrops
            CropType.RESOURCE,
            new CropTextures(CropTextures.FLOWER_INGOT_BLANK, CropTextures.ESSENCE_GEM_BLANK),
            0x039B8F, // sampled from extendedae:textures/item/entro_crystal.png
            LazyIngredient.tag("c:gems/entro")); // ExtendedAE's tag for extendedae:entro_crystal

    @Override
    public void configure(PluginConfig config) {
        config.setModId(MysticalEntro.MOD_ID);
        // Infusion Altar only, with our 2 Netherite + 2 Entro recipe instead of MA's generated one.
        config.disableDynamicSeedCraftingRecipes();
        config.disableDynamicSeedInfusionRecipes();
    }

    @Override
    public void onRegisterCrops(ICropRegistry registry) {
        registry.register(ENTRO);
    }

    @Override
    public void onPostRegisterCrops(ICropRegistry registry) {
        // Same lazy assignment Mystical Customization uses for tiers added by other plugins.
        var tier = registry.getTierById(TIER_SIX);
        if (tier != null) ENTRO.setTier(tier);
    }
}
