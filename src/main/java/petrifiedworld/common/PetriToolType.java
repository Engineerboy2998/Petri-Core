package petrifiedworld.common;

import com.gregtechceu.gtceu.api.item.tool.GTSwordItem;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;

import net.minecraftforge.common.ToolActions;

import petrifiedworld.PetrifiedWorld;

public class PetriToolType {

    public static GTToolType SPEAR;
    public static GTToolType HAMMERSTONE;

    public static void init() {
        SPEAR = GTToolType.builder("spear")
                .toolStats(builder -> builder.attacking()
                        .attackDamage(4.0f)
                        .attackSpeed(-2.6f)
                        .behaviors(SpearBehaviour.INSTANCE))
                .constructor(GTSwordItem::new)
                .toolClasses(GTToolType.SWORD)
                .defaultActions(ToolActions.DEFAULT_SWORD_ACTIONS)
                .materialAmount(7257600L)
                .modelLocation(PetrifiedWorld.id("item/tools/spear"))
                .build();
    }
}
