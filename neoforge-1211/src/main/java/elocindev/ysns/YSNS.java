package elocindev.ysns;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import elocindev.necronomicon.api.config.v1.NecConfigAPI;
import elocindev.ysns.config.DisabledEntities;
import elocindev.ysns.config.PerDimensionEntities;
import net.neoforged.fml.common.Mod;

@Mod("ysns")
public class YSNS {
    public static final String MODID = "ysns";
    public static final Logger LOGGER = LoggerFactory.getLogger("ysns");

    public YSNS() {
        NecConfigAPI.registerConfig(DisabledEntities.class);
        NecConfigAPI.registerConfig(PerDimensionEntities.class);

        LOGGER.info("You Shall Not Spawn's Config initialized");
    }
}
