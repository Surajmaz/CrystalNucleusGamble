package me.cngamble

import net.fabricmc.api.ClientModInitializer
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import tech.thatgravyboat.skyblockapi.api.SkyBlockAPI

/**
 * Entry point. Same idea as SkyOcean: every feature is a Kotlin `object` whose
 * `@Subscription` methods are registered on SkyBlockAPI's event bus.
 *
 * Nothing in this mod reads, cancels or modifies packets. It only listens to the chat
 * messages the game already shows you and draws a screen on top. The single exception
 * that sends anything is the optional, unbound-by-default warp key (see NucleusWarp),
 * which sends `/warp nucleus` exactly as if you typed it.
 */
object CrystalNucleusGamble : ClientModInitializer {

    const val MOD_ID = "crystalnucleusgamble"
    val logger: Logger = LoggerFactory.getLogger("CrystalNucleusGamble")

    override fun onInitializeClient() {
        NucleusConfig.load()
        SkyBlockAPI.eventBus.register(NucleusGambling)
        SkyBlockAPI.eventBus.register(NucleusCommands)
        NucleusWarp.init()
        logger.info("Crystal Nucleus Gamble loaded. Good luck.")
    }
}
