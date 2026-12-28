package com.xbzstudio.citymod;

import com.xbzstudio.citymod.block.genericblocks.GenericMetalBlock;
import com.xbzstudio.citymod.block.genericblocks.GenericSignBlock;
import com.xbzstudio.citymod.block.shapes.CityShapes;
import net.minecraft.network.chat.Component;


import java.util.List;

public class CreativeTabData {

    public record TabDef(String id, Component title, String iconId, List<String> blockIds) {}

    public static final List<String> TRAFFIC_IDS = List.of(
            "expr_1", "expr_2", "expr_3", "expr_4", "expr_5",
            "expr_5a", "expr_5b", "expr_5c", "expr_5_d", "expr_5_e", "expr_5_f","expr_5g",
            "service_area_sign", "overpass_sign", "overpass_sign_2", "overpass_sign_3",
            "over_pass_sign_4","road_11","tollgate_sign","green_sign","greensign2","expr_sign_large", "expressway_exit_sign", "expr_t_ips","mediumsign_green","sign_mini_green",
            "vehicle_dstance_confirmation_sign","vehicle_distance_confirmation_sign_b","vehicle_distance_confirmation_sign_c","diversion_b","diversion_sign","scenic_spot_sign",
            "road_1", "road_2", "road_3", "road_4", "road_5", "road_6","road_8",  "road_12",
            "traffic_sign", "traffic_sign_l", "traffic_sign_r", "traffic_sign_t","over_pass_5","mediumsign_blue","bluesign","sign_mini_blue",
            "traffic_sign_1", "traffic_sign_2", "yellow_sign_2","yellow_sign","mediumsign_yellow","sign_mini_yellow",
            "road_screen", "free_road_sign", "free_expressway_sign",
            "white_sign2","white_sign","whitesign3","mediumsign_white","sign_mini_white",
            "orangesign","orangesign_2","mediumsign_orange","sign_mini_orange","sign_mini_red",
            "direction_sign", "direction_sign_left", "direction_sign_right",
            "direction_sign_left_straight", "direction_sign_right_straight",
            "direction_sign_left_right", "direction_sign_left_turnoff",
            "direction_signturnoff", "direction_straight_turnoff",
            "all_direction_sign", "variable_lanes", "bus_lane", "bike_lane",
            "road_block", "road_white_connect", "road_yellow", "road_yellow_double","road_block_side","road_yellow_side",
            "road_yellow_connect", "road_zebra_crossing","whiteline_block","yellowline_block","double_yellowline_block","whitelineside_block", "yellowlineside_block",
            "road_diamond","road_straight","roadblock_oblique","roadblock_yellow_oblique","roadblock_double_oblique","zebracrossing_oblique",
            "road_light","street_light","street_light_b","street_light_c","street_light_d",
            "separationpost","separationpostb","separationpostc",
            "expressway_fence","expressway_fence_joint","expressway_fence_green","expressway_fence_green_joint","expresswayfence2","expresswayfence2_r","roadfence1","roadfence2","median_strip_1",
            "tunnel_sign_1","tunnel_sign_2",
            "traffic_light_round_green","traffic_light_s_green","traffic_light_l_green","traffic_light_r_green","pedestrian_traffic_light_r",
            "bike", "bikeblack",
            "electric_motorcycle", "electric_motorcycle_black",
            "scooter_white", "scooter_black",
            "small_car"
    );

