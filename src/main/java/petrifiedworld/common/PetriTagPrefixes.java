package petrifiedworld.common;

import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.ToolProperty;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;

public class PetriTagPrefixes {

    public static TagPrefix AXE_HEAD;
    public static TagPrefix KNIFE_HEAD;
    public static TagPrefix HOE_HEAD;
    public static TagPrefix PICKAXE_HEAD;
    public static TagPrefix SHOVEL_HEAD;
    public static TagPrefix SHARP_STONE;

    public static void init() {
        AXE_HEAD = new TagPrefix("axe_head")
                .idPattern("%s_axe_head")
                .defaultTagPath("axe_heads/%s")
                .unformattedTagPath("axe_heads")
                .materialIconType(PetriIconTypes.AXE_HEAD)
                .unificationEnabled(true)
                .generateItem(true)
                .generationCondition(material -> {
                    ToolProperty toolProperty = material.getProperty(PropertyKey.TOOL);
                    return toolProperty != null && toolProperty.hasType(GTToolType.AXE);
                });

        KNIFE_HEAD = new TagPrefix("knife_head")
                .idPattern("%s_knife_head")
                .defaultTagPath("knife_heads/%s")
                .unformattedTagPath("knife_heads")
                .materialIconType(PetriIconTypes.KNIFE_HEAD)
                .unificationEnabled(true)
                .generateItem(true)
                .generationCondition(material -> {
                    ToolProperty toolProperty = material.getProperty(PropertyKey.TOOL);
                    return toolProperty != null && (toolProperty.hasType(GTToolType.KNIFE) || toolProperty.hasType(PetriToolType.SPEAR));
                });

        HOE_HEAD = new TagPrefix("hoe_head")
                .idPattern("%s_hoe_head")
                .defaultTagPath("hoe_heads/%s")
                .unformattedTagPath("hoe_heads")
                .materialIconType(PetriIconTypes.HOE)
                .unificationEnabled(true)
                .generateItem(true)
                .generationCondition(material -> {
                    ToolProperty toolProperty = material.getProperty(PropertyKey.TOOL);
                    return toolProperty != null && toolProperty.hasType(GTToolType.HOE);
                });

        PICKAXE_HEAD = new TagPrefix("axe_head")
                .idPattern("%s_axe_head")
                .defaultTagPath("axe_heads/%s")
                .unformattedTagPath("axe_heads")
                .materialIconType(PetriIconTypes.AXE_HEAD)
                .unificationEnabled(true)
                .generateItem(true)
                .generationCondition(material -> {
                    ToolProperty toolProperty = material.getProperty(PropertyKey.TOOL);
                    return toolProperty != null && toolProperty.hasType(GTToolType.AXE);
                });

        SHOVEL_HEAD = new TagPrefix("axe_head")
                .idPattern("%s_axe_head")
                .defaultTagPath("axe_heads/%s")
                .unformattedTagPath("axe_heads")
                .materialIconType(PetriIconTypes.AXE_HEAD)
                .unificationEnabled(true)
                .generateItem(true)
                .generationCondition(material -> {
                    ToolProperty toolProperty = material.getProperty(PropertyKey.TOOL);
                    return toolProperty != null && toolProperty.hasType(GTToolType.AXE);
                });
    }
}
