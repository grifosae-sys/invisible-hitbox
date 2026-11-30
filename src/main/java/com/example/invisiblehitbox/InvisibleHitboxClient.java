package com.example.invisiblehitbox;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InvisibleHitboxClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("invisible-hitbox");

    /** Si es true, las entidades invisibles se tratan como visibles al decidir si se dibuja su hitbox. */
    public static volatile boolean enabled = true;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Invisible Hitbox cargado (hitboxes de entidades invisibles activadas).");
    }
}
