package com.gildedgames.the_aether.api;

/**
 * Present in builds that fix these bugs of Aether Legacy Departure themselves, so mods that patch them can leave them
 * alone. Check for this class's file (com/gildedgames/the_aether/api/AetherFixes.class) rather than loading it.
 * <ul>
 * <li>Copper and netherite gloves are each worn under their own recipe option.
 * <li>A parachute goes when its rider dies or leaves its world.
 * <li>Whether a player is jumping is read without reflection.
 * <li>Wings beat and spread from whether their own player stands, other players included.
 * <li>The Skyroot Door block's item draws the door item's icon.
 * <li>The cape is drawn without renderCloak.
 * <li>Gloves keep their size and are drawn over sleeves.
 * <li>First-person gloves are fitted to the arm, slim ones too, so they cover the sleeve as in the world
 * ({@link FittedGloves}).
 * <li>The shield writes no depth.
 * <li>Agility boot wings are placed with the body, not turned with the head.
 * </ul>
 */
public final class AetherFixes {

	private AetherFixes() {}

	/**
	 * Present in builds that fit first-person gloves to the arm, which came after this list was first published. Check
	 * for its file (com/gildedgames/the_aether/api/AetherFixes$FittedGloves.class) as for this class's.
	 */
	public static final class FittedGloves {

		private FittedGloves() {}
	}
}
