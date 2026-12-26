package org.polyfrost.shaketweaks.config;

import org.polyfrost.shaketweaks.ShakeTweaks;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class ShakeTweaksConfig extends Config {
    public ShakeTweaksConfig() {
        super(ShakeTweaks.ID + ".json", ShakeTweaks.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    @Switch(
        title = "shaketweaks.config.remove-view-bobbing",
        description = "shaketweaks.config.remove-view-bobbing.description"
    )
    public boolean removeViewBobbing;

    @Switch(
        title = "shaketweaks.config.map-bobbing",
        description = "shaketweaks.config.map-bobbing.description"
    )
    public boolean mapBobbing;
}
