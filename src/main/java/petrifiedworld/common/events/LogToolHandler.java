package petrifiedworld.common.events;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class LogToolHandler {

    @SubscribeEvent
    public void onHarvestCheck(PlayerEvent.HarvestCheck event) {
        if (event.getTargetBlock().is(BlockTags.LOGS)) {
            boolean hasAxe = event.getEntity()
                    .getMainHandItem()
                    .is(ItemTags.AXES);

            event.setCanHarvest(hasAxe);
        }
    }
}
