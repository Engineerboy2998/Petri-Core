package petrifiedworld.common;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.ToolProperty;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import petrifiedworld.PetrifiedWorld;

import java.util.List;

public class PetriMaterials {

    public static Material DILUTED_NITRIC_ACID;
    public static Material REVIVAL_FLUID;
    public static Material CRUSHED_GRAPE_MIXTURE;

    public static void init() {
        DILUTED_NITRIC_ACID = new Material.Builder(PetrifiedWorld.id("diluted_nitric_acid"))
                .fluid()
                .components(GTMaterials.NitricAcid, 1, GTMaterials.Water, 1)
                .colorAverage()
                .flags(MaterialFlags.DISABLE_DECOMPOSITION)
                .buildAndRegister();

        REVIVAL_FLUID = new Material.Builder(PetrifiedWorld.id("revival_fluid"))
                .fluid()
                .components(GTMaterials.Ethanol, 7, PetriMaterials.DILUTED_NITRIC_ACID, 3)
                .colorAverage()
                .flags(MaterialFlags.DISABLE_DECOMPOSITION)
                .buildAndRegister();

        CRUSHED_GRAPE_MIXTURE = new Material.Builder(PetrifiedWorld.id("crushed_grape_mixture"))
                .fluid()
                .color(0xdf00ef)
                .buildAndRegister();
    }

    private static void addTools(Material material, float speed, float damage, int durability, int harvestLevel, GTToolType[] tools) {
        material.setProperty(PropertyKey.TOOL, ToolProperty.Builder.of(speed, damage, durability, harvestLevel)
                .types(tools)
                .build());
    }

    public static void modify() {
        addTools(GTMaterials.Granite, 5, 3.3f, 123, 2, new GTToolType[]{GTToolType.AXE});
    }
}
