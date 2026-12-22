package petrifiedworld.common;

import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconType;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.ToolProperty;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;

public class PetriTagPrefixes {
    public static TagPrefix AXE_HEAD;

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
    }
}
