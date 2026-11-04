package me.cngamble

import com.mojang.blaze3d.platform.InputConstants
import me.owdding.lib.utils.MeowddingKeybind
import net.minecraft.resources.Identifier
import tech.thatgravyboat.skyblockapi.api.location.SkyBlockIsland
import tech.thatgravyboat.skyblockapi.helpers.McClient

/**
 * "Warp to Crystal Nucleus" keybind. Unbound by default: set it in Options > Controls.
 *
 * This is the ONE thing in the mod that talks to the server: each press sends
 * `/warp nucleus`, the exact same normal chat-command packet Minecraft sends when you
 * type it yourself. One key press = one command, nothing automatic, nothing modified.
 * It only works while you are already in the Crystal Hollows, and has a 3 second cooldown
 * so a double press can't send it twice.
 *
 * Uses meowdding-lib's keybind helper, the same one SkyOcean's own keybinds use.
 */
object NucleusWarp {

    private const val COOLDOWN_MS = 3000L
    private var lastWarp = 0L

    private val keybind = MeowddingKeybind(
        Identifier.fromNamespaceAndPath(CrystalNucleusGamble.MOD_ID, "main"),
        "key.crystalnucleusgamble.warp_nucleus",
        InputConstants.UNKNOWN.value,
        false,
    ) { warp() }

    /** Called from the mod initializer so the key shows up in Controls. */
    fun init() {
        keybind
    }

    private fun warp() {
        if (!SkyBlockIsland.CRYSTAL_HOLLOWS.inIsland()) {
            NucleusChat.send("The Nucleus warp key only works while you are in the Crystal Hollows.")
            return
        }
        val now = System.currentTimeMillis()
        if (now - lastWarp < COOLDOWN_MS) return
        lastWarp = now
        McClient.sendCommand("warp nucleus")
    }
}
