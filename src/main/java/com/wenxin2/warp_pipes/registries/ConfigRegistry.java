package com.wenxin2.warp_pipes.registries;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.ModConfigSpec;

public class ConfigRegistry
{
    public static final ConfigRegistry INSTANCE = new ConfigRegistry();

    public static final String CATEGORY_DEBUG = "debug";
    public static final String CATEGORY_CLIENT = "client";
    public static final String CATEGORY_COMMON = "common";

    public static final String CATEGORY_CLEAR_WARP_PIPES = "clear_warp_pipes";
    public static final String CATEGORY_WARP_DISRUPTOR = "warp_disruptor";
    public static final String CATEGORY_WARP_PIPES = "warp_pipes";
    public static final String CATEGORY_WATER_SPOUTS = "water_spouts";
    public static final String CATEGORY_WRENCH = "wrench";

    private final ModConfigSpec CONFIG_SPEC;
    public static ModConfigSpec.BooleanValue ALLOW_FAST_TRAVEL;
    public static ModConfigSpec.BooleanValue ALLOW_PIPE_UNWAXING;
    public static ModConfigSpec.BooleanValue CREATIVE_BUBBLES;
    public static ModConfigSpec.BooleanValue BLINDNESS_EFFECT;
    public static ModConfigSpec.BooleanValue CREATIVE_CLOSE_PIPES;
    public static ModConfigSpec.BooleanValue CREATIVE_WATER_SPOUT;
    public static ModConfigSpec.BooleanValue CREATIVE_WRENCH_LINKING;
    public static ModConfigSpec.BooleanValue DEBUG_PIPE_BUBBLES_SELECTION_BOX;
    public static ModConfigSpec.BooleanValue DEBUG_WATER_SPOUT_SELECTION_BOX;
    public static ModConfigSpec.BooleanValue DEBUG_SELECTION_BOX;
    public static ModConfigSpec.BooleanValue DEBUG_SELECTION_BOX_CREATIVE;
    public static ModConfigSpec.BooleanValue DISABLE_CLEAR_PIPE_TELEPORTING;
    public static ModConfigSpec.BooleanValue DISABLE_PAYMENTS_TAB;
    public static ModConfigSpec.BooleanValue DISABLE_PIPE_PRICES;
    public static ModConfigSpec.BooleanValue DISABLE_PLAYER_WARP_DISRUPTING;
    public static ModConfigSpec.BooleanValue DISABLE_TEXT;
    public static ModConfigSpec.BooleanValue DISABLE_WARP_COOLDOWN_PARTICLES;
    public static ModConfigSpec.BooleanValue DISABLE_VANILLA_TABS;
    public static ModConfigSpec.BooleanValue DISABLE_WARP_PIPES_TABS;
    public static ModConfigSpec.BooleanValue REQUIRE_CONNECTED_PIPES;
    public static ModConfigSpec.BooleanValue REQUIRE_CONNECTED_CLEAR_PIPES;
    public static ModConfigSpec.BooleanValue TELEPORT_CONTRAPTIONS;
    public static ModConfigSpec.BooleanValue TELEPORT_MOBS;
    public static ModConfigSpec.BooleanValue TELEPORT_NON_MOBS;
    public static ModConfigSpec.BooleanValue TELEPORT_PLAYERS;
    public static ModConfigSpec.BooleanValue WARP_COOLDOWN_MESSAGE;
    public static ModConfigSpec.BooleanValue WARP_COOLDOWN_MESSAGE_TICKS;
    public static ModConfigSpec.BooleanValue WARP_PIPE_SPAWNS_MOBS;
    public static ModConfigSpec.BooleanValue WATER_SPOUTS_BUCKETABLE;
    public static ModConfigSpec.BooleanValue WATER_SPOUTS_REQUIRE_WATER;
    public static ModConfigSpec.BooleanValue WAX_DISABLES_BUBBLES;
    public static ModConfigSpec.BooleanValue WAX_DISABLES_CLOSING;
    public static ModConfigSpec.BooleanValue WAX_DISABLES_RENAMING;
    public static ModConfigSpec.BooleanValue WAX_DISABLES_WARP_LINKING;
    public static ModConfigSpec.BooleanValue WAX_DISABLES_WATER_SPOUTS;

