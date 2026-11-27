package com.gildedgames.the_aether;

import com.gildedgames.the_aether.client.nei.IMCSenderGTNH;
import com.gildedgames.the_aether.events.AetherEntityEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import com.gildedgames.the_aether.blocks.BlocksAether;
import com.gildedgames.the_aether.entities.EntitiesAether;
import com.gildedgames.the_aether.items.ItemsAether;
import com.gildedgames.the_aether.network.AetherNetwork;
import com.gildedgames.the_aether.player.PlayerAetherEvents;
import com.gildedgames.the_aether.player.perks.AetherRankings;
import com.gildedgames.the_aether.registry.AetherRegistries;
import com.gildedgames.the_aether.registry.achievements.AchievementsAether;
import com.gildedgames.the_aether.registry.creative_tabs.AetherCreativeTabs;
import com.gildedgames.the_aether.tileentity.AetherTileEntities;
import com.gildedgames.the_aether.world.AetherWorld;
import com.gildedgames.the_aether.world.biome.decoration.AetherGenOverhaulLate;
import com.gildedgames.the_aether.world.biome.decoration.AetherGenStoneOverhaul;
import com.gildedgames.the_aether.world.biome.decoration.overhaul.PalladiumDungeonWorldGen;
import com.gildedgames.the_aether.world.dungeon.osmium.OsmiumDungeon;
import cpw.mods.fml.common.IWorldGenerator;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import industries.angelic.depensurer.api.CurseForgeFile;
import industries.angelic.depensurer.api.EnsureDep;
import industries.angelic.depensurer.api.ModrinthFile;
import net.minecraftforge.common.MinecraftForge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Aether.MOD_ID, version = "v1.2", dependencies = "required-after:depensurer")
// The original Aether assets, from the players' own copies of the original jars. Dep Ensurer keeps those jars from
// loading as mods and serves these files; this mod's own files override them.
@EnsureDep(
	id = "aether2",
	name = "The Aether II 1.7.10-1.6",
	file = "aether-1.7.10-1.6.jar",
	sha1 = "e66d53196fd6eef018be095fd9f190b89d02e0c1",
	modId = "aether",
	versions = "[1.7.10-1.6]",
	curseforge = @CurseForgeFile(project = 223796, slug = "aether-ii", file = 2273367),
	urls = "https://web.archive.org/web/20240124165801if_/https://mediafilez.forgecdn.net/files/2273/367/aether-1.7.10-1.6.jar",
	include = "assets/aether/**",
	remap = "assets/aether/ -> assets/aetherii/")
@EnsureDep(
	id = "legacy",
	name = "The Aether v1.1.2.3",
	file = "aether-1.7.10-v1.1.2.3.jar",
	// v1.1.2.4 and v1.1.2.5 have the same textures and sounds (only translations differ), so CurseForge's newest
	// 1.7.10 file of the project works too. v1.1.2.3 calls itself v1.1.2.2 in its mcmod.info.
	sha1 = {
		"d45466de894c24fb2c7895704509073ea97eaf69",
		"7358043a6c3c3c2647c4a28342f7c4861897f29f",
		"1a8423455e0dc93b548b051e18df9011c23c2fe5" },
	modId = "aether_legacy",
	versions = "[v1.1.2.2],[v1.1.2.4],[v1.1.2.5]",
	modrinth = @ModrinthFile(project = "YhmgMVyu", version = "4NuI8eHN"),
	curseforge = @CurseForgeFile(project = 255308, slug = "aether-legacy", file = 5028330),
	urls = {
		"https://web.archive.org/web/20240126131524if_/https://mediafilez.forgecdn.net/files/5028/330/aether-1.7.10-v1.1.2.3.jar",
		"https://web.archive.org/web/20240229181232if_/https://cdn.modrinth.com/data/YhmgMVyu/versions/4NuI8eHN/aether-1.7.10-v1.1.2.3.jar" },
	// Not its sounds.json: this mod has its own, and both would register
	include = { "assets/aether_legacy/lang/**", "assets/aether_legacy/sounds/**", "assets/aether_legacy/textures/**" })
public class Aether {

	public static final String MOD_ID = "aether_legacy";

	@Instance(Aether.MOD_ID)
	public static Aether instance;
	public static final Logger LOG = LogManager.getLogger("aether_legacy");

	@SidedProxy(clientSide = "com.gildedgames.the_aether.client.ClientProxy", serverSide = "com.gildedgames.the_aether.CommonProxy")
	public static CommonProxy proxy;

	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		proxy.preInit(event);
		AetherRankings.initialization();
		AetherNetwork.preInitialization();
		BlocksAether.initialization();
		BlocksAether.initializeHarvestLevels();

		ItemsAether.initialization();
		AetherConfig.init(event.getModConfigurationDirectory());

		if(AetherConfig.UseBaublesExpandedMenu()) {
			com.gildedgames.the_aether.compatibility.BaublesExpandedCompatibility.tryAssignSlots();
		}

		GameRegistry.registerWorldGenerator(new AetherGenStoneOverhaul(), Integer.MAX_VALUE);
		GameRegistry.registerWorldGenerator((IWorldGenerator)new OsmiumDungeon(), Integer.MAX_VALUE);
		GameRegistry.registerWorldGenerator((IWorldGenerator)new PalladiumDungeonWorldGen(), Integer.MAX_VALUE);
	}

	@EventHandler
	public void init(FMLInitializationEvent event) {
		AetherRegistries.register();
		EntitiesAether.initialization();
		AetherCreativeTabs.initialization();
		AetherTileEntities.initialization();
		AetherWorld.initialization();
		AchievementsAether.initialization();

		proxy.init();
        IMCSenderGTNH.IMCSender();
		CommonProxy.registerEvent(new PlayerAetherEvents());
		CommonProxy.registerEvent(new AetherEventHandler());
		CommonProxy.registerEvent(new AetherEntityEvents());

		if(AetherConfig.UseBaublesExpandedMenu()) {
			com.gildedgames.the_aether.compatibility.BaublesExpandedCompatibility.initializeSlotTypeData();
		}
	}

	@EventHandler
	public void postInit(FMLPostInitializationEvent event) {
		GameRegistry.registerWorldGenerator(new AetherGenOverhaulLate(), Integer.MAX_VALUE);
	}

	public static ResourceLocation locate(String location) {
        return new ResourceLocation(MOD_ID, location);
	}

	public static ResourceLocation locateII(String location) {
        return new ResourceLocation("aetherii", location);
	}

	public static boolean isGamePaused() {
        final Minecraft mc = Minecraft.getMinecraft();
        return mc.isSingleplayer() && mc.currentScreen != null && mc.currentScreen.doesGuiPauseGame() && !mc.getIntegratedServer().getPublic();
    }

	public static String find(String location) {
        return modAddress() + location;
	}

	public static String findII(String location) {
        return "aetherii:" + location;
	}

	public static String modAddress() {
        return MOD_ID + ":";
	}

	public static String getUnlocalisedName(String name) {
        return MOD_ID + "." + name;
	}
}
