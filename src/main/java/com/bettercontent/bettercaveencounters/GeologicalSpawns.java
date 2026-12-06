package com.bettercontent.bettercaveencounters;

import net.minecraftforge.event.TagsUpdatedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Publish rock tags for Director selection. Ordinary monster spawning is not BCE-owned. */
public final class GeologicalSpawns {
    private GeologicalSpawns() {}

    @SubscribeEvent public static void tagsUpdated(TagsUpdatedEvent event) {
        if (event.getUpdateCause() == TagsUpdatedEvent.UpdateCause.SERVER_DATA_LOAD)
            GeologicalRegistry.INSTANCE.publishBoundTags();
    }
}