    public static ModConfigSpec.IntValue MAX_STASHED_XP_LEVEL;
    public static ModConfigSpec.IntValue WARP_PIPE_COOLDOWN;
    public static ModConfigSpec.IntValue WARP_PIPE_OWNER_HEAD_X;
    public static ModConfigSpec.IntValue WARP_PIPE_OWNER_HEAD_Y;
    public static ModConfigSpec.IntValue WARP_DISRUPTING_COOLDOWN;
    public static ModConfigSpec.IntValue WATER_SPOUT_REGROW_DELAY;

    public static ModConfigSpec.DoubleValue WARP_PIPE_FUEL_PRICE_MULTIPLIER;
    public static ModConfigSpec.DoubleValue WARP_PIPE_XP_PRICE_MULTIPLIER;

    public static ModConfigSpec.ConfigValue<String> LIFETIME_PANEL_ITEM;

    private ConfigRegistry() {
        ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

        BUILDER.push(CATEGORY_CLIENT);
            DISABLE_TEXT = BUILDER.translation("configuration.warp_pipes.disable_text")
                    .comment("Disable text rendering on pipes.")
                    .comment("§9[Default: false]")
                    .define("disable_text", false);
            DISABLE_WARP_COOLDOWN_PARTICLES = BUILDER.translation("configuration.warp_pipes.disable_warp_cooldown_particles")
                    .comment("Disable the smoke particles at warp pipe entrances while on warp cooldown.")
                    .comment("§9[Default: false]")
                    .define("disable_warp_cooldown_particles", false);
            LIFETIME_PANEL_ITEM = BUILDER.translation("configuration.warp_pipes.lifetime_panel_item")
                    .comment("The item icon displayed in the Warp Pipe's lifetime earnings panel.")
                    .comment("Leave blank to use the lifetime payments icon.")
                    .comment("§9[Default: \"\"]")
                    .define("lifetime_panel_item", "", value -> value instanceof String id && ResourceLocation.tryParse(id) != null);
            WARP_PIPE_OWNER_HEAD_X = BUILDER.translation("configuration.warp_pipes.warp_pipe_owner_head_x")
                    .comment("The horizontal position of the owner's head in the payments tab, relative to the GUI.")
                    .comment("§9[Default: 182]")
                    .defineInRange("warp_pipe_owner_head_x", 182, -10000, 10000);
            WARP_PIPE_OWNER_HEAD_Y = BUILDER.translation("configuration.warp_pipes.warp_pipe_owner_head_y")
                    .comment("The vertical position of the owner's head in the payments tab, relative to the GUI.")
                    .comment("§9[Default: 4]")
                    .defineInRange("warp_pipe_owner_head_y", 4, -10000, 10000);
            WARP_COOLDOWN_MESSAGE = BUILDER.translation("configuration.warp_pipes.warp_cooldown_message")
                    .comment("Display a warp cooldown message.")
                    .comment("§9[Default: false]")
                    .define("warp_cooldown_message", true);
            WARP_COOLDOWN_MESSAGE_TICKS = BUILDER.translation("configuration.warp_pipes.warp_cooldown_message_with_ticks")
                    .comment("Display a warp cooldown message with ticks.")
                    .comment("§cRequires \"Warp Cooldown Message\"")
                    .comment("§9[Default: false]")
                    .define("warp_cooldown_message_with_ticks", false);
        BUILDER.pop();

        BUILDER.push(CATEGORY_COMMON);

            BUILDER.push(CATEGORY_CLEAR_WARP_PIPES);
                ALLOW_FAST_TRAVEL = BUILDER.translation("configuration.warp_pipes.allow_fast_travel")
                        .comment("Allow fast travel through Clear Warp Pipes.")
                        .comment("§9[Default: true]")
                        .define("allow_fast_travel", true);
                DISABLE_CLEAR_PIPE_TELEPORTING = BUILDER.translation("configuration.warp_pipes.disable_clear_pipe_teleporting")
                        .comment("Prevent linked Clear Warp Pipes from teleporting entities and contraptions.")
                        .comment("Travel through connected Clear Warp Pipes still works.")
                        .comment("§9[Default: false]")
                        .define("disable_clear_pipe_teleporting", false);
                REQUIRE_CONNECTED_CLEAR_PIPES = BUILDER.translation("configuration.warp_pipes.require_connected_clear_pipes")
                        .comment("Only teleport to a linked clear pipe connected to the destination pipe.")
                        .comment("Links between Clear Warp Pipes and other warps stop working.")
                        .comment("§9[Default: false]")
                        .define("require_connected_clear_pipes", false);
            BUILDER.pop();

            BUILDER.push(CATEGORY_WARP_DISRUPTOR);
                DISABLE_PLAYER_WARP_DISRUPTING = BUILDER.translation("configuration.warp_pipes.disable_player_warp_disrupting")
                        .comment("Prevent the Warp Disruptor from working on players.")
                        .comment("§9[Default: false]")
                        .define("disable_player_warp_disrupting", false);
                WARP_DISRUPTING_COOLDOWN = BUILDER.translation("configuration.warp_pipes.warp_disrupting_cooldown")
                        .comment("Cooldown before the player is able to warp again.")
                        .comment("§6[20 ticks = 1 second]")
                        .comment("§9[Default: 4800]§b")
                        .defineInRange("warp_disrupting_cooldown", 4800, 1, 72000);
            BUILDER.pop();

            BUILDER.push(CATEGORY_WARP_PIPES);

                BUILDER.push(CATEGORY_WATER_SPOUTS);
                    WATER_SPOUTS_BUCKETABLE = BUILDER.translation("configuration.warp_pipes.water_spouts_bucketable")
                            .comment("Allow players to bucket water spouts.")
                            .comment("§9[Default: true]")
                            .define("water_spouts_bucketable", true);
                    WATER_SPOUTS_REQUIRE_WATER = BUILDER.translation("configuration.warp_pipes.water_spouts_require_water")
                            .comment("Water spouts only flow when a connected pipe entrance opens into water.")
                            .comment("If true, overrides the checkbox in the pipe gui.")
                            .comment("§9[Default: false]")
                            .define("water_spouts_require_water", false);
                    WATER_SPOUT_REGROW_DELAY = BUILDER.translation("configuration.warp_pipes.water_spout_regrow_delay")
                            .comment("Ticks between each block a water spout grows.")
                            .comment("§6[20 ticks = 1 second]")
                            .comment("§9[Default: 10]§b")
                            .defineInRange("water_spout_regrow_delay", 10, 0, 72000);
                BUILDER.pop();

                REQUIRE_CONNECTED_PIPES = BUILDER.translation("configuration.warp_pipes.require_connected_pipes")
                        .comment("Only teleport to a linked warp pipe connected to the destination pipe by pipes of the same color. Pipe Junctions can connect pipes of different colors.")
                        .comment("If true, overrides the checkbox in the pipe gui.")
                        .comment("§9[Default: false]")
                        .define("require_connected_pipes", false);
                TELEPORT_CONTRAPTIONS = BUILDER.translation("configuration.warp_pipes.teleport_contraptions")
                        .comment("Allow Sable contraptions to teleport.")
                        .comment("§9[Default: true]")
                        .define("teleport_contraptions", true);
                TELEPORT_MOBS = BUILDER.translation("configuration.warp_pipes.teleport_mobs")
                        .comment("Allow mobs to teleport.")
                        .comment("§9[Default: true]")
                        .define("teleport_mobs", true);
                TELEPORT_NON_MOBS = BUILDER.translation("configuration.warp_pipes.teleport_non_mobs")
                        .comment("Allow non-living entities to teleport.")
                        .comment("§9[Default: true]")
                        .define("teleport_non_mobs", true);
                TELEPORT_PLAYERS = BUILDER.translation("configuration.warp_pipes.teleport_players")
                        .comment("Allow players to teleport.")
                        .comment("§9[Default: true]")
                        .define("teleport_players", true);
                BLINDNESS_EFFECT = BUILDER.translation("configuration.warp_pipes.blindness_effect")
                        .comment("Warping gives the player a brief blindness effect.")
                        .comment("§9[Default: true]")
                        .define("blindness_effect", true);
                WARP_PIPE_XP_PRICE_MULTIPLIER = BUILDER.translation("configuration.warp_pipes.warp_pipe_xp_price_multiplier")
                        .comment("Experience points a player spends per block of distance when warping.")
                        .comment("Overrides all prices in the pipe gui.")
                        .comment("§6[Set to 0 to disable]§b")
                        .defineInRange("warp_pipe_xp_price_multiplier", 0.0, 0.0, 5.0);
                WARP_PIPE_FUEL_PRICE_MULTIPLIER = BUILDER.translation("configuration.warp_pipes.warp_pipe_fuel_price_multiplier")
                        .comment("Amount of items in the `warp_pipes:warp_fuel` item tag (ender pearls by default) a player spends per block of distance when warping.")
                        .comment("Overrides all prices in the pipe gui.")
                        .comment("§6[Set to 0 to disable]§b")
                        .defineInRange("warp_pipe_fuel_price_multiplier", 0.0, 0.0, 1.0);
                MAX_STASHED_XP_LEVEL = BUILDER.translation("configuration.warp_pipes.max_stashed_xp_level")
                        .comment("The maximum level of XP a warp pipe can stash. XP earned above this level is voided.")
                        .comment("Pipes already above this level keep their XP.")
                        .comment("§9[Default: 60]")
                        .defineInRange("max_stashed_xp_level", 60, 1, 1000);
                WARP_PIPE_COOLDOWN = BUILDER.translation("configuration.warp_pipes.warp_cooldown")
                        .comment("Cooldown between teleports in ticks.")
                        .comment("§6[20 ticks = 1 second]")
                        .comment("§9[Default: 50]§b")
                        .defineInRange("warp_cooldown", 50, 0, 72000);
                WARP_PIPE_SPAWNS_MOBS = BUILDER.translation("configuration.warp_pipes.warp_pipe_spawns_mobs")
                        .comment("Allow warp pipes to spawn mobs.")
                        .comment("§9[Default: true]")
                        .define("warp_pipe_spawns_mobs", true);
                DISABLE_PAYMENTS_TAB = BUILDER.translation("configuration.warp_pipes.disable_payments_tab")
                        .comment("Disables the payments tab, including collecting, automating, and bottling payments, and transferring ownership.")
                        .comment("Players are still charged and earnings are still saved unless prices are also disabled.")
                        .comment("§9[Default: false]")
                        .define("disable_payments_tab", false);
                DISABLE_PIPE_PRICES = BUILDER.translation("configuration.warp_pipes.disable_pipe_prices")
                        .comment("Disables pipe prices and price multipliers completely.")
                        .comment("§9[Default: false]")
                        .define("disable_pipe_prices", false);
                ALLOW_PIPE_UNWAXING = BUILDER.translation("configuration.warp_pipes.allow_pipe_unwaxing")
                        .comment("Allow warp pipes to be unwaxed with an axe.")
                        .comment("§9[Default: false]")
                        .define("allow_pipe_unwaxing", false);
                WAX_DISABLES_BUBBLES = BUILDER.translation("configuration.warp_pipes.wax_disables_bubbles")
                        .comment("Allows waxing pipes to disable the Pipe Bubbles button.")
                        .comment("§9[Default: true]")
                        .define("wax_disables_bubbles", true);
                WAX_DISABLES_CLOSING = BUILDER.translation("configuration.warp_pipes.wax_disables_closing")
                        .comment("Allows waxing pipes to disable the Open/Close button.")
                        .comment("§9[Default: true]")
                        .define("wax_disables_closing", true);
                WAX_DISABLES_RENAMING = BUILDER.translation("configuration.warp_pipes.wax_disables_renaming")
                        .comment("Allows waxing pipes to disable the Rename button.")
                        .comment("§9[Default: true]")
                        .define("wax_disables_renaming", true);
                WAX_DISABLES_WARP_LINKING = BUILDER.translation("configuration.warp_pipes.wax_disables_warp_linking")
                        .comment("Allow waxing warp blocks to disable warp linking.")
                        .comment("§9[Default: true]")
                        .define("wax_disables_warp_linking", true);
                WAX_DISABLES_WATER_SPOUTS = BUILDER.translation("configuration.warp_pipes.wax_disables_water_spouts")
                        .comment("Allows waxing pipes to disable the Water Spout button.")
                        .comment("§9[Default: true]")
                        .define("wax_disables_water_spouts", true);
                CREATIVE_BUBBLES = BUILDER.translation("configuration.warp_pipes.require_creative_bubbles")
                        .comment("Require creative to turn bubbles on/off.")
                        .comment("§9[Default: false]")
                        .define("require_creative_bubbles", false);
                CREATIVE_CLOSE_PIPES = BUILDER.translation("configuration.warp_pipes.require_creative_close_pipes")
                        .comment("Require creative to open/close pipes.")
                        .comment("§9[Default: false]")
                        .define("require_creative_close_pipes", false);
                CREATIVE_WATER_SPOUT = BUILDER.translation("configuration.warp_pipes.require_creative_water_spouts")
                        .comment("Require creative to turn water spouts on/off.")
                        .comment("§9[Default: false]")
                        .define("require_creative_water_spouts", false);
            BUILDER.pop();

            BUILDER.push(CATEGORY_WRENCH);
                CREATIVE_WRENCH_LINKING = BUILDER.translation("configuration.warp_pipes.creative_wrench_linking")
                        .comment("Require creative to link pipes, doors, trapdoors, & paintings.")
                        .comment("§9[Default: false]")
                        .define("creative_wrench_linking", false);
            BUILDER.pop();

            DISABLE_WARP_PIPES_TABS = BUILDER.translation("configuration.warp_pipes.disable_warp_pipes_tabs")
                    .comment("Disable the Warp Pipes creative tab.")
                    .comment("§cRequires world reload")
                    .comment("§9[Default: false]")
                    .define("disable_warp_pipes_tabs", false);
            DISABLE_VANILLA_TABS = BUILDER.translation("configuration.warp_pipes.disable_vanilla_tabs")
                    .comment("Disable items in vanilla creative tabs.")
                    .comment("§cRequires world reload")
                    .comment("§9[Default: false]")
                    .define("disable_vanilla_tabs", false);
            
        BUILDER.pop();

        BUILDER.push(CATEGORY_DEBUG);
            DEBUG_SELECTION_BOX = BUILDER.translation("configuration.warp_pipes.debug_selection_box")
                    .comment("Enable debug selection box for Clear Warp Pipes.")
                    .comment("§9[Default: false]")
                    .define("debug_selection_box", false);
            DEBUG_SELECTION_BOX_CREATIVE = BUILDER.translation("configuration.warp_pipes.debug_selection_box_creative")
                    .comment("Enable debug selection box for Clear Warp Pipes in Creative.")
                    .comment("§cCreative Only")
                    .comment("§9[Default: true]")
                    .define("debug_selection_box_creative", true);
            DEBUG_PIPE_BUBBLES_SELECTION_BOX = BUILDER.translation("configuration.warp_pipes.debug_pipe_bubbles_selection_box")
                    .comment("Enable debug selection box for Pipe Bubbles.")
                    .comment("§cCreative Only")
                    .comment("§9[Default: false]")
                    .define("debug_pipe_bubbles_selection_box", false);
            DEBUG_WATER_SPOUT_SELECTION_BOX = BUILDER.translation("configuration.warp_pipes.debug_water_spout_selection_box")
                    .comment("Enable debug selection box for Water Spouts.")
                    .comment("§cCreative Only")
                    .comment("§9[Default: false]")
                    .define("debug_water_spout_selection_box", false);
        BUILDER.pop();

        CONFIG_SPEC = BUILDER.build();
    }

    public static void register(ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, INSTANCE.CONFIG_SPEC, "warp_pipes-common.toml");
    }

    public static void registerClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
