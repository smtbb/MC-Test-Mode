package com.samet.smtbtryingsomething;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ModConstants.MOD_ID)
public final class ExampleMod {
    public static final Logger LOGGER = LoggerFactory.getLogger(ModConstants.MOD_ID);

    public ExampleMod() {
        LOGGER.info("{} yüklendi! Sürüm={}", ModConstants.MOD_NAME, ModConstants.VERSION);
        // Event bus kayıtları vs.
    }
}