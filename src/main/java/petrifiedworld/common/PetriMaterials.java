package petrifiedworld.common;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import petrifiedworld.PetrifiedWorld;

public class PetriMaterials {

    public static Material DILUTED_NITRIC_ACID;
    public static Material REVIVAL_FLUID;

    public static void register() {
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
    }
}