    public static final List<String> CITY_IDS = List.of(
            "speed_limit_sign", "speed_limit_sign_1", "speed_limit_sign_2",
            "speed_limit_sign_3", "speed_limit_sign_4", "speed_limit_sign_5",
            "speed_limit_sign_6", "speed_limit_sign_7", "speed_limit_sign_8","speed_limit_sign_9","speed_limit_sign0",
            "pole_fine",
            "glass_fence","modern_fence", "modern_fence_2", "modern_fence_3","step_fence",
            "schoolnext:ironfence","schoolnext:tall_iron_fence","schoolnext:slabfence",
            "modern_ironfence", "moderniron_fence_yellow",
            "moderniron_fence_green", "moderniron_fence_blue",
            "concretebarrierfenced","concrete_wall_std","concrete_wall_warn",
            "restroom_sign", "rest_room_sign_female", "restroom_sign_third","restroom_sign_public",
            "ac_cover", "ac_cover_light",
            "security_window_small", "security_window_small_2",
            "security_window_medium", "security_window_large",
            "blue_shop_sign", "blue_shop_sign_joint",
            "red_shop_sign", "red_shop_sign_joint",
            "manhole_cover_a", "manhole_cover_b",
            "trash_bin",
            "roadsign_a","roadsign_b",
            "barrier_gate_down","barrier_gate_up","barrier_gate_main_down","barrier_gate_main_up",
            "sign","right_sign","left_sign","pedestrians","parking","noparking_sign","no_honking_sign","school_sign",
            "powerbox","power_box_2","power_box_3","power_box_4","power_box_5","speed_bump",
            "ac_bracket","bracket",
            "construction_warning","sign_board","governmentsign",
            "stone_table","stone_chair","stone_ball","express_box_1", "express_box_2",
            "busstop1","busstop2","busstop3","busstop_m","busstop_ad","busstop_ad1","busstop_pole","busstop_top","busstop_chair",
            "network_box","milk_box",
            "high_bar","high_bar2","high_bar3","double_bar",
            "tennis_table","awning_top","awning_edge","awning_edge2","railway_station_sign","railway_station_sign_big","railway_station_sign_big2","fireextinguisherbox","water_pipe","water_pipe_red","nozzle_1","nozzle_2",
            "water_pipe_joint","water_pipe_joint_r","water_pipe_joint_red","water_pipe_joint_red_r",
            "schoolnext:pipe","schoolnext:pipe_b","schoolnext:pipe_c","schoolnext:pipe_d","schoolnext:pipe_e",
            "schoolnext:sliding_door","schoolnext:sliding_door_gate",
            "flower_box","flower_box2","tree_tank"

    );
    public static final List<String> BuildingMaterials_IDS = List.of(
            "water_tank","ironframe","ironframe_pole",
            "safety_wall_green","safety_wall_blue","safety_wall_alert",
            "safety_wall_corner_green","safety_wall_corner_blue","safety_wall_corner_alert",
            "schoolnext:ceramic_tile","schoolnext:ceramic_tile_slab","schoolnext:ceramic_tile_stair",
            "schoolnext:tile","schoolnext:tile_slab","schoolnext:tile_stair",
            "schoolnext:tile_2","schoolnext:tile_2_slab","schoolnext:tile_2_stair",
            "schoolnext:tile_3","schoolnext:tile_3_slab","schoolnext:tile_3_stair",
            "schoolnext:tile_4","schoolnext:tile_4_slab","schoolnext:tile_4_stair",
            "schoolnext:tile_5","schoolnext:tile_5_slab","schoolnext:tile_5_stair",
            "schoolnext:tile_6","schoolnext:tile_6_slab","schoolnext:tile_6_stair",
            "schoolnext:tile_7","schoolnext:tile_7_slab","schoolnext:tile_7_stair",
            "schoolnext:tile_8","schoolnext:tile_8_slab","schoolnext:tile_8_stair",
            "schoolnext:tile_9","schoolnext:tile_9_slab","schoolnext:tile_9_stair",
            "blacktile","blacktile_stair","blacktile_slab","bluetile","bluetile_stair","bluetile_slab",
            "tile10","tile10_slab","tile10_stair","brickwall1","brickwall2",
            "schoolnext:classroom_door_hd","glassdoor","glassdoor2",
            "schoolnext:black_concrete_wall","schoolnext:purple_concrete_wall",
            "schoolnext:blueconcretewall","schoolnext:green_concrete_wall","schoolnext:yellow_concrete_wall",
            "schoolnext:orange_concrete_wall","schoolnext:cyan_concrete_wall","schoolnext:dark_blue_concrete_wall",
            "schoolnext:brown_concrete_wall","schoolnext:gray_concrete_wall","schoolnext:light_gray_concrete_wall","schoolnext:light_blue_concrete_wall","schoolnext:lime_concrete_wall",
            "schoolnext:magenta_concrete_wall","schoolnext:red_concrete_wall","schoolnext:pink_concrete_wall",
            "round_pillar","round_pillar_orange","round_pillar_magenta","round_pillar_light_blue",
            "round_pillar_yellow","round_pillar_lime","round_pillar_pink","round_pillar_gray",
            "round_pillar_light_gray","round_pillar_cyan","round_pillar_purple","round_pillar_blue",
            "round_pillar_brown","round_pillar_green","round_pillar_red","round_pillar_black",
            "round_pillar_dark_blue",
            "round_pillar_stone","round_pillar_smooth_stone","round_pillar_cobblestone","round_pillar_mossy_cobblestone","round_pillar_stone_bricks",
            "round_pillar_mossy_stone_bricks","round_pillar_cracked_stone_bricks","round_pillar_chiseled_stone_bricks","round_pillar_granite","round_pillar_polished_granite",
            "round_pillar_diorite","round_pillar_polished_diorite","round_pillar_andesite","round_pillar_polished_andesite","round_pillar_deepslate",
            "round_pillar_cobbled_deepslate","round_pillar_polished_deepslate","round_pillar_deepslate_bricks","round_pillar_cracked_deepslate_bricks","round_pillar_deepslate_tiles",
            "round_pillar_cracked_deepslate_tiles","round_pillar_chiseled_deepslate","round_pillar_tuff","round_pillar_calcite","round_pillar_dripstone_block",
            "round_pillar_reinforced_deepslate",
            "schoolnext:tall_wall","schoolnext:tall_wall_light_blue","schoolnext:tallwall_black","schoolnext:tallwall_blue","schoolnext:tallwall_brown",
            "schoolnext:tallwall_cyan","schoolnext:tallwall_dark_blue","schoolnext:tallwall_gray","schoolnext:tallwall_green","schoolnext:tallwall_light_gray",
            "schoolnext:tallwall_lime","schoolnext:tallwall_magenta","schoolnext:tallwall_orange","schoolnext:tallwall_pink","schoolnext:tallwall_purple","schoolnext:tallwall_red","schoolnext:tallwall_yellow",
            "schoolnext:wall_corner", "schoolnext:wall_corner_light_blue","schoolnext:wall_corner_black","schoolnext:wall_corner_blue",
            "schoolnext:wall_corner_brown","schoolnext:wall_corner_cyan","schoolnext:wall_corner_dark_blue","schoolnext:wall_corner_gray","schoolnext:wall_corner_green",
            "schoolnext:wall_corner_light_gray","schoolnext:wall_corner_lime","schoolnext:wall_corner_magenta","schoolnext:wall_corner_orange","schoolnext:wall_corner_pink",
            "schoolnext:wall_corner_purple","schoolnext:wall_corner_red","schoolnext:wall_corner_yellow"
    );
    public static final List<String> FURNITURE_IDS = List.of(
            "computer_desk_black","computer_desk_white","office_desk","schoolnext:computer_desk","schoolnext:empty_pc_desk","office_chair_black","office_chair_white","modern_desk","modern_desk2","deskshelf",
            "old_tv_table","old_fridge","old_mirror","old_calendar",
            "oldwardrobe", "oldwardrobesmall", "oldwardrobecorner",
            "modernwardrobe", "modernwardrobeup", "modernwardrobeb","monitor_bracket_black","monitor_bracket_white",
            "monitor_light_black","monitor_light_white","monitor_light_black_std","monitor_light_white_std",
            "kitchen_chair","kitchen_desk","old_chair",
            "toilet","toilet2","toilet_paper",
            "plastic_chair_red","plastic_chair_blue","schoolnext:books",
            "tvcabinet_a","tvcabinet_b","tvcabinet_c","tvcabinet_d","tvcabinet_e","tvcabinet_dark","coffee_table","modern_table","modern_chair",
            "bathroom_wardrobe_big","bathroom_wardrobe","modern_mirror_big","modern_mirror",
            "ironbed","ironbed2","ironbed3","ironbed4","ironbed_b","ironbed_b2","ironbed_b3","ironbed_b4",
            "wood_wardrobe","wood_wardrobe_big","wood_wardrobe_side","wood_wardrobe_side_b",
            "wooden_desk","wooden_shelf","schoolnext:chair","schoolnext:desk","schoolnext:white_board","schoolnext:black_board",
            "gas_tank","schoolnext:podium",
            "schoolnext:laboratory_desk","schoolnext:laboratory_chair","schoolnext:laboratory_pool",
            "schoolnext:red_music_chair","schoolnext:orange_music_chair","schoolnext:yellow_music_chair","schoolnext:green_music_chair","schoolnext:blue_music_chair",
            "children_blackboard","schoolnext:pushpull_blackboard","schoolnext:pushpull_blackboard_b","schoolnext:brand","schoolnext:brand_2","schoolnext:smartbrand"
    );
    public static final List<String> POLE_IDS = List.of(
            "pole","pole_warn", "pole_joint", "pole_joint_double", "pole_joint_l",
            "pole_horizontal", "pole_expr", "pole_expr_right", "pole_exprmid",
            "pole_fine_d", "polefine_joint_d",
            "road_light_down","lamppost","light_pole_with_flag",
            "pole_w", "pole_joint_w", "pole_joint_double_w", "pole_joint_l_w",
            "pole_horizontal_w", "pole_expr_w", "pole_expr_right_w", "pole_exprmid_w",
            "pole_fine_d_w", "polefine_joint_d_w",
            "railway_pole","railway_pole_joint","railway_pole_joint_d",
            "railway_station_sign_pole","railway_station_sign_pole_head","railway_station_sign_pole_head2"
    );
    public static final List<String> HA_IDS = List.of(
            "ac_out_hd_1", "ac_out_hd_2", "ac_out_hd_3", "ac_out_hd_4","schoolnext:air_condition_outside",
            "ac_out_hd_5", "ac_out_hd_6","ac_out_modern","ac_out_modern2",
            "big_ac_out_hd", "centre_air_condition_outside",
            "air_condition_hd_1", "air_condition_hd_2","schoolnext:air_condition_inside","schoolnext:slant_air_condition",
            "airconditionhd_3", "airconditionhd_4","ac_modern","ac_modern_2",
            "air_condition_old_hd", "central_ac_hd",
            "ac_airvent_hd_l","ac_airvent_hd","ac_airvent_hd_r","ac_airvent_hd_l1","ac_airvent_hd1","ac_airvent_hd_r1",
            "micro_wave_oven", "fridge_1", "fridge_2",  "freezer", "fan_heater",
            "gas_water_heater", "electric_water_heater", "solarwaterheater","solarwaterheaterred",
            "old_monitor_off", "monitor_2010off", "old_mainunit","schoolnext:computer","schoolnext:main_unit",
            "mainunit_2010", "modern_monitor_off", "main_unit_modern",
            "game_pc_black","game_monitor_black_off","game_monitor_black_std","game_pc_white","game_monitor_white_off","game_monitor_white_std","gamestation",
            "all_in_one_pc", "laptop","gaming_laptop_off","large_screen_black","gaming_pcblack","large_screen_white","gaming_pc_white","printer","television","tv_hd","crt_tv","small_tv",
            "extractor","trimcover","washingmachine","washine_machine_b",
            "treadmill","sausage_cooker",
            "electronic_scale",
            "water_dispenser","bucket","schoolnext:waterdispenser",
            "oven","fan","fan2","schoolnext:fan","cable_box",
            "router_black","router_white","gas_stove",
            "ebox1","ebox2","schoolnext:electronic_whiteboard","schoolnext:loud_speaker","schoolnext:loudspeaker_b","schoolnext:projector","epot"
    );
    public static final List<String> LAMP_IDS = List.of(
            "desklamp","desklamp2",
            "floorlamp1",
            "toplamp1","toplamp2","toplamp3","toplamp4",
            "chandelier1","chandelier2","chandelier3","chandelier4","chandelier5",
            "railway_station_framelight","schoolnext:light","schoolnext:classroom_light","schoolnext:fluorescent_lamp"
    );
    public static final List<String> POST_IDS = List.of(
            "post_1691", "post_1692", "post_1693", "post_1694",
            "post_1695", "post_1696", "post_1697", "post_1698","post_1699","post_16910",
            "post_431", "post_432", "post_433","post_434",
            "schoolnext:redflag","schoolnext:blackflag","schoolnext:certificate_of_merit","schoolnext:bulletin_board","schoolnext:code_for_students","schoolnext:visual_acuity_chart",
            "schoolnext:text_a","schoolnext:text_b"
    );

