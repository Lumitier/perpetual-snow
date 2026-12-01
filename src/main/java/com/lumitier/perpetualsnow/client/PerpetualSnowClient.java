package com.lumitier.perpetualsnow.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client-Entrypoint der Mod.
 *
 * Phase 1: Nur Lade-Nachweis. Noch keine Funktion.
 * Die eigentliche Schnee-Logik kommt ab Phase 3.
 */
@net.neoforged.fml.common.Mod(value = "perpetualsnow", dist = net.neoforged.api.distmarker.Dist.CLIENT)
public class PerpetualSnowClient {

	public static final String MOD_ID = "perpetualsnow";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public PerpetualSnowClient(net.neoforged.bus.api.IEventBus modBus, net.neoforged.fml.ModContainer container) {
		container.registerExtensionPoint(net.neoforged.neoforge.client.gui.IConfigScreenFactory.class,
			(net.neoforged.neoforge.client.gui.IConfigScreenFactory) (mod, parent) -> com.lumitier.perpetualsnow.config.ModMenuIntegration.create(parent));

		com.lumitier.perpetualsnow.PerpetualSnow.load();
		LOGGER.info("[Perpetual Snow] geladen - Dauerschnee aktiv, Config bereit.");

		// LumiLib ist optional - deshalb erst fragen, dann anfassen.
		// Der Fang um Throwable ist Absicht: LumiLib hat einen eigenen
		// Versionsrhythmus. Aendert sich dort etwas, soll DIESE Mod
		// weiterlaufen und nur nicht im Hub auftauchen.
		if (com.lumitier.lumilib.Platform.isModLoaded("lumilib")) {
			try {
				LumiLibCompat.register();
			} catch (Throwable t) {
				LOGGER.warn("[Perpetual Snow] LumiLib-Anmeldung fehlgeschlagen.", t);
			}
		}
	}
}