    public static final List<String> WINDOW_IDS = List.of(
            "window_small_white", "window_medium_a_white", "window_medium_b_white", "window_large_white","window_largeb_white", "window_largec_white", "window_larged_white",
            "window_corner_white_small", "window_corner_white_large",
            "w_indow_oblique_white", "window_oblique_large_white",
            "window_small_black", "window_medium_a_black", "window_medium_b_black", "window_large_black","window_largeb_black","window_largec_black","window_larged_black",
            "window_corner_black_small", "window_corner_black_large",
            "window_oblique", "window_oblique_large",
            "window_small_blue", "window_medium_a_blue", "window_medium_b_blue", "window_large_blue","window_largeb_blue","window_largec_blue",  "window_larged_blue",
            "window_corner_small_blue", "window_corner_blue",
            "window_oblique_blue", "window_oblique_large_blue",
            "window_small_green", "window_medium_a_green", "window_mediub_b_green", "window_large_green","window_largeb_green","window_largec_green",   "window_larged_green",
            "window_corner_small_green", "window_corner_green",
            "window_oblique_green", "window_oblique_large_green",
            "style_iron_window_corner", "style_iron_window",
            "wooden_window", "old_window"
    );

    public static final List<String> OTHER_IDS = List.of(
            "ac_out_nvidia", "ac_out_amd", "ac_out_intel",
            "ac_out_fake", "ac_out_40_hx","ac_out_690","blackwell_6000","internet_famous_road_sign","anniversary",
            "hdd","dma","schoolnext:error"
    );
    public static final List<TabDef> TABS = List.of(
            new TabDef("traffic", Component.translatable("item_group.citymod.traffic"), "traffic_sign", TRAFFIC_IDS),
            new TabDef("pole", Component.translatable("item_group.citymod.pole"), "pole_joint_double", POLE_IDS),
            new TabDef("city", Component.translatable("item_group.citymod.urban_facilities"), "speed_limit_sign", CITY_IDS),
            new TabDef("furniture", Component.translatable("item_group.citymod.furniture"), "computer_desk_black", FURNITURE_IDS),
            new TabDef("household_appliances", Component.translatable("item_group.citymod.household_appliances"), "ac_out_hd_3", HA_IDS),
            new TabDef("posts", Component.translatable("item_group.citymod.posts"), "post_1691", POST_IDS),
            new TabDef("modern_windows", Component.translatable("item_group.citymod.modern_windows"), "window_largeb_white", WINDOW_IDS),
            new TabDef("lamp", Component.translatable("item_group.citymod.lamp"), "chandelier2", LAMP_IDS),
            new TabDef("building_materials", Component.translatable("item_group.citymod.building_materials"), "ironframe", BuildingMaterials_IDS),
            new TabDef("other", Component.translatable("item_group.citymod.other"), "ac_out_intel", OTHER_IDS)
    );
}