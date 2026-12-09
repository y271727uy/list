package com.list.all;

import com.list.ListMod;
import com.list.all.moditem.ModItemWine;
import com.list.all.moditem.ModItemsEgg;
import com.list.all.moditem.ModItemsJelly;
import com.list.all.moditem.ModItemsMooncake;
import com.list.all.moditem.ModItemsSmokerFish;
import com.list.dsl.registrate.ModOres;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import static com.list.ListMod.REGISTRATE;

public class ModCreativeModeTabs {

    // 创建 DeferredRegister
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ListMod.MODID);

    // 主标签页
    public static final RegistryObject<CreativeModeTab> LIST_TAB = CREATIVE_TABS.register("list", () ->
            CreativeModeTab.builder()
                    .title(REGISTRATE.addLang("itemGroup", ListMod.rl("list"), "List"))  // 语言键: itemGroup.listmod.list
                    .icon(() -> new ItemStack(ModItems.INDUSTRIAL_OSMIUM_CREDIT.get()))
                    .displayItems((parameters, output) -> {

                    output.accept(ModItems.COPPER_GT_CREDIT.get());
                    output.accept(ModItems.CUPRONICKEL_GT_CREDIT.get());
                    output.accept(ModItems.SILVER_GT_CREDIT.get());
                    output.accept(ModItems.GOLD_GT_CREDIT.get());
                    output.accept(ModItems.PLATINUM_GT_CREDIT.get());
                    output.accept(ModItems.OSMIUM_GT_CREDIT.get());
                    output.accept(ModItems.NAQUADAH_GT_CREDIT.get());
                    output.accept(ModItems.NEUTRONIUM_GT_CREDIT.get());
                    output.accept(ModItems.DOGE_COIN.get());
                    output.accept(ModItems.INDUSTRIAL_COPPER_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_SILVER_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_GOLD_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_PLATINUM_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_COPPER_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_SILVER_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_GOLD_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_PLATINUM_CREDIT.get());
                    output.accept(ModItems.INDUSTRIAL_OSMIUM_CREDIT.get());
                    output.accept(ModItems.JUST_BREAD.get());
                    output.accept(ModItems.FOOD_STAR.get());
                    output.accept(ModItems.FISHERY_STAR.get());
                    output.accept(ModItems.FISH_BOOK.get());
                    output.accept(ModItems.FARMING_STAR.get());
                    output.accept(ModItems.FORESTRY_STAR.get());
                    output.accept(ModItems.WEALTH_STAR.get());
                    output.accept(ModItems.ANIMAL_HUSBANDRY_STAR.get());
                    output.accept(ModItems.FARMERS_RANCH_STAR.get());
                    output.accept(ModItems.COPPER_CERTIFICATE.get());
                    output.accept(ModItems.CUPRONICKEL_CERTIFICATE.get());
                    output.accept(ModItems.SILVER_CERTIFICATE.get());
                    output.accept(ModItems.GOLD_CERTIFICATE.get());
                    output.accept(ModItems.PLATINUM_CERTIFICATE.get());
                    output.accept(ModItems.OSMIUM_CERTIFICATE.get());
                    output.accept(ModItems.NAQUADAH_CERTIFICATE.get());
                    output.accept(ModItems.NEUTRONIUM_CERTIFICATE.get());
                    output.accept(ModItems.GUMMY_BEAR.get());       //柑橘味小熊软糖
                    output.accept(ModItems.COOK_ZHURUOLING_EGG.get());
                    output.accept(ModItems.ZHURUOLING_EGG.get());
                    output.accept(ModItems.COLLAPSE_DRONE.get());
                    output.accept(ModItems.COLLAPSE_QUEEN.get());
                    output.accept(ModItems.COLLAPSE_PRINCESS.get());
                    output.accept(ModItems.HARSH_WINTER_CREDIT.get());
                    output.accept(ModBlocks.Y271727UY_PLUSHIE.get());
                    output.accept(ModBlocks.DANCINGSNOW_PLUSHIE.get());
                    output.accept(ModBlocks.TEDXENON_PLUSHIE.get());
                    output.accept(ModBlocks.ZHURUOLING_PLUSHIE.get());
                    output.accept(ModBlocks.HAOZ_DAHA_PLUSHIE.get());
                    output.accept(ModBlocks.SISISISIJIE_PLUSHIE.get());
                    output.accept(ModBlocks.PIG_PLUSHIE.get());
                    //output.accept(ModBlocks..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModBlocks.TREE_COMPOST.get());  //树坑
                    output.accept(ModBlocks.FISHPOND_CORE.get());
                    output.accept(ModBlocks.FISHSMOKER.get());
                    output.accept(ModBlocks.GREENHOUSE_FURNACE.get());
                    output.accept(ModBlocks.FORESTRY_GREENHOUSE.get());
                    output.accept(ModBlocks.FORESTRY_HYBRIDIZER.get());
                    output.accept(ModBlocks.GREENHOUSE_CASING.get());
                    output.accept(ModBlocks.TAPPER.get());
                    })
                    .build()
    );
 

    // 鱼类标签页
    public static final RegistryObject<CreativeModeTab> FISH_TAB = CREATIVE_TABS.register("crops_fish", () ->
            CreativeModeTab.builder()
                    .title(REGISTRATE.addLang("itemGroup", ListMod.rl("crops_fish"), "Fish"))  // 语言键: itemGroup.listmod.crops
                    .icon(() -> new ItemStack(ModItems.DUNGENESS_CRAB.get()))
                    .displayItems((parameters, output) -> {

                    output.accept(ModItems.EMPEROR_CRAB.get());
                    output.accept(ModItems.JONAH_CRAB.get());
                    output.accept(ModItems.PELAGIC_SWIMMING_CRAB.get());
                    output.accept(ModItems.DUNGENESS_CRAB.get());
                    output.accept(ModItems.SWIMMING_CRAB.get());
                    output.accept(ModItems.HERMIT_CRAB.get());
                    output.accept(ModItems.RIVER_CRAB.get());  //河蟹
                    output.accept(ModItems.BLUE_LOBSTER.get());    //蓝龙虾
                    output.accept(ModItems.MARBLED_LOBSTER.get());  //锦绣龙虾
                    output.accept(ModItems.DEEP_SEA_STAG_SHRIMP.get());  //深海鳌虾
                    output.accept(ModItems.GREASYBACK_SHRIMP.get());    //基围虾
                    output.accept(ModItems.MANTIS_SHRIMP.get());    //濑尿虾
                    output.accept(ModItems.RIVER_SHRIMP.get());
                    output.accept(ModItems.CONCH.get());
                    //output.accept(ModItems.甲鱼.get());
                    output.accept(ModItems.GRASS_CARP.get());      //草鱼
                    output.accept(ModItems.SINIPERCA_CHUATSI.get());   //鳜鱼
                    output.accept(ModItems.LARGE_YELLOW_CROAKER.get());   //大黄鱼
                    output.accept(ModItems.SILVER_POMFRET.get());   //银鲳鱼
                    output.accept(ModItems.TURBOT.get());   //多宝鱼
                    output.accept(ModItems.RED_GROUPER.get());   //红石斑鱼
                    output.accept(ModItems.PARROTFISH.get());   //鹦嘴鱼
                    output.accept(ModItems.CAMOUFLAGE_GROUPER.get());   //苏眉鱼
                    output.accept(ModItems.KOI.get());    //锦鲤
                    output.accept(ModItems.THREADFIN_BREAM.get());         // 鸡鱼
                    output.accept(ModItems.CHECKERBOARD_WRASSE.get());     // 云斑海猪鱼
                    output.accept(ModItems.MORAY_EEL.get());               // 海鳗
                    output.accept(ModItems.SPANISH_MACKEREL.get());        // 鲅鱼
                    output.accept(ModItems.STRIPED_BASS.get());            // 条纹鲈鱼
                    output.accept(ModItems.BIGHEAD_CARP.get());            // 鳙鱼o
                    output.accept(ModItems.CHINESE_SHAD.get());            // 鲥鱼
                    output.accept(ModItems.PACIFIC_SAURY.get());           // 秋刀鱼
                    output.accept(ModItems.FIRE_RAT_FISH.get());           // 火鼠鱼
                    output.accept(ModItems.ICETHORN_FISH.get());           // 冰棘鱼
                    output.accept(ModItems.SNAKEHEAD_FISH.get());          // 蛇鱼
                    output.accept(ModItems.RED_SNAPPER.get());             // 红鲷鱼
                    output.accept(ModItems.DEVIL_RAY.get());               // 魔鬼鱼
                    output.accept(ModItems.LONGJAW_COILIA.get());          // 长颌鲚
                    output.accept(ModItems.SMALL_WHITEBAIT.get());         // 小银鱼
                    output.accept(ModItems.ROSY_BARB.get());               // 胭脂鱼
                    output.accept(ModItems.ANCHOVY.get());                 // 凤尾鱼
                    output.accept(ModItems.HORSEFACE_FISH.get());          // 马面鱼
                    output.accept(ModItems.RICE_PADDY_EEL.get());          // 黄鳝
                    output.accept(ModItems.FLUKE.get());               // 鲽鱼
                    output.accept(ModItems.BLACK_AMUR_BREAM.get());        // 乌青鱼
                    output.accept(ModItems.BREAM.get());                   // 鳊鱼
                    output.accept(ModItems.SARDINE.get());                 // 沙丁鱼
                    output.accept(ModItems.SEA_BASS.get());                // 海鲈鱼
                    output.accept(ModItems.RED_SONG_CARP.get());           // 红歌鲤
                    output.accept(ModItems.BARRACUDA.get());               // 巴浪鱼
                    output.accept(ModItems.THREE_KNIFE_FISH.get());        // 三刀鱼
                    output.accept(ModItems.HORSEHEAD_FISH.get());          // 马头鱼
                    output.accept(ModItems.FLOWER_SPOTTED_GROUPER.get());  // 花英斑
                    output.accept(ModItems.DEEP_SEA_SALMON.get());         // 深海鲑鱼
                    output.accept(ModItems.BLUE_FLYING_FISH.get());        // 蓝飞鱼
                    output.accept(ModItems.RED_TILAPIA.get());              // 红罗非鱼
                    //output.accept(ModItems..get());  //比目鱼
                    //output.accept(ModItems.FLYING_FISH.get());             // 飞鱼
                    output.accept(ModItems.RAINFISH.get());                // 雨鱼
                    output.accept(ModItems.WHITE_STRIPE_FISH.get());       // 白条鱼
                    output.accept(ModItems.RED_STINGRAY.get());            // 赤魟
                    output.accept(ModItems.NEEDLEFISH.get());              // 针鱼
                    output.accept(ModItems.SOLE_FISH.get());               // 鲽鱼
                    output.accept(ModItems.TONGUE_SOLE.get());           // 龙利鱼
                    output.accept(ModItems.CLOWNFISH.get());           // 小丑鱼
                    output.accept(ModItems.CHUB_MACKEREL.get());           // 青花鱼
                    output.accept(ModItems.CHINESE_PERCH.get());           // 桂鱼
                    output.accept(ModItems.HAIRTAIL.get());                // 带鱼
                    output.accept(ModItems.CHUM_SALMON.get());             // 大马哈鱼
                    //output.accept(ModItems.BLACKFIN_SHARK.get());          // 乌翅真鲨
                    //output.accept(ModItems.BLOOD_RED_DRAGONFISH.get());    // 血红龙
                    //output.accept(ModItems.RED_SEA_GOLDEN_BUTTERFLY.get()); // 红海黄金蝶
                    //output.accept(ModItems.PURPLE_SEA_JELLYFISH.get());    // 紫海刺水母
                    //output.accept(ModItems.CROWN_DOGHEAD.get());           // 皇冠狗头
                    //output.accept(ModItems.FLOWER_HIGHHEAD_DRAGONEYE.get());// 花高头龙睛
                    //output.accept(ModItems.STRIPED_SEAHORSE.get());        // 线纹海马
                    //output.accept(ModItems.YELLOWTAIL_BLUE_DEMON.get());   // 黄尾蓝魔
                    //output.accept(ModItems.PERUVIAN_FAIRYFISH.get());      // 秘鲁神仙
                    //output.accept(ModItems.THREE_SPOTTED_ROCKETFISH.get());// 三间火箭
                    //output.accept(ModItems.RED_SWORDFISH.get());           // 红剑
                    //output.accept(ModItems.LUZON_SPINY_STARFISH.get());    // 吕宋棘海星
                    //output.accept(ModItems.RED_BELLIED_PIRANHA.get());     // 红腹食人鲳
                    //output.accept(ModItems.GRASS_CARP_KING.get());            //草鱼王
                    //output.accept(ModItems.RIVER_SHRIMP_KING.get());          //对虾王
                    //output.accept(ModItems.RIVER_CRAB_KING.get());            //河蟹王
                    //output.accept(ModItems.CARP_KING.get());                  //鲤鱼王
                    //output.accept(ModItems.PUFFERFISH_KING.get());            //河豚王
                    //output.accept(ModItems.CATFISH_KING.get());               //鲶鱼王
                    //output.accept(ModItems.MANDARIN_FISH_KING.get());         //鳜鱼王（桂花鱼）
                    //output.accept(ModItems.RED_TILAPIA_KING.get());           //红罗非鱼王
                    //output.accept(ModItems.LARGE_YELLOW_CROAKER_KING.get());  //大黄鱼王
                    //output.accept(ModItems.SILVER_POMFRET_KING.get());        //银鲳鱼王
                    //output.accept(ModItems.HAIRTAIL_KING.get());              //带鱼王
                    //output.accept(ModItems.TURBOT_KING.get());                //多宝鱼王
                    //output.accept(ModItems.RED_GROUPER_KING.get());           //红石斑鱼王
                    //output.accept(ModItems.SALMON_KING.get());                //鲑鱼王
                    //output.accept(ModItems.PARROT_FISH_KING.get());           //鹦嘴鱼王
                    //output.accept(ModItems.LOBSTER_KING.get());               //龙虾王
                    //output.accept(ModItems.NAPOLEON_FISH_KING.get());         //苏眉鱼王（拿破仑鱼）
                    //output.accept(ModItems.THREADFIN_BREAM_KING.get());       //鸡鱼王（多指鸡鱼/鲷类，最常见为鲷科 Threadfin Bream）
                    //output.accept(ModItems.SQUID_KING.get());                 //鱿鱼王
                    //output.accept(ModItems.CHECKERBOARD_WRASSE_KING.get());   //云斑海猪鱼王
                    //output.accept(ModItems.MORAY_EEL_KING.get());             //海鳗王
                    //output.accept(ModItems.SOFTSHELL_TURTLE_KING.get());      //甲鱼王
                    //output.accept(ModItems.SWIMMING_CRAB_KING.get());         //梭子蟹王
                    //output.accept(ModItems.SPANISH_MACKEREL_KING.get());      //鲅鱼王
                    //output.accept(ModItems.STRIPED_BASS_KING.get());          //条纹鲈鱼王
                    //output.accept(ModItems.RAINBOW_TROUT_KING.get());         //虹鳟鱼王
                    //output.accept(ModItems.BLUEGILL_KING.get());              //蓝鳃太阳鱼王
                    //output.accept(ModItems.BIGHEAD_CARP_KING.get());          //鳙鱼王
                    //output.accept(ModItems.PACIFIC_SAURY_KING.get());         //秋刀鱼王
                    //output.accept(ModItems.RAINFISHI_KING.get());             //雨鱼王
                    //output.accept(ModItems.FIRE_MOUSEFISH_KING.get());        //火鼠鱼王（幻想生物，保留直译）
                    //output.accept(ModItems.ICE_THORN_FISH_KING.get());        //冰棘鱼王（幻想生物直译）
                    //output.accept(ModItems.SNAKEHEAD_KING.get());             //蛇鱼王（黑鱼 Snakehead）
                    //output.accept(ModItems.SOLE_FISH_KING.get());             //龙利鱼王（多指鲽目 Sole 或 Flounder，这里取 Sole）
                    //output.accept(ModItems.RED_SNAPPER_KING.get());           //红鲷鱼王
                    //output.accept(ModItems.TOPMOUTH_GUDGEON_KING.get());      //白条鱼王（常见“白条鱼”= Topmouth gudgeon）
                    //output.accept(ModItems.TUNA_KING.get());                  //金枪鱼王
                    //output.accept(ModItems.CLOWNFISH_KING.get());             //小丑鱼王
                    //output.accept(ModItems.MANTA_RAY_KING.get());             //魔鬼鱼王（Manta Ray）
                    //output.accept(ModItems.COCKLE.get());                 //鸟蛤（就是鸟贝） cockle      //蟹 虾 贝 软体 鱼
                    //output.accept(ModItems.CLAM.get());                   // 蚌（游戏中为 Clam）
                    //output.accept(ModItems.OYSTER.get());                 // 牡蛎
                    //output.accept(ModItems.NAUTILUS_SHELL.get());         // 玉蜀螺（官方：Nautilus Shell）
                    //output.accept(ModItems.CRIMSONFISH.get());            // 绯红鱼（传奇鱼之一：Crimsonfish）
                    //output.accept(ModItems.LEGEND.get());                 // 传说之鱼（Legend）
                    //output.accept(ModItems.GLACIERFISH.get());            // 冰川鱼（Glacierfish）
                    //output.accept(ModItems.MUTANT_CARP.get());            // 变种鲤鱼（Mutant Carp）
                    //output.accept(ModItems.SON_OF_CRIMSONFISH.get());     // 绯红鱼之子（Son of Crimsonfish）
                    //output.accept(ModItems.Ms_ANGELFISH.get());           // 雌𩽾𩾌鱼
                    //output.accept(ModItems.LEGEND_II.get());              // 传说之鱼二代（Legend II）
                    //output.accept(ModItems.GLACIERFISH_JR.get());         // 小冰川鱼（Glacierfish Jr.）
                    //output.accept(ModItems.RADIOACTIVE_CARP.get());       // 放射性鲤鱼（Radioactive Carp）
                    output.accept(ModItems.MIDNIGHT_SQUID.get());           // 午夜鱿鱼
                    //output.accept(ModItems.GHOSTFISH.get());              // 幽灵鱼（Ghostfish）
                    //output.accept(ModItems.BLOBFISH.get());               // 水滴鱼（Blobfish）
                    //output.accept(ModItems.GOBY.get());                   // 虾虎鱼（Goby，游戏未收录，为通用译名）
                    output.accept(ModItems.BLUE_DISCUS.get());              // 蓝铁饼鱼
                    output.accept(ModItems.LIONFISH.get());                 // 狮子鱼
                    output.accept(ModItems.STINGRAY.get());                 // 黄貂鱼
                    //output.accept(ModItems.SLIMEJACK.get());              // 史莱姆鱼（Slimejack）
                    //output.accept(ModItems.VOID_SALMON.get());            // 虚空鲑鱼（Void Salmon）
                    //output.accept(ModItems.WOODSKIP.get());               // 木跃鱼（Woodskip）
                    output.accept(ModItems.LINGCOD.get());                  // 蛇齿单线鱼
                    //output.accept(ModItems.HERRING.get());                // 西鲱（Herring）
                    //output.accept(ModItems.CHUB.get());                   // 大头鱼（Chub）
                    output.accept(ModItems.TIGER_TROUT.get());              // 虎纹鳟鱼
                    output.accept(ModItems.STURGEON.get());                 // 鲟鱼
                    output.accept(ModItems.MIDNIGHT_CARP.get());            // 午夜鲤鱼
                    //output.accept(ModItems.SAND_FISH.get());              // 沙鱼（Sandfish）
                    //output.accept(ModItems.LAVA_EEL.get());               // 岩浆鳗鱼（Lava Eel）
                    //output.accept(ModItems.ICE_PIP.get());                // 冰柱鱼（Ice Pip）
                    //output.accept(ModItems.STONEFISH.get());              // 石鱼（Stonefish）
                    //output.accept(ModItems.SPIRIT_EEL.get());             // 鬼鱼（Spirit Eel）
                    output.accept(ModItems.STICHOPUS_HERRMANNI.get());      // 赫氏刺参
                    output.accept(ModItems.PURPLE_SEA_CUCUMBER.get());      // 紫刺参
                    output.accept(ModItems.RED_MULLET.get());               // 红鲻鱼
                    //output.accept(ModItems.SUNFISH.get());                // 太阳鱼（Sunfish）
                    //output.accept(ModItems.CoconutCrab.get());  //椰子蟹  现实
                    //output.accept(ModItems.SpiderCrab.get());  //蜘蛛蟹
                    //output.accept(ModItems.SnowCrab.get());  //雪蟹
                    //output.accept(ModItems.CrystalCrab.get());  //水晶蟹（商品名称一般是澳洲雪蟹，事实上和雪蟹没有半毛钱关系）
                    //output.accept(ModItems.RedKingCrab.get());  //松叶蟹（注意：松叶蟹对应 red king crab / japanese king crab）
                    //output.accept(ModItems.TigerCrab.get());  //老虎蟹
                    //output.accept(ModItems.GiantMudCrab.get());  //甘氏巨鳌蟹
                    //output.accept(ModItems.MyanmarMudCrab.get());  //缅甸青蟹
                    //output.accept(ModItems.ChineseHorseshoeCrab.get());  //中华鲎
                    //output.accept(ModItems.GiantMarineLobster.get());  //巨象真龙虾
                    //output.accept(ModItems.EuropeanLobster.get());  //欧洲龙虾  这玩意我吃过，我记得是蓝色的
                    //output.accept(ModItems.SouthAustraliaRockLobster.get());  //南澳岩龙虾
                    output.accept(ModItems.CRAYFISH.get());  //小龙虾
                    output.accept(ModItems.TASMANIAN_GIANT_FRESHWATER_CRAYFISH.get());  //塔斯马尼亚巨型淡水龙虾
                    //output.accept(ModItems.FitzroyRiverYabby.get());  //费氏巨鳌虾
                    //output.accept(ModItems.TriangleYabby.get());  //三角巨鳌虾
                    output.accept(ModItems.EUASTACUS_ARMATUS.get());  //墨累河白刺鳌虾
                    output.accept(ModItems.AUSTRALIA_CHERAX_QUADRICARINATUS.get());  //澳洲红鳌虾
                    output.accept(ModItems.MARRON_CRAYFISH.get());  //马龙鳌虾
                    output.accept(ModItems.CAMBAROIDES_DAURICUS.get());  //中华长白山鳌虾 其实是蝲蛄
                    //output.accept(ModItems.SlipperLobster.get());  //琵琶虾
                    //output.accept(ModItems.MantisShrimp.get());  //螳螂虾
                    //output.accept(ModItems.RhinocerosShrimp.get());  //非洲犀牛虾
                    //output.accept(ModItems.GiantRiverPrawn.get());  //罗氏沼虾
                    //output.accept(ModItems.BotaniShrimp.get());  //牡丹虾
                    //output.accept(ModItems.GrapeShrimp.get());  //葡萄虾
                    //output.accept(ModItems.GiantIsopod.get());  //大王具足虫
                    //output.accept(ModItems.NewZealandBlackFootAbalone.get());  //新西兰黑金鲍
                    //output.accept(ModItems.AustralianGoldenAbalone.get());  //澳洲黄金鲍
                    //output.accept(ModItems.AlaskaRedAbalone.get());  //阿拉斯加红鲍
                    //output.accept(ModItems.AustralianBlacklipAbalone.get());  //澳洲黑唇鲍
                    //output.accept(ModItems.AustralianGreenlipAbalone.get());  //澳洲青唇鲍
                    //output.accept(ModItems.GooseneckBarnacle.get());  //鹅颈藤壶
                    //output.accept(ModItems.VolcanicBarnacle.get());  //火山口藤壶
                    //output.accept(ModItems.Geoduck.get());  //象拔蚌
                    //output.accept(ModItems.CoconutSnail.get());  //椰子螺
                    //output.accept(ModItems.AfricanTurboSnail.get());  //非洲涡螺
                    //output.accept(ModItems.CatseyeSnail.get());  //猫眼螺
                    //output.accept(ModItems.FlowerSnail.get());  //花螺
                    //output.accept(ModItems.QueenConch.get());  //响螺
                    //output.accept(ModItems.FragrantConch.get());  //香螺
                    //output.accept(ModItems.MudSnail.get());  //泥螺
                    //output.accept(ModItems.FieldSnail.get());  //田螺
                    //output.accept(ModItems.NailSnail.get());  //钉螺
                    //output.accept(ModItems.RiverSnail.get());  //螺狮
                    //output.accept(ModItems.JadeSnail.get());  //翡翠螺
                    //output.accept(ModItems.FreshwaterClam.get());  //河蚬（淡水蛤蜊）
                    //output.accept(ModItems.ArcticSurfClam.get());  //北极贝
                    //output.accept(ModItems.Scallop.get());  //扇贝
                    //output.accept(ModItems.Clam.get());  //蛤蜊
                    //output.accept(ModItems.RazorClam.get());  //竹蛏
                    //output.accept(ModItems.BloodCockle.get());  //血蛤
                    //output.accept(ModItems.ChineseMahuaClam.get());  //中华马珂蛤
                    //output.accept(ModItems.WaterPineClam.get());  //水松贝
                    //output.accept(ModItems.AsariClam.get());  //文蛤
                    //output.accept(ModItems.Akabai.get());  //赤贝
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems.辽参.get());
                    //output.accept(ModItems.日本海参.get());
                    //output.accept(ModItems.太平洋刺参.get());
                    //output.accept(ModItems.阿拉斯加红海参.get());
                    //output.accept(ModItems.紫海胆.get());
                    //output.accept(ModItems.绿海胆.get());
                    //output.accept(ModItems.红海胆.get());
                    //output.accept(ModItems.月亮鱼.get());
                    //output.accept(ModItems.龙趸石斑鱼.get());
                    //output.accept(ModItems.马林鱼（剑鱼）.get());
                    //output.accept(ModItems.鲣鱼.get());
                    //output.accept(ModItems.泥鳅.get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());                  //长江鲥鱼 蓝旗金枪鱼 黄旗金枪鱼 皇带鱼 欧洲鳗鱼 帝王鲑

                     })
                    .build()
    );



                    //output.accept(ModItems.蓝龙虾.get());
                    //output.accept(ModItems.锦绣龙虾.get());
                    //output.accept(ModItems.深海鳌虾.get());
                    //output.accept(ModItems.基围虾.get());
                    //output.accept(ModItems.濑尿虾.get());
                    //output.accept(ModItems.河虾.get());
                    //output.accept(ModItems.海螺片.get());
                    //output.accept(ModItems.生草鱼片.get());
                    //output.accept(ModItems.生蕨鱼片.get());
                    //output.accept(ModItems.生大黄鱼片.get());
                    //output.accept(ModItems.生银鲳鱼片.get());
                    //output.accept(ModItems.生多宝鱼片.get());
                    //output.accept(ModItems.生红石斑鱼片.get());
                    //output.accept(ModItems.生鹦嘴鱼片.get());
                    //output.accept(ModItems.生苏眉鱼片.get());
                    //output.accept(ModItems.生锦鲤片.get());
                    //output.accept(ModItems.生鸡鱼片.get());
                    //output.accept(ModItems.生云斑海猪鱼片.get());
                    //output.accept(ModItems.生海鳗片.get());
                    //output.accept(ModItems.生鲅鱼片.get());
                    //output.accept(ModItems.生条纹鲈鱼片.get());
                    //output.accept(ModItems.生鳙鱼片.get());
                    //output.accept(ModItems.生鲥鱼片.get());
                    //output.accept(ModItems.生秋刀鱼片.get());
                    //output.accept(ModItems.生火鼠鱼片.get());
                    //output.accept(ModItems.生冰棘鱼片.get());
                    //output.accept(ModItems.生蛇鱼片.get());
                    //output.accept(ModItems.生红鲷鱼片.get());
                    //output.accept(ModItems.生魔鬼鱼片.get());
                    //output.accept(ModItems.生长颌鲚片.get());
                    //output.accept(ModItems.生小银鱼片.get());
                    //output.accept(ModItems.生胭脂鱼片.get());
                    //output.accept(ModItems.生凤尾鱼片.get());
                    //output.accept(ModItems.生马面鱼片.get());
                    //output.accept(ModItems.生黄鳝片.get());
                    //output.accept(ModItems.生鲽鱼片.get());
                    //output.accept(ModItems.生乌青鱼片.get());
                    //output.accept(ModItems.生鳊鱼片.get());
                    //output.accept(ModItems.生沙丁鱼片.get());
                    //output.accept(ModItems.生海鲈鱼片.get());
                    //output.accept(ModItems.生红歌鲤片.get());
                    //output.accept(ModItems.生巴浪鱼片.get());
                    //output.accept(ModItems.生三刀鱼片.get());
                    //output.accept(ModItems.生马头鱼片.get());
                    //output.accept(ModItems.生花英斑片.get());
                    //output.accept(ModItems.生深海鲑鱼片.get());
                    //output.accept(ModItems.生蓝飞鱼片.get());
                    //output.accept(ModItems.生飞鱼片.get());
                    //output.accept(ModItems.生雨鱼片.get());
                    //output.accept(ModItems.生白条鱼片.get());
                    //output.accept(ModItems.生赤魟片.get());
                    //output.accept(ModItems.生针鱼片.get());
                    //output.accept(ModItems.生龙利鱼片.get());
                    //output.accept(ModItems.生青花鱼片.get());
                    //output.accept(ModItems.生桂鱼片.get());
                    //output.accept(ModItems.生带鱼片.get());
                    //output.accept(ModItems.生大马哈鱼片.get())
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());




     //卵
    public static final RegistryObject<CreativeModeTab> EGG_TAB = CREATIVE_TABS.register("list_egg", () ->
            CreativeModeTab.builder()
                    .title(REGISTRATE.addLang("itemGroup", ListMod.rl("list_egg"), "Egg"))  // 语言键: itemGroup.listmod.list
                    .icon(() -> new ItemStack(ModItemsEgg.EMPEROR_CRAB_EGG.get()))
                    .displayItems((parameters, output) -> {
                         output.accept(ModItemsEgg.EMPEROR_CRAB_EGG.get());
                    output.accept(ModItemsEgg.JONAH_CRAB_EGG.get());
                    output.accept(ModItemsEgg.PELAGIC_SWIMMING_CRAB_EGG.get());
                    output.accept(ModItemsEgg.DUNGENESS_CRAB_EGG.get());
                    output.accept(ModItemsEgg.SWIMMING_CRAB_EGG.get());
                    output.accept(ModItemsEgg.HERMIT_CRAB_EGG.get());
                    output.accept(ModItemsEgg.RIVER_CRAB_EGG.get());
                    output.accept(ModItemsEgg.BLUE_LOBSTER_EGG.get());
                    output.accept(ModItemsEgg.MARBLED_LOBSTER_EGG.get());
                    output.accept(ModItemsEgg.DEEP_SEA_STAG_SHRIMP_EGG.get());
                    output.accept(ModItemsEgg.VANNAMEI_SHRIMP_EGG.get());
                    output.accept(ModItemsEgg.MANTIS_SHRIMP_EGG.get());
                    output.accept(ModItemsEgg.RIVER_SHRIMP_EGG.get());
                    //output.accept(ModItems.海螺卵.get());
                    //output.accept(ModItems.甲鱼卵.get());
                    output.accept(ModItemsEgg.GRASS_CARO_EGG.get());
                    output.accept(ModItemsEgg.SINIPERCA_CHUATSI_EGG.get());
                    output.accept(ModItemsEgg.LARGE_YELLOW_CROAKER_EGG.get());
                    output.accept(ModItemsEgg.SILVER_POMFRET_EGG.get());
                    output.accept(ModItemsEgg.TURBOT_EGG.get());
                    output.accept(ModItemsEgg.RED_GROUPER_EGG.get());
                    output.accept(ModItemsEgg.PARROT_FISH_EGG.get());
                    output.accept(ModItemsEgg.CAMOUFLAGE_GROUPER_EGG.get());
                    output.accept(ModItemsEgg.KOI_EGG.get());   //锦鲤卵
                    output.accept(ModItemsEgg.THREADFIN_BREAM_EGG.get());
                    output.accept(ModItemsEgg.CHECKERBOARD_WRASSE_EGG.get());
                    output.accept(ModItemsEgg.MORAY_EEL_EGG.get());
                    output.accept(ModItemsEgg.SPANISH_MACKEREL_EGG.get());
                    output.accept(ModItemsEgg.STRIPED_BASS_EGG.get());
                    output.accept(ModItemsEgg.BIGHEAD_CARP_EGG.get());
                    output.accept(ModItemsEgg.CHINESE_SHAD_EGG.get());
                    output.accept(ModItemsEgg.PACIFIC_SAURY_EGG.get());
                    output.accept(ModItemsEgg.FIRE_RAT_FISH_EGG.get());
                    output.accept(ModItemsEgg.ICETHORN_FISH_EGG.get());
                    output.accept(ModItemsEgg.SNAKEHEAD_FISH_EGG.get());          // 蛇鱼卵
                    output.accept(ModItemsEgg.RED_SNAPPER_EGG.get());             // 红鲷鱼卵
                    output.accept(ModItemsEgg.DEVIL_RAY_EGG.get());               // 魔鬼鱼卵
                    output.accept(ModItemsEgg.LONGJAW_COILIA_EGG.get());          // 长颌鲚卵
                    output.accept(ModItemsEgg.SMALL_WHITEBAIT_EGG.get());         // 小银鱼卵
                    output.accept(ModItemsEgg.ROSY_BARB_EGG.get());               // 胭脂鱼卵
                    output.accept(ModItemsEgg.ANCHOVY_EGG.get());                 // 凤尾鱼卵
                    output.accept(ModItemsEgg.HORSEFACE_FISH_EGG.get());          // 马面鱼卵
                    output.accept(ModItemsEgg.RICE_PADDY_EEL_EGG.get());          // 黄鳝卵
                    output.accept(ModItemsEgg.FLUKE_EGG.get());                   // 鲽鱼卵
                    output.accept(ModItemsEgg.BLACK_AMUR_BREAM_EGG.get());        // 乌青鱼卵
                    output.accept(ModItemsEgg.BREAM_EGG.get());                   // 鳊鱼卵
                    output.accept(ModItemsEgg.SARDINE_EGG.get());                 // 沙丁鱼卵
                    output.accept(ModItemsEgg.SEA_BASS_EGG.get());                // 海鲈鱼卵
                    output.accept(ModItemsEgg.RED_SONG_CARP_EGG.get());           // 红歌鲤卵
                    output.accept(ModItemsEgg.BARRACUDA_EGG.get());               // 巴浪鱼卵
                    output.accept(ModItemsEgg.THREE_KNIFE_FISH_EGG.get());        // 三刀鱼卵
                    output.accept(ModItemsEgg.HORSEHEAD_FISH_EGG.get());          // 马头鱼卵
                    output.accept(ModItemsEgg.FLOWER_SPOTTED_GROUPER_EGG.get());  // 花英斑卵
                    output.accept(ModItemsEgg.DEEP_SEA_SALMON_EGG.get());         // 深海鲑鱼卵
                    output.accept(ModItemsEgg.BLUE_FLYING_FISH_EGG.get());        // 蓝飞鱼卵
                    output.accept(ModItemsEgg.FLYING_FISH_EGG.get());             // 飞鱼卵
                    output.accept(ModItemsEgg.RAINFISH_EGG.get());                // 雨鱼卵
                    output.accept(ModItemsEgg.WHITE_STRIPE_FISH_EGG.get());       // 白条鱼卵
                    output.accept(ModItemsEgg.RED_STINGRAY_EGG.get());            // 赤魟卵
                    output.accept(ModItemsEgg.NEEDLEFISH_EGG.get());              // 针鱼卵
                    output.accept(ModItemsEgg.SOLE_FISH_EGG.get());               // 龙利鱼卵
                    output.accept(ModItemsEgg.CHUB_MACKEREL_EGG.get());           // 青花鱼卵
                    output.accept(ModItemsEgg.CHINESE_PERCH_EGG.get());           // 桂鱼卵
                    output.accept(ModItemsEgg.HAIRTAIL_EGG.get());                // 带鱼卵
                    output.accept(ModItemsEgg.CHUM_SALMON_EGG.get());             // 大马哈鱼卵
                    output.accept(ModItemsEgg.BLACKFIN_SHARK_EGG.get());          // 乌翅真鲨卵
                    output.accept(ModItemsEgg.BLOOD_RED_DRAGONFISH_EGG.get());    // 血红龙卵
                    output.accept(ModItemsEgg.RED_SEA_GOLDEN_BUTTERFLY_EGG.get()); // 红海黄金蝶卵
                    output.accept(ModItemsEgg.PURPLE_SEA_JELLYFISH_EGG.get());    // 紫海刺水母卵
                    output.accept(ModItemsEgg.CROWN_DOGHEAD_EGG.get());           // 皇冠狗头卵
                    output.accept(ModItemsEgg.FLOWER_HIGHHEAD_DRAGONEYE_EGG.get());// 花高头龙睛卵
                    output.accept(ModItemsEgg.STRIPED_SEAHORSE_EGG.get());        // 线纹海马卵
                    output.accept(ModItemsEgg.YELLOWTAIL_BLUE_DEMON_EGG.get());   // 黄尾蓝魔卵
                    output.accept(ModItemsEgg.PERUVIAN_FAIRYFISH_EGG.get());      // 秘鲁神仙卵
                    output.accept(ModItemsEgg.THREE_SPOTTED_ROCKETFISH_EGG.get());// 三间火箭卵
                    output.accept(ModItemsEgg.RED_SWORDFISH_EGG.get());           // 红剑卵
                    output.accept(ModItemsEgg.LUZON_SPINY_STARFISH_EGG.get());    // 吕宋棘海星卵
                    output.accept(ModItemsEgg.RED_BELLIED_PIRANHA_EGG.get());     // 红腹食人鲳卵
                    output.accept(ModItemsEgg.LAVA_PUFFERFISH_EGG.get());  //熔岩河豚卵
                    output.accept(ModItemsEgg.OBSIDIANFISH_EGG.get());
                    output.accept(ModItemsEgg.SEARING_COD_EGG.get());
                    output.accept(ModItemsEgg.BONEFISH_EGG.get());
                    output.accept(ModItemsEgg.WITHER_BONEFISH_EGG.get());
                    output.accept(ModItemsEgg.BLAZEFISH_EGG.get());
                    output.accept(ModItemsEgg.MAGMACUBEFISH_EGG.get());
                    output.accept(ModItemsEgg.GLOWDINE_EGG.get());
                    output.accept(ModItemsEgg.SOULSUCKER_EGG.get());
                    output.accept(ModItemsEgg.FORTRESS_GROUPER_EGG.get());
                    output.accept(ModItemsEgg.EYEBALL_FISH_EGG.get());  //眼球鱼卵
                    output.accept(ModItemsEgg.FLAME_SQUAT_LOBSTER_EGG.get());    // 烈焰铠甲虾卵
                    output.accept(ModItemsEgg.OBSIDIAN_SWORD_FISH_EGG.get());    // 黑曜石剑鱼卵
                    output.accept(ModItemsEgg.STEAM_FLYING_FISH_EGG.get());      // 蒸汽飞鱼卵
                    output.accept(ModItemsEgg.AGNI_FISH_EGG.get());              // 火神鱼卵
                    output.accept(ModItemsEgg.AROWANA_FISH_EGG.get());           // 龙鱼卵
                    output.accept(ModItemsEgg.QUARTZ_FISH_EGG.get());            // 石英鱼卵
                    output.accept(ModItemsEgg.SCALY_FOOT_SNAIL_EGG.get());       // 鳞足蜗牛卵
                    output.accept(ModItemsEgg.YETI_CRAB_EGG.get());              // 雪人蟹卵
                    output.accept(ModItemsEgg.LAVA_LAMPREY_EGG.get());           // 熔岩七鳃鳗卵
                    output.accept(ModItemsEgg.EYELASH_EGG.get());                    // 睫鱼卵
                    output.accept(ModItemsEgg.SPINDLEFISH_EGG.get());                // 纺锤鲉卵
                    output.accept(ModItemsEgg.SNOWFLAKE_EGG.get());                  // 雪尾鱼卵
                    output.accept(ModItemsEgg.AERO_MONO_EGG.get());                  // 气旋鲳鱼卵
                    output.accept(ModItemsEgg.PICKLEFISH_EGG.get());                 // 泡菜鱼卵
                    output.accept(ModItemsEgg.AMBER_GOBY_EGG.get());                 // 琥珀虾虎鱼卵
                    output.accept(ModItemsEgg.BEAKED_HERRING_EGG.get());             // 喙鲱鱼卵
                    output.accept(ModItemsEgg.BLIND_SAILFIN_EGG.get());              // 盲帆鳍鱼卵
                    output.accept(ModItemsEgg.CIRCUS_FISH_EGG.get());                // 马戏鱼卵
                    output.accept(ModItemsEgg.COPPERFLAME_ANTHIAS_EGG.get());        // 铜焰花鮨卵
                    output.accept(ModItemsEgg.DEMON_HERRING_EGG.get());              // 恶魔鲱鱼卵
                    output.accept(ModItemsEgg.DROOPING_GOURAMI_EGG.get());           // 垂丝攀鲈卵
                    output.accept(ModItemsEgg.DUALITY_DAMSELFISH_EGG.get());         // 阴阳雀鲷卵
                    output.accept(ModItemsEgg.FORKFISH_EGG.get());                   // 叉鱼卵
                    output.accept(ModItemsEgg.HATCHETFISH_EGG.get());                // 斧鱼卵
                    output.accept(ModItemsEgg.SNEEP_SNORP_EGG.get());                // 长鼻鱼卵
                    output.accept(ModItemsEgg.TRIPLE_TWIRL_PLECO_EGG.get());         // 三旋甲鲶卵
                    output.accept(ModItemsEgg.SAILOR_BARB_EGG.get());                // 水手钩鱼卵
                    output.accept(ModItemsEgg.BARK_ANGELFISH_EGG.get());             // 树皮神仙鱼卵
                    output.accept(ModItemsEgg.BOULTI_EGG.get());            // 尼罗罗非鱼卵
                    output.accept(ModItemsEgg.CAPITAINE_EGG.get());         // 尼罗河尖吻鲈卵
                    output.accept(ModItemsEgg.SYNODONTIS_EGG.get());        // 反游猫鱼卵
                    output.accept(ModItemsEgg.SMALLMOUTH_BASS_EGG.get());   // 小口黑鲈卵
                    output.accept(ModItemsEgg.BROWN_TROUT_EGG.get());       // 褐鳟鱼卵
                    output.accept(ModItemsEgg.BLUEGILL_EGG.get());          // 蓝鳃太阳鱼卵
                    output.accept(ModItemsEgg.BAYAD_EGG.get());             // 鲿鱼卵
                    output.accept(ModItemsEgg.RAINBOW_TROUT_EGG.get());     // 虹鳟鱼卵
                    output.accept(ModItemsEgg.POLLOCK_EGG.get());           // 绿青鳕卵
                    output.accept(ModItemsEgg.JELLYFISH_EGG.get());             // 水母卵
                    output.accept(ModItemsEgg.CARP_EGG.get());          // 鲤鱼卵
                    output.accept(ModItemsEgg.CATFISH_EGG.get());       // 鲶鱼卵
                    output.accept(ModItemsEgg.GAR_EGG.get());           // 雀鳝卵
                    output.accept(ModItemsEgg.MUSKELLUNGE_EGG.get());   // 北美狗鱼卵
                    output.accept(ModItemsEgg.MINNOW_EGG.get());        // 鲦鱼卵
                    output.accept(ModItemsEgg.PERCH_EGG.get());         // 河鲈鱼卵
                    output.accept(ModItemsEgg.ARAPAIMA_EGG.get());      // 巨骨舌鱼卵
                    output.accept(ModItemsEgg.PIRANHA_EGG.get());       // 水虎鱼卵
                    output.accept(ModItemsEgg.TAMBAQUI_EGG.get());      // 大盖巨脂鲤卵
                    output.accept(ModItemsEgg.BROWN_SHROOMA_EGG.get());  // 褐菇鱼卵
                    output.accept(ModItemsEgg.RED_SHROOMA_EGG.get());    // 红菇鱼卵
                    output.accept(ModItemsEgg.TUNA_EGG.get());           // 金枪鱼卵
                    output.accept(ModItemsEgg.RED_DOT_EGG.get());    // 赤点石斑鱼卵
                    output.accept(ModItemsEgg.GOLDFISH_EGG.get());       // 金鱼卵
                    output.accept(ModItemsEgg.BLACKFISH_EGG.get());          // 黑鱼卵
                    output.accept(ModItemsEgg.ATLANTIC_COD_EGG.get());       // 大西洋鳕鱼卵
                    output.accept(ModItemsEgg.ATLANTIC_HERRING_EGG.get());   // 大西洋鲱鱼卵
                    output.accept(ModItemsEgg.PACIFIC_HALIBUT_EGG.get());    // 太平洋比目鱼卵
                    output.accept(ModItemsEgg.ATLANTIC_HALIBUT_EGG.get());   // 大西洋比目鱼卵
                    output.accept(ModItemsEgg.PINK_SALMON_EGG.get());        // 粉鲑
                    output.accept(ModItemsEgg.TREVALLY_EGG.get());          // 鲹鱼卵
                    output.accept(ModItemsEgg.AROWANA_EGG.get());           // 龙鱼卵
                    output.accept(ModItemsEgg.SUNFISH_EGG.get());           // 翻车鱼卵
                    output.accept(ModItemsEgg.TRIGGERFISH_EGG.get());       // 鳞鲀卵
                    output.accept(ModItemsEgg.FOOTBALL_FISH_EGG.get());     // 鮟鱇鱼卵
                    output.accept(ModItemsEgg.SPADEFISH_EGG.get());         // 白鲳鱼卵
                    output.accept(ModItemsEgg.KING_CRAB_EGG.get());         // 帝王蟹卵
                    output.accept(ModItemsEgg.LANTERNFISH_EGG.get());       // 灯笼鱼卵
                    output.accept(ModItemsEgg.TRIPODFISH_EGG.get());        // 三角鱼卵
                    output.accept(ModItemsEgg.TRILOCARIS_EGG.get());        // 三叶虾卵
                    output.accept(ModItemsEgg.RADGILL_EGG.get());           // 腮辐鱼卵
                    output.accept(ModItemsEgg.SEA_PIG_EGG.get());               // 海猪卵
                    output.accept(ModItemsEgg.MUSSEL_EGG.get());                // 贻贝卵
                    output.accept(ModItemsEgg.SWEETISH_FISH_PINK_EGG.get());    // 粉色软糖鱼卵
                    output.accept(ModItemsEgg.SWEETISH_FISH_RED_EGG.get());     // 红色软糖鱼卵
                    output.accept(ModItemsEgg.SWEETISH_FISH_BLUE_EGG.get());    // 蓝色软糖鱼卵
                    output.accept(ModItemsEgg.SWEETISH_FISH_GREEN_EGG.get());   // 绿色软糖鱼卵
                    output.accept(ModItemsEgg.SWEETISH_FISH_YELLOW_EGG.get());  // 黄色软糖鱼卵
                    output.accept(ModItemsEgg.CLAWSTER_EGG.get());              // 龙虾卵
                    output.accept(ModItemsEgg.CLAM_EGG.get());                  // 蛤蜊卵
                    output.accept(ModItemsEgg.PLATINUM_BASS_EGG.get());    // 白金鲈鱼卵
                    output.accept(ModItemsEgg.URCHIN_EGG.get());           // 海胆卵
                    output.accept(ModItemsEgg.SEA_CLAM_EGG.get());         // 海潮蛤卵
                    output.accept(ModItemsEgg.TIGER_PRAWN_EGG.get());      // 黑虎虾卵
                    output.accept(ModItemsEgg.SHRIMP_EGG.get());           // 虾卵
                    output.accept(ModItemsEgg.LAMPREY_EGG.get());          // 八目鳗卵
                    output.accept(ModItemsEgg.ABALONE_EGG.get());          // 鲍鱼卵
                    output.accept(ModItemsEgg.GUARDIAN_EGG.get());         // 守卫者卵
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    //output.accept(ModItems..get());
                    output.accept(ModItemsEgg.CRAYFISH_EGG.get());     // 小龙虾卵
                    output.accept(ModItemsEgg.TASMANIAN_GIANT_FRESHWATER_CRAYFISH_EGG.get());     // 塔斯马尼亚巨型淡水龙虾卵
                    output.accept(ModItemsEgg.EUASTACUS_ARMATUS_EGG.get());     //  墨累河白刺鳌虾卵
                    output.accept(ModItemsEgg.MARRON_CRAYFISH_EGG.get());     // 马龙鳌虾卵
                    output.accept(ModItemsEgg.CAMBAROIDES_DAURICUS_EGG.get());     // 东北鳌虾/蝲蛄卵
                    output.accept(ModItemsEgg.CONCH_EGG.get());
                    output.accept(ModItemsEgg.RED_TILAPIA_EGG.get());
                    output.accept(ModItemsEgg.TONGUE_SOLE_EGG.get());
                    output.accept(ModItemsEgg.CLOWNFISH_EGG.get());
                    output.accept(ModItemsEgg.BLUE_DISCUS_EGG.get());
                    output.accept(ModItemsEgg.LINGCOD_EGG.get());
                    output.accept(ModItemsEgg.LIONFISH_EGG.get());
                    output.accept(ModItemsEgg.MIDNIGHT_CARP_EGG.get());
                    output.accept(ModItemsEgg.MIDNIGHT_SQUID_EGG.get());
                    output.accept(ModItemsEgg.PURPLE_SEA_CUCUMBER_EGG.get());
                    output.accept(ModItemsEgg.RED_MULLET_EGG.get());
                    output.accept(ModItemsEgg.STICHOPUS_HERRMANNI_EGG.get());
                    output.accept(ModItemsEgg.STINGRAY_EGG.get());
                    output.accept(ModItemsEgg.STURGEON_EGG.get());
                    output.accept(ModItemsEgg.TIGER_TROUT_EGG.get());
                    output.accept(ModItemsEgg.AUSTRALIA_CHERAX_QUADRICARINATUS_EGG.get());
                    // chest-paired fish eggs
                    output.accept(ModItemsEgg.APPLE_SNAIL_EGG.get()); // 福寿螺卵
                    output.accept(ModItemsEgg.BLACKCAP_SNAIL_EGG.get()); // 黑帽蜗牛卵
                    output.accept(ModItemsEgg.BLOBFISH_EGG.get()); // 水滴鱼卵
                    output.accept(ModItemsEgg.BRICK_SNAIL_EGG.get()); // 砖红蜗牛卵
                    output.accept(ModItemsEgg.CLOWNTHORN_SHARK_EGG.get()); // 小丑鲨卵
                    output.accept(ModItemsEgg.CORAL_SKRIMP_EGG.get()); // 珊瑚虾卵
                    output.accept(ModItemsEgg.COSMIC_COD_EGG.get()); // 宇宙鳕鱼卵
                    output.accept(ModItemsEgg.DEEP_CRAWLER_EGG.get()); // 深层爬虫卵
                    output.accept(ModItemsEgg.DEVILS_HOLE_PUPFISH_EGG.get()); // 魔鳉卵
                    output.accept(ModItemsEgg.FRESHWATER_MANTIS_EGG.get()); // 淡水螳螂卵
                    output.accept(ModItemsEgg.GLOW_SQUID_EGG.get()); // 发光鱿鱼卵
                    output.accept(ModItemsEgg.GREASYBACK_SHRIMP_EGG.get()); // 基围虾卵
                    output.accept(ModItemsEgg.LOBED_SKIPPER_EGG.get()); // 裂纹弹涂鱼卵
                    output.accept(ModItemsEgg.MOSSTHORN_EGG.get()); // 苔藓牛鱼卵
                    output.accept(ModItemsEgg.MUDDYTOP_SNAIL_EGG.get()); // 泥砖蜗牛卵
                    output.accept(ModItemsEgg.MUDSKIPPER_EGG.get()); // 弹涂鱼卵
                    output.accept(ModItemsEgg.PINKFIN_IDOL_EGG.get()); // 粉鳍镰鱼卵
                    output.accept(ModItemsEgg.PORCUPINE_LOBSTA_EGG.get()); // 豪猪龙虾卵
                    output.accept(ModItemsEgg.PUFFERFISH_EGG.get()); // 河豚卵
                    output.accept(ModItemsEgg.RIPPER_EGG.get()); // 裂锯鱼卵
                    output.accept(ModItemsEgg.SEA_MOSQUITO_EGG.get()); // 海蚊卵
                    output.accept(ModItemsEgg.SEA_SPIDER_EGG.get()); // 皇冠海蛛卵
                    output.accept(ModItemsEgg.SHOCKCAT_EGG.get()); // 震荡猫鲶卵
                    output.accept(ModItemsEgg.SPOON_SHARK_EGG.get()); // 勺鲨卵
                    output.accept(ModItemsEgg.SQUID_EGG.get()); // 鱿鱼卵
                    output.accept(ModItemsEgg.SQUODDLE_EGG.get()); // 斯奎德尔卵
                    output.accept(ModItemsEgg.TIGER_PUFFER_EGG.get()); // 虎皮鲀卵
                    output.accept(ModItemsEgg.VOLT_ANGLER_EGG.get()); // 伏特鮟鱇鱼卵
                    output.accept(ModItemsEgg.WIZARD_JELLY_EGG.get()); // 魔力水母卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵
                    //output.accept(ModItems..get());     // 卵

                    })
                    .build()
    );

    // 食品与加工品
    public static final RegistryObject<CreativeModeTab> FOOD_AND_PRODUCT_TAB = CREATIVE_TABS.register("food_and_product", () ->
                    CreativeModeTab.builder()
                            .title(REGISTRATE.addLang("itemGroup", ListMod.rl("food_and_product"), "Food and Product"))
                            .icon(() -> new ItemStack(ModItems.RED_CABBAGE_LEAF.get()))
            .displayItems((parameters, output) -> {
                output.accept(ModItemsEgg.COOK_GOOSE_EGG.get());       //煎鹅蛋
                output.accept(ModItemsEgg.COOK_DUCK_EGG.get());       //煎鸭蛋
                output.accept(ModItemsEgg.COOK_TURKEY_EGG.get());       //煎火鸡蛋
                output.accept(ModItemsEgg.COOK_BLACK_GOOSE_EGG.get());       //煎黑金蛋
                output.accept(ModItemsEgg.COOK_WHITE_GOOSE_EGG.get());       //煎白玉蛋
                output.accept(ModItemsEgg.COOK_TORTOISE_EGG.get());       //煎tortoise乌龟蛋
                output.accept(ModItemsEgg.COOK_ALLIGATOR_EGG.get());       //煎alligator短吻鳄
                output.accept(ModItemsEgg.COOK_ASTRO_EGG.get());       //煎austro南方盗龙蛋
                output.accept(ModItemsEgg.COOK_BARINA_EGG.get());       //煎barina巴里纳斯鳄蛋
                output.accept(ModItemsEgg.COOK_BRACHI_EGG.get());       //煎brachi蜿龙蛋
                output.accept(ModItemsEgg.COOK_HWACHA_EGG.get());       //煎cook_hwacha_egg 箭炮猎龙蛋
                output.accept(ModItemsEgg.COOK_COTY_EGG.get());       //煎coty杯鼻龙蛋
                output.accept(ModItemsEgg.COOK_KENTRO_EGG.get());       //煎kentro肯式龙蛋
                output.accept(ModItemsEgg.COOK_MAJUNGA_EGG.get());       //煎majunga玛君龙蛋
                output.accept(ModItemsEgg.COOK_PACHY_EGG.get());       //煎pachy肿头龙蛋 
                output.accept(ModItemsEgg.COOK_RAPTRO_EGG.get());       //煎raptro伶盗龙蛋
                output.accept(ModItemsEgg.COOK_REX_EGG.get());       //煎rex霸王龙蛋
                output.accept(ModItemsEgg.COOK_MEGALA_EGG.get());       //煎megala古巨蜥蛋
                output.accept(ModItemsEgg.COOK_ANTARCTO_EGG.get());       //煎antarcto南极甲龙蛋
                output.accept(ModItemsEgg.COOK_TRIKE_EGG.get());       //煎trike三角龙蛋
                output.accept(ModItemsEgg.COOK_ANURO_EGG.get());       //煎anuro蛙嘴龙蛋 
                output.accept(ModItemsEgg.COOK_ULUGH_EGG.get());       //煎ulugh乌鲁伯戈龙蛋
                output.accept(ModItemsEgg.COOK_TALPANAS_EGG.get());       //煎talpanas鼹鸭蛋
                output.accept(ModItems.GROTTOSCERATOPS_AMLETTE.get());     
                output.accept(ModItems.RELICHEIRUS_AMLETTE.get());     
                output.accept(ModItems.SUBTERRANODON_AMLETTEX.get());    
                output.accept(ModItems.TREMORSAURUS_AMLETTE.get());     
                output.accept(ModItems.TREMORZILLA_AMLETTE_ANIM.get());     
                output.accept(ModItems.VALLUMRAPTOR_AMLETTE.get());     
                output.accept(ModItems.ATLATITAN_AMLETTE.get());   
                output.accept(ModItems.AMMLET_FROM_EMBRYO.get());     
                output.accept(ModItems.RED_CABBAGE_LEAF.get());//红卷心菜叶
                output.accept(ModItems.RED_PINEAPPLE_SLICE.get());//红凤梨切块
                output.accept(ModItems.BLACK_BEAUTY_MELON_SLICE.get());   //瓜切块
                output.accept(ModItems.GEM_MELON_SLICE.get());
                output.accept(ModItems.FROST_MELON_SLICE.get());
                output.accept(ModItems.QI_FRUIT_SLICE.get());
                output.accept(ModBlocks.AGLIO_ROSSO_DI_SULMONA.asItem()); //
                output.accept(ModBlocks.AGLIO_BIANCO_POLESANO.asItem());  //
                output.accept(ModItems.BEEFSTEAK_TOMATO_SLICE.get());  //
                output.accept(ModItems.BUTTERHEAD_LETTUCE_LEAF.get());
                output.accept(ModItems.LABA_GARLIC.get());//腊八蒜
                output.accept(ModItems.RUSSIA_BLACK_BREAD.get());       //俄罗斯黑面包
                output.accept(ModItems.GUMMY_BEAR.get());       //柑橘味小熊软糖
                output.accept(ModItems.FORESTERS_TEA.get());      //林业员茶饮  饮品
                output.accept(ModItems.GREGTECH_EMPLOYEE_TEA.get()); 
                output.accept(ModItems.INDUSTRIALIST_TEA.get()); 
                output.accept(ModItems.HIGH_ENERGY_PHYSICIST_TEA.get()); 
                output.accept(ModItems.NUCLEAR_ENGINEER_TEA.get()); 
                output.accept(ModItems.THERMAL_ENGINEER_TEA.get()); 
                output.accept(ModItems.ECO_LAB_RESEARCHER_TEA.get()); 
                output.accept(ModItems.TINKERS_TEA.get()); 
                output.accept(ModItems.ENGINEERS_TEA.get()); 
                output.accept(ModItems.JELLYFISH_SODA.get());
                output.accept(ModItems.TREESTAR_TEA.get());
                output.accept(ModItems.ADZUKI_MILK_TEA.get()); 
                output.accept(ModItems.MINT_GREEN_TEA.get()); 
                output.accept(ModItems.MOCHA_COFFEE.get());
                output.accept(ModItems.SNOW_TOP_BLACK_TEA.get()); 
                output.accept(ModItems.SNOW_TOP_COFFEE.get()); 
                output.accept(ModItems.SNOW_TOP_GREEN_TEA.get());
                output.accept(ModItems.SNOW_TOP_YELLOW_TEA.get()); 
                output.accept(ModItems.VANILLA_MILK_TEA.get()); 
                output.accept(ModItems.BLACK_TEA_ICE_CREAM.get());
                output.accept(ModItems.GREEN_TEA_ICE_CREAM.get());
                output.accept(ModItems.YELLOW_TEA_ICE_CREAM.get());
                output.accept(ModItems.COFFEE_ICE_CREAM.get());
                output.accept(ModItems.RESPITEFUL_ICE_CREAM.get());
                output.accept(ModBlocks.PECAN_PIE.get());
                output.accept(ModBlocks.ROAST_TURKEY_BLOCK.get());
                output.accept(ModBlocks.SWEET_POTATO_CASSEROLE_BLOCK.get());
                output.accept(ModBlocks.MUSHROOM_POT_PIE_BLOCK.get());
                output.accept(ModBlocks.OMURICE_BLOCK.get());
                output.accept(ModBlocks.ROASTED_MUTTON_RACK_BLOCK.get());
                output.accept(ModItems.PECAN_PIE_SLICE.get());
                output.accept(ModItems.SWEET_POTATO_CASSEROLE.get());
                output.accept(ModItems.ROAST_TURKEY.get());
                output.accept(ModItems.STUFFING.get());
                output.accept(ModItems.MASHED_POTATOES_AND_GRAVY.get());
                //output.accept(ModBlocks..get());
                //output.accept(ModBlocks..get());
                //output.accept(ModItems..get());
                output.accept(ModItems.PASTA_WITH_TRILOCARIS_TAIL.get());
                output.accept(ModItems.TRIPODFISH_SOUP.get());
                output.accept(ModItems.URANIUM_SOUP.get());
                output.accept(ModItems.CHICKEN_CURRY.get());
                output.accept(ModItems.COD_DELUXE.get());
                output.accept(ModItems.COOKED_MUTTON_RACK.get());
                output.accept(ModItems.HEARTY_LUNCH.get());
                output.accept(ModItems.MUSHROOM_POT_PIE.get());
                output.accept(ModItems.OMURICE.get());
                output.accept(ModItems.PASTA_WITH_MUSHROOM_SAUCE.get());
                output.accept(ModItems.POTATO_SOUP.get());
                output.accept(ModItems.PUFFERFISH_BROTH.get());
                output.accept(ModItems.RAW_MUTTON_RACK.get());
                output.accept(ModItems.RED_SOUP.get());
                output.accept(ModItems.RICE_PUDDING.get());
                output.accept(ModItems.ROASTED_MUTTON_RACK.get());
                output.accept(ModItems.SWEET_BERRY_CUSTARD.get());
                output.accept(ModItems.TOMATO_EGG_SOUP.get());
                output.accept(ModItems.PIZZA_PROSCIUTTO_RAW.get());       //生披萨
                output.accept(ModItems.PIZZA_FUNGHI_RAW.get());       
                output.accept(ModItems.PIZZA_MARGHERITA_RAW.get());       
                output.accept(ModItems.PIZZA_DANTE_RAW.get());       
                output.accept(ModItems.PIZZA_DIAVOLA_RAW.get());       
                output.accept(ModBlocks.PIZZA_PROSCIUTTO.asItem());
                output.accept(ModBlocks.PIZZA_FUNGHI.asItem());
                output.accept(ModBlocks.PIZZA_MARGHERITA.asItem());
                output.accept(ModBlocks.PIZZA_DANTE.asItem());
                output.accept(ModBlocks.PIZZA_DIAVOLA.asItem());
                output.accept(ModItems.PIZZA_PROSCIUTTO_SLICE.get());       
                output.accept(ModItems.PIZZA_FUNGHI_SLICE.get());
                output.accept(ModItems.PIZZA_MARGHERITA_SLICE.get());       
                output.accept(ModItems.PIZZA_DANTE_SLICE.get());       
                output.accept(ModItems.PIZZA_DIAVOLA_SLICE.get());
                output.accept(ModItems.BACON_BURGER.get());
                output.accept(ModItems.BASIC_BURGER.get());
                output.accept(ModItems.CHICKEN_BURGER.get());
                output.accept(ModItems.DOUBLE_PATTY_BURGER.get());
                output.accept(ModBlocks.BLACK_TEA_CAKE.asItem());
                output.accept(ModBlocks.GREEN_TEA_CAKE.asItem());
                output.accept(ModBlocks.YELLOW_TEA_CAKE.asItem());
                output.accept(ModItems.BLACK_TEA_CAKE_SLICE.get());
                output.accept(ModItems.GREEN_TEA_CAKE_SLICE.get());
                output.accept(ModItems.YELLOW_TEA_CAKE_SLICE.get());
                //output.accept(ModItems..get()); 
                //output.accept(ModItems..get()); 
                //output.accept(ModItems..get());       
                //output.accept(ModItems..get()); 
                //output.accept(ModItems..get()); 
                output.accept(ModItems.BERRY_DELIGHT.get());       
                output.accept(ModItems.CIAMBALLONE.get());       
                output.accept(ModItems.CIAMBALLONE_SLICE.get());
                output.accept(ModItems.PANDORO_DOUGH.get());       
                output.accept(ModItems.PANDORO.get());     
                output.accept(ModItems.PANDORO_SLICE.get());       
                output.accept(ModItems.PANETTONE.get());       
                output.accept(ModItems.PANETTONE_SLICE.get());
                output.accept(ModItems.TIRAMISU.get());       
                output.accept(ModItems.BRUSCHETTA.get()); 
                output.accept(ModItems.MOZZARELLA_SALAD.get());
                output.accept(ModItems.PASTA_AL_TOMATO.get());   
                output.accept(ModItems.RISOTTO_AL_FUNGGHI.get()); 
                output.accept(ModItems.RISOTTO_AL_SUGO.get());
                output.accept(ModItems.SALAME_SEAWEED_MIX.get());       
                output.accept(ModItems.SALAME.get());
                output.accept(ModItems.SALAMI_SLICES.get());       
                output.accept(ModItems.DRAGONBORN_WINE.get());       
                output.accept(ModItems.GLOWBERRY_WINE.get());       
                output.accept(ModItems.HASTING_WINE.get());       
                output.accept(ModItems.HELLHOUND_WINE.get()); 
                output.accept(ModItems.ROSE_WINE.get()); 
                output.accept(ModItemWine.SEA_GRAPE_WINE.get());
                output.accept(ModItemWine.OXYGRAPE_WINE.get());
                output.accept(ModItemWine.PASSION_FRUIT_WINE.get());
                output.accept(ModItemWine.STRAWBERRY_WINE.get());
                output.accept(ModItemWine.WILDBERRY_WINE.get());
                output.accept(ModItemWine.CRANBERRY_WINE.get());
                output.accept(ModItemWine.BLACKBERRY_WINE.get());
                output.accept(ModItemWine.MELON_WINE.get());
                output.accept(ModItemWine.HAMIMELON_WINE.get());
                output.accept(ModItemWine.JABOTICABA_WINE.get());
                output.accept(ModItemWine.DRAGON_FRUIT_WINE.get());
                output.accept(ModItemWine.PINK_DRAGON_FRUIT_WINE.get());
                output.accept(ModItemWine.JUNIPER_BERRY_WINE.get());
                output.accept(ModItemWine.ROSEHIP_WINE.get());
                output.accept(ModItemWine.HOLLY_BERRY_WINE.get());
                output.accept(ModItemWine.PEARLIP_WINE.get());
                output.accept(ModItemWine.PINEAPPLE_WINE.get());
                output.accept(ModItemWine.BANANA_WINE.get());
                output.accept(ModItemWine.GREEN_BANANA_WINE.get());
                output.accept(ModItemWine.WITHER_BERRY_WINE.get());
                output.accept(ModItemWine.SOUL_BERRY_WINE.get());
                output.accept(ModItemWine.TEA_BERRY_WINE.get());
                output.accept(ModItemWine.GEARO_BERRY_WINE.get());
                output.accept(ModItemWine.SPONGEKIN_WINE.get());
                output.accept(ModItemWine.CANTALOUPE_WINE.get());
                output.accept(ModItemWine.CLOUD_BERRY_WINE.get());
                output.accept(ModItemWine.SALMONBERRY_WINE.get());
                output.accept(ModItemWine.ACAI_WINE.get());
                output.accept(ModItemWine.WHITE_STRAWBERRY_WINE.get());
                output.accept(ModItemWine.ARBUTUS_BERRY_WINE.get());
                output.accept(ModItemWine.GOOSEBERRY_WINE.get());
                output.accept(ModItemWine.LANTERN_FRUIT_WINE.get());
                output.accept(ModItemWine.BLACKCURRANT_WINE.get());
                output.accept(ModItemWine.LYCHEE_WINE.get());
                output.accept(ModItemWine.GUARANA_WINE.get());
                output.accept(ModItemWine.KEY_LIME_WINE.get());
                output.accept(ModItemWine.GREEN_MANGO_WINE.get());
                output.accept(ModItemWine.GREEN_APPLE_WINE.get());
                output.accept(ModItemWine.GREEN_KUMQUAT_WINE.get());
                output.accept(ModItemWine.CITRON_WINE.get());
                output.accept(ModItemWine.LEMON_WINE.get());
                output.accept(ModItemWine.STYGIAN_POMEGRANATE_WINE.get());
                output.accept(ModItemWine.DURIAN_WINE.get());
                output.accept(ModItemWine.GREEN_COCONUT_WINE.get());
                output.accept(ModItemWine.DATE_WINE.get());
                output.accept(ModItemWine.COCONUT_WINE.get());
                output.accept(ModItemWine.AVOCADO_WINE.get());
                output.accept(ModItemWine.KIWI_WINE.get());
                output.accept(ModItemWine.MUSANG_KING_DURIAN_WINE.get());
                output.accept(ModItemWine.RAW_PAPAYA_WINE.get());
                output.accept(ModItemWine.POMEGRANATE_WINE.get());
                output.accept(ModItemWine.REDLOVE_WINE.get());
                output.accept(ModItemWine.RAMBUTAN_WINE.get());
                output.accept(ModItemWine.UME_WINE.get());
                output.accept(ModItemWine.THUNDER_FRUIT_WINE.get());
                output.accept(ModItemWine.KUMQUAT_WINE.get());
                output.accept(ModItemWine.LIME_WINE.get());
                output.accept(ModItemWine.WARPED_LAUREL_WINE.get());
                output.accept(ModItemWine.LUCUMA_WINE.get());
                output.accept(ModItemWine.HAWTHORN_WINE.get());
                output.accept(ModItemWine.BUDDHAS_HAND_WINE.get());
                output.accept(ModItemWine.GOLD_KIWI_WINE.get());
                output.accept(ModItemWine.OLIVE_WINE.get());
                output.accept(ModItemWine.ORANGE_WINE.get());
                output.accept(ModItemWine.SWEET_ORANGE_WINE.get());
                output.accept(ModItemWine.KIWANO_WINE.get());
                output.accept(ModItemWine.ILLAGE_LIME_WINE.get());
                output.accept(ModItemWine.PEAR_WINE.get());
                output.accept(ModItemWine.PERSIMMON_WINE.get());
                output.accept(ModItemWine.MANGOSTEEN_WINE.get());
                output.accept(ModItemWine.POMELO_WINE.get());
                output.accept(ModItemWine.BAYBERRY_WINE.get());
                output.accept(ModItemWine.APRICOT_WINE.get());
                output.accept(ModItemWine.PAPAYA_WINE.get());
                output.accept(ModItemWine.HOARY_APPLE_WINE.get());
                output.accept(ModItemWine.FIG_WINE.get());
                output.accept(ModItemWine.DUSKMELON_WINE.get());
                output.accept(ModItemWine.EARLIGHT_FRUIT_WINE.get());
                output.accept(ModItemWine.BOILBERRY_WINE.get());
                output.accept(ModItemWine.SPINALBERRY_WINE.get());
                output.accept(ModItemWine.UNRIPE_CRYSTAL_CRABAPPLE_WINE.get());
                output.accept(ModItemWine.CRYSTAL_CRABAPPLE_WINE.get());
                output.accept(ModItemWine.FEIJOA_WINE.get());
                output.accept(ModItemWine.ASTRAL_BERRY_WINE.get());
                output.accept(ModItemWine.MIXING_CRESCENT_SILVERMELON_WINE.get());
                output.accept(ModItemWine.WANING_CRESCENT_SILVERMELON_WINE.get());
                output.accept(ModItemWine.SILVERMELON_WINE.get());
                output.accept(ModItemWine.SLOE_BERRY_WINE.get());
                output.accept(ModItemWine.ELDERBERRY_WINE.get());
                output.accept(ModItemWine.LAPISBERRY_WINE.get());
                output.accept(ModItemWine.RASPBERRY_WINE.get());
                output.accept(ModItemWine.MUSCADINE_GRAPE_WINE.get());
                output.accept(ModItemWine.MUSCAT_GRAPE_WINE.get());
                output.accept(ModItemWine.BLACK_GRAPE_WINE.get());
                output.accept(ModItemWine.MEMBRILLO_WINE.get());
                output.accept(ModItemWine.PLUM_WINE.get());
                output.accept(ModItemWine.PEACH_WINE.get());
                output.accept(ModItemWine.HIMEKAIDO_WINE.get());
                output.accept(ModItemWine.CHERRY_WINE.get());
                output.accept(ModItemWine.GRAPEFRUIT_WINE.get());
                output.accept(ModItemWine.BLACK_OLIVE_WINE.get());
                output.accept(ModItemWine.STARFRUIT_WINE.get());
                output.accept(ModItemWine.PEARLIPEARL_WINE.get());
                output.accept(ModItemWine.FIZZ_FRUIT_WINE.get());
                output.accept(ModItemWine.ANCIENT_FRUIT_WINE.get());
                output.accept(ModItemWine.GEMBERRY_WINE.get());
                output.accept(ModItemWine.CRYSTAL_FRUIT_WINE.get());
                output.accept(ModItemWine.HEART_FRUIT_WINE.get());
                output.accept(ModItemWine.MUSHROOM_BERRY_WINE.get());
                output.accept(ModItemWine.NECTARINE_WINE.get());
                output.accept(ModItemWine.ORIENTAL_STRAWBERRY_WINE.get());
                output.accept(ModItemWine.HARSH_WINTER_STRAWBERRY_WINE.get());
                output.accept(ModItemWine.NORTHERN_HIGHBUSH_BLUEBERRY_WINE.get());
                output.accept(ModItemWine.AMERICAN_BLACK_CURRANT_WINE.get());
                output.accept(ModItemWine.ROVADA_RED_CURRANT_WINE.get());
                output.accept(ModItemWine.VERSAILLES_WHITE_CURRANT_WINE.get());
                output.accept(ModItemWine.LARGE_CRANBERRY_WINE.get());
                output.accept(ModItemWine.LINGONBERRY_WINE.get());
                output.accept(ModItemWine.HASCHBERG_ELDERBERRY_WINE.get());
                output.accept(ModItemWine.EUROPEAN_RED_RASPBERRY_WINE.get());
                output.accept(ModItemWine.EUROPEAN_BLACKBERRY_WINE.get());
                output.accept(ModItemWine.CAFONA_APRICOT_WINE.get());
                output.accept(ModItemWine.CINNAMON_FRUIT_WINE.get());
                output.accept(ModItemWine.CORATION_OLIVE_WINE.get());
                output.accept(ModItemWine.DEKOPON_ORANGE_WINE.get());
                output.accept(ModItemWine.FIANO_WHITE_GRAPE_WINE.get());
                output.accept(ModItemWine.GROS_MICHEL_BANANA_WINE.get());
                output.accept(ModItemWine.KENT_MANGO_WINE.get());
                output.accept(ModItemWine.NEBBIOLO_GRAPE_WINE.get());
                output.accept(ModItemWine.RED_PINEAPPLE_WINE.get());
                output.accept(ModItemWine.TAIWAN_GREEN_PINEAPPLE_WINE.get());
                output.accept(ModItemWine.PERFUME_PINEAPPLE_WINE.get());
                output.accept(ModItemWine.NYPA_WINE.get());
                output.accept(ModItemWine.CHOCOLAT_PERSIMMON_WINE.get());
                output.accept(ModItemWine.YELLOW_PEACH_WINE.get());
                output.accept(ModItemWine.RED_DACCA_BANANA_WINE.get());
                output.accept(ModItemWine.BLUE_JAVA_BANANA_WINE.get());
                output.accept(ModItemWine.PLANTAIN_WINE.get());
                output.accept(ModItemWine.FINGER_LEMON_WINE.get());
                output.accept(ModItemWine.SMALL_LIME_WINE.get());
                output.accept(ModItemWine.GUIWEI_LITCHI_WINE.get());
                output.accept(ModItemWine.LITCHI_KING_WINE.get());
                output.accept(ModItemWine.BLACK_BEAUTY_MELON_WINE.get());
                output.accept(ModItemWine.GEM_MELON_WINE.get());
                output.accept(ModItemWine.FROST_MELON_WINE.get());
                output.accept(ModItemWine.QI_MELON_WINE.get());
                output.accept(ModItems.SPUMANTE.get());       
                output.accept(ModItems.WINE_PRE_SUBSTANCE.get()); 
                output.accept(ModItems.GOKIBURI_YAKI.get()); //蟑螂乐事？
                output.accept(ModItems.JUICY_ROAST_ROACH.get());
                output.accept(ModItems.PROTEIN_BLOCK.get());
                output.accept(ModItems.ROACH_BURGER.get());
                output.accept(ModItems.ROACH_PATTY.get());
                output.accept(ModItems.ROACH_ROLL.get());
                output.accept(ModItems.ROACH_SALAD_PLATTER.get());
                output.accept(ModItems.ROACH_SANDWICH.get());
                output.accept(ModItems.ROACH_SKEWER.get());
                output.accept(ModItems.ROACH_WHISKER_CANDY.get());
                output.accept(ModItems.ROACH_MEATBALL.get());  
                output.accept(ModItems.KANGFU_XIN_YE.get());
                output.accept(ModItems.BOTTLED_ROACH.get());
                output.accept(ModItems.ALL_SMOGUS.get());                    //格雷科技食物优选
                output.accept(ModItems.BERRY_MEDLEY.get());   
                output.accept(ModItems.MULTI_SMOGUS.get());       
                output.accept(ModItems.SMOGUS.get()); 
                output.accept(ModItems.SMORE.get());   
                output.accept(ModItems.CHUM_BURGER.get());       
                output.accept(ModItems.MEAT_BURGER.get()); 
                output.accept(ModItems.CHEESE_BURGER.get()); 
                output.accept(ModItems.VEGGIE_BURGER.get()); 
                output.accept(ModItems.VEGGIE_SANDWICH.get());       
                output.accept(ModItems.CHEESE_SANDWICH.get());    
                output.accept(ModItems.BACON_BURGER.get());
                output.accept(ModItems.STEAK_BURGER.get());
                output.accept(ModItems.BACON_SANDWICH.get());
                output.accept(ModItems.CUTTED_BAGUETTE.get());
                output.accept(ModItems.CUTTED_BREAD.get());
                output.accept(ModItems.CUTTED_BUN.get());
                output.accept(ModItems.LARGE_CHEESE_SANDWICH.get());
                output.accept(ModItems.LARGE_VEGGIE_SANDWICH.get()); 
                output.accept(ModItems.STEAK_SANDWICH.get()); 
                output.accept(ModItems.TOAST_SANDWICH.get()); 
                output.accept(ModItems.LARGE_BACON_SANDWICH.get()); 
                output.accept(ModItems.LARGE_STEAK_SANDWICH.get()); 
                output.accept(ModItems.GORGONZOLA_CHEESE_WHEEL.get()); 
                output.accept(ModItems.GORGONZOLA_CHEESE_SLICE.get());
                output.accept(ModItems.CASU_MARZU_CHEESE_WHEEL.get());
                output.accept(ModItems.CASU_MARZU_CHEESE_SLICE.get());
                output.accept(ModItems.MILBENKASE_CHEESE_WHEEL.get());
                output.accept(ModItems.MILBENKASE_CHEESE_SLICE.get());
                output.accept(ModItems.VIEUX_BOULOGNE_CHEESE_WHEEL.get());
                output.accept(ModItems.VIEUX_BOULOGNE_CHEESE_SLICE.get());
                output.accept(ModItems.CHARCOAL_CHEDDAR_CHEESE_WHEEL.get());
                output.accept(ModItems.CHARCOAL_CHEDDAR_CHEESE_SLICE.get());
                output.accept(ModItems.SCHABZIGER_CHEESE_WHEEL.get());
                output.accept(ModItems.SCHABZIGER_CHEESE_SLICE.get());
                output.accept(ModItems.MIMOLETTE_CHEESE_WHEEL.get());
                output.accept(ModItems.MIMOLETTE_CHEESE_SLICE.get());
                output.accept(ModItems.CHESHIRE_CHEESE_WHEEL.get());
                output.accept(ModItems.CHESHIRE_CHEESE_SLICE.get());
                output.accept(ModItems.LANCASHIRE_CHEESE_WHEEL.get());
                output.accept(ModItems.LANCASHIRE_CHEESE_SLICE.get());
                output.accept(ModItems.DOUBLE_GLOUCESTER_CHEESE_WHEEL.get());
                output.accept(ModItems.DOUBLE_GLOUCESTER_CHEESE_SLICE.get());
                output.accept(ModItems.STILTON_CHEESE_WHEEL.get());
                output.accept(ModItems.STILTON_CHEESE_SLICE.get());
                output.accept(ModItems.WENSLEYDALE_CHEESE_WHEEL.get());
                output.accept(ModItems.WENSLEYDALE_CHEESE_SLICE.get());
                output.accept(ModItems.PULE_CHEESE_WHEEL.get());
                output.accept(ModItems.PULE_CHEESE_SLICE.get());
                output.accept(ModItems.MOOSE_CHEESE_WHEEL.get());
                output.accept(ModItems.MOOSE_CHEESE_SLICE.get());
                output.accept(ModItems.BRIE_DE_MEAUX_CHEESE_WHEEL.get());
                output.accept(ModItems.BRIE_DE_MEAUX_CHEESE_SLICE.get());
                output.accept(ModItems.BRIE_DE_MELUN_CHEESE_WHEEL.get());
                output.accept(ModItems.BRIE_DE_MELUN_CHEESE_SLICE.get());
                output.accept(ModItems.MORBIER_CHEESE_WHEEL.get());
                output.accept(ModItems.MORBIER_CHEESE_SLICE.get());
                output.accept(ModItems.EPOISSES_CHEESE_WHEEL.get());
                output.accept(ModItems.EPOISSES_CHEESE_SLICE.get());
                output.accept(ModItems.ROQUEFORT_CHEESE_WHEEL.get());
                output.accept(ModItems.ROQUEFORT_CHEESE_SLICE.get());
                output.accept(ModItems.COMTE_CHEESE_WHEEL.get());
                output.accept(ModItems.COMTE_CHEESE_SLICE.get());
                output.accept(ModItems.RED_LEICESTER_CHEESE_WHEEL.get());
                output.accept(ModItems.RED_LEICESTER_CHEESE_SLICE.get());
                output.accept(ModItems.SAGE_DERBY_CHEESE_WHEEL.get());
                output.accept(ModItems.SAGE_DERBY_CHEESE_SLICE.get());
                output.accept(ModItems.HUMBOLDT_FOG_CHEESE_WHEEL.get());
                output.accept(ModItems.HUMBOLDT_FOG_CHEESE_SLICE.get());
                output.accept(ModItems.VALENCAY_CHEESE_WHEEL.get());
                output.accept(ModItems.VALENCAY_CHEESE_SLICE.get());
                output.accept(ModItems.SAINTE_MAURE_DE_TOURAINE_CHEESE_WHEEL.get());
                output.accept(ModItems.SAINTE_MAURE_DE_TOURAINE_CHEESE_SLICE.get());
                output.accept(ModItems.TETE_DE_MOINE_CHEESE_WHEEL.get());
                output.accept(ModItems.TETE_DE_MOINE_CHEESE_SLICE.get());
                output.accept(ModItems.MANCHEGO_CHEESE_WHEEL.get());
                output.accept(ModItems.MANCHEGO_CHEESE_SLICE.get());
                output.accept(ModItems.OSSAU_IRATY_CHEESE_WHEEL.get());
                output.accept(ModItems.OSSAU_IRATY_CHEESE_SLICE.get());
                output.accept(ModItems.BRUNOST_CHEESE_WHEEL.get());
                output.accept(ModItems.BRUNOST_CHEESE_SLICE.get());
                output.accept(ModItems.CAMEMBERT_CHEESE_WHEEL.get());
                output.accept(ModItems.CAMEMBERT_CHEESE_SLICE.get());
                output.accept(ModItems.RACLETTE_CHEESE_WHEEL.get());
                output.accept(ModItems.RACLETTE_CHEESE_SLICE.get());
                output.accept(ModItems.GRUYERE_CHEESE_WHEEL.get());
                output.accept(ModItems.GRUYERE_CHEESE_SLICE.get());
                output.accept(ModItems.PARMIGIANO_REGGIANO_CHEESE_WHEEL.get());
                output.accept(ModItems.PARMIGIANO_REGGIANO_CHEESE_SLICE.get());
                output.accept(ModItems.LEIPAJUUSTO_CHEESE_WHEEL.get());
                output.accept(ModItems.LEIPAJUUSTO_CHEESE_SLICE.get());
                output.accept(ModItems.SMOKED_SCAMORZA_CHEESE_WHEEL.get());
                output.accept(ModItems.SMOKED_SCAMORZA_CHEESE_SLICE.get());
                output.accept(ModItems.VACHERIN_MONT_DOR_CHEESE_WHEEL.get());
                output.accept(ModItems.VACHERIN_MONT_DOR_CHEESE_SLICE.get());
                output.accept(ModItems.CABRALES_CHEESE_WHEEL.get());
                output.accept(ModItems.CABRALES_CHEESE_SLICE.get());       
                output.accept(ModItems.GRAHAM_CRACKER.get());  
                output.accept(ModItems.CHUM.get());
                output.accept(ModItems.FRIED_POTATO_SLICE.get());    
                output.accept(ModItems.FRIED_NAQUADAH_POTATO_SLICE.get());    
                output.accept(ModItems.TUNGSTEN_STEEL_APPLE.get()); 
                output.accept(ModItems.APPLE_HARD_CANDY.get());       
                output.accept(ModItems.CORED_APPLE.get()); 
                output.accept(ModItems.BAGUETTE.get());       
                output.accept(ModItems.UNBAKED_BAGUETTE.get()); 
                output.accept(ModItems.RAW_CHEESE_PIZZA.get()); 
                output.accept(ModItems.RAW_MINCE_MEAT_PIZZA.get()); 
                output.accept(ModItems.RAW_OLIVE_MUSHROOM_PIZZA.get());     
                output.accept(ModBlocks.CHEESE_PIZZA.get());       
                output.accept(ModBlocks.MINCE_MEAT_PIZZA.get());
                output.accept(ModBlocks.OLIVE_MUSHROOM_PIZZA.get());
                output.accept(ModItems.CHEESE_PIZZA_SLICE.get()); 
                output.accept(ModItems.MINCE_MEAT_PIZZA_SLICE.get());
                output.accept(ModItems.OLIVE_MUSHROOM_PIZZA_SLICE.get());
                output.accept(ModItems.MINCE_MEAT.get()); 
                output.accept(ModItems.COOKED_MINCE_MEAT.get()); 
                output.accept(ModItems.MEAT_INGOT.get()); 
                output.accept(ModItems.COOKED_MEAT_INGOT.get()); 
                output.accept(ModItems.COOKED_SAUSAGE.get()); 
                output.accept(ModItems.SAUSAGE.get()); 
                output.accept(ModItems.FERMENTED_CHORUS.get()); 
                output.accept(ModItems.FERMENTED_CHORUS_PIE.get());
                output.accept(ModItems.FERMENTED_CHORUS_PIE_SLICE.get());
                output.accept(ModItems.PORCHETTA.get());
                output.accept(ModItems.PORCHETTA_SLICE.get());
                output.accept(ModItems.BAKED_BEANS_TOAST.get());
                output.accept(ModItems.BAKED_BEANS.get());
                output.accept(ModItems.COOKED_LONG_GRAIN_RICE.get());
                output.accept(ModItems.PASTA_E_FAGIOLI.get());
                output.accept(ModItems.POLENTA.get());
                output.accept(ModItems.RISOTTO_BOWL.get());
                output.accept(ModItems.TORTELLINI_IN_BRODO.get());
                output.accept(ModItems.CAPONATA.get());
                output.accept(ModItems.CARBONARA.get());
                output.accept(ModItems.CARCIOFI_ALLA_ROMANA.get());
                output.accept(ModItems.CHUM_LASAGNA.get());
                output.accept(ModItems.FETTUCCINE_ALFREDO.get());
                output.accept(ModItems.MELANZANE_PARMIGIANA.get());
                output.accept(ModItems.NEAPOLITAN_LASAGNA.get());
                output.accept(ModItems.PASTA_ALLA_NORMA.get());
                output.accept(ModItems.PASTA_ALL_AMOGUS.get());
                output.accept(ModItems.PESTO_LASAGNA.get());
                output.accept(ModItems.RAFANATA.get());
                output.accept(ModItems.SPAGHETTI_ALL_ASSASSINA.get());
                output.accept(ModItems.VETELLO_TONNATO.get());
                output.accept(ModItems.GELATIN.get()); 
                output.accept(ModItems.PEA_PASTE.get()); 
                output.accept(ModItems.SYALS.get());       
                output.accept(ModItems.KETTLE_CHIPS.get()); 
                output.accept(ModItems.REDUCED_FAT_CHIPS.get());       
                output.accept(ModItems.BAG_O_CHIPS.get()); 
                output.accept(ModItems.VINEGAR_CHIPS.get());  
                output.accept(ModItems.NAQUADAH_CHIPS.get());
                output.accept(ModItems.OLIVE_SLICE.get());
                output.accept(ModItems.RED_ONION_SLICE.get());

                //output.accept(ModItems..get());       
                //output.accept(ModItems..get());
                output.accept(ModItems.RAW_BARG_KEBAB.get());
                output.accept(ModItems.RAW_CARROT_KEBAB.get());
                output.accept(ModItems.RAW_CHUM_KEBAB.get());
                output.accept(ModItems.RAW_KUBIDEH_KEBAB.get());
                output.accept(ModItems.RAW_MEAT_KEBAB.get());
                output.accept(ModItems.RAW_ONION_KEBAB.get());
                output.accept(ModItems.RAW_TAILFAT_KEBAB.get());
                output.accept(ModItems.RAW_TOMATO_KEBAB.get());
                output.accept(ModItems.BAKED_POTATO_WITH_STICK.get());
                output.accept(ModItems.BARG_KEBAB.get());
                output.accept(ModItems.CARROT_KEBAB.get());
                output.accept(ModItems.CHUM_KEBAB.get());
                output.accept(ModItems.CHUM_WITH_STICK.get());
                output.accept(ModItems.KEBAB_E_SOLTANI.get());
                output.accept(ModItems.KUBIDEH_KEBAB.get());
                output.accept(ModItems.MARSHMALLOW_STICK.get());
                output.accept(ModItems.MEAT_KEBAB.get());
                output.accept(ModItems.ONION_KEBAB.get());
                output.accept(ModItems.POTATO_WITH_STICK.get());
                output.accept(ModItems.TAILFAT_KEBAB.get());
                output.accept(ModItems.TOASTED_MARSHMALLOW_WITH_STICK.get());
                output.accept(ModItems.TOMATO_KEBAB.get());
                output.accept(ModItems.BAKED_CAKE_BOTTOM.get());
                output.accept(ModItems.BATCH_FRIED_POTATO_SLICE.get());
                output.accept(ModItems.CAPSULE_BODY.get());
                output.accept(ModItems.CAPSULE_HAT.get());
                output.accept(ModItems.CORNCOB.get());
                output.accept(ModItems.DITALINI.get());
                output.accept(ModItems.DRIED_CORN.get());
                output.accept(ModItems.DRIED_DITALINI.get());
                output.accept(ModItems.DRIED_LASAGNA.get());
                output.accept(ModItems.DRIED_RIGATONI.get());
                output.accept(ModItems.DRIED_SPAGHETTI.get());
                output.accept(ModItems.DRIED_TAGLIATELLE.get());
                output.accept(ModItems.EGG_PASTA_DOUGH.get());
                output.accept(ModItems.FLAT_DOUGH.get());
                output.accept(ModItems.FRENCH_FRY.get());
                output.accept(ModItems.FRIED_POTATO_STRIP.get());
                output.accept(ModItems.GRAHAM_DOUGH.get());
                output.accept(ModItems.GREASY_POTATO_SLICE.get());
                output.accept(ModItems.HOT_GRAHAM_CRACKER_BASE.get());
                output.accept(ModItems.HOT_GRAHAM_DOUGH.get());
                output.accept(ModItems.HOT_POTATO_SLICE.get());
                output.accept(ModItems.LASAGNA.get());
                output.accept(ModItems.LOW_FAT_POTATO_SLICE.get());
                output.accept(ModItems.PASTA_DOUGH.get());
                output.accept(ModItems.PEELED_POTATO.get());
                output.accept(ModItems.PIE_CRUST.get());
                output.accept(ModItems.THINLY_POTATO_SLICE.get());
                output.accept(ModItems.COARSE_POTATO_STRIP.get());
                output.accept(ModItems.RAW_JIAOZI.get());
                output.accept(ModItems.RAW_PELMENI.get());
                output.accept(ModItems.RIGATONI.get());
                output.accept(ModItems.SPAGHETTI.get());
                output.accept(ModItems.TAGLIATELLE.get());
                output.accept(ModItems.TORTELLINI.get());
                output.accept(ModItems.UNBAKED_BREAD.get());
                output.accept(ModItems.UNBAKED_BUN.get());
                output.accept(ModItems.UNBAKED_CAKE_BOTTOM.get());
                output.accept(ModItems.UNFILTERED_GRAHAM_CRACKER.get());
                output.accept(ModItems.BAKED_COCOA_BEANS.get());
                output.accept(ModItems.BROKEN_GRAHAM_CRACKER.get());
                output.accept(ModItems.BUN.get());
                output.accept(ModItems.COCOA_SHELL.get());
                output.accept(ModItems.EMERGENCY_RATIONS.get());
                output.accept(ModItems.HULLED_COCOA_BEAN.get());
                output.accept(ModItems.MARSHMALLOW_GUM.get());
                output.accept(ModItems.PEELED_BANANA.get());
                output.accept(ModItems.PREMIXED_PASTA_DOUGH.get());
                output.accept(ModItems.SWEET_DOUGH.get());
                output.accept(ModItems.VIBRANT_SANDWICH.get());
                output.accept(ModItems.BRITISH_BREAKFAST.get());
                output.accept(ModItems.MALTED_BREAD.get());
                output.accept(ModItems.MALTED_BREAD_TOAST.get());
                output.accept(ModItems.BEEF_SLICE.get());
                output.accept(ModItems.BEANS_WITH_TOMATO_SAUSE.get());
                output.accept(ModItems.BAGGED_GT_POPCORN.get());
                output.accept(ModItems.APPLE_HARD_CANDY_PLATE.get());
                output.accept(ModItems.APPLE_HARD_CANDY_FONDANT.get());
                output.accept(ModItems.FISH_AND_CHIPS.get());
                output.accept(ModItems.CRASHED_APPLE_HARD_CANDY.get());
                output.accept(ModItems.COOKED_BEEF_SLICE.get());
                output.accept(ModItems.COOKED_SAUSAGE_ROLL.get());
                output.accept(ModItems.FRIED_FISH.get());
                output.accept(ModItems.HOT_APPLE_HARD_CANDY_PLATE.get());
                output.accept(ModItems.HOT_GRAHAM_CRACKER.get());
                output.accept(ModItems.FLAVOURED_PELMENI.get());
                output.accept(ModItems.JIAOZI.get());
                output.accept(ModItems.MARSHMALLOW.get());
                output.accept(ModItems.MASHED_POTATO.get());
                output.accept(ModItems.MELTING_MILK_CHOCOLATE.get());
                output.accept(ModItems.MILK_CHOCOLATE.get());
                output.accept(ModItems.PELMENI.get());
                output.accept(ModItems.GT_POPCORN.get());
                output.accept(ModItems.SPOILED_MEAT.get());
                output.accept(ModItems.INDUSTRIALIST_PIE.get());
                output.accept(ModItems.SAUSAGE_ROLL.get());
                output.accept(ModItems.COAC.get());
                output.accept(ModItems.SEPIP.get());
                output.accept(ModItems.GTFO_PURPLE_DRINK.get());
                output.accept(ModItems.ANTAF.get());
                output.accept(ModItems.CRANBERRY_ETRIPS.get());
                output.accept(ModItems.ORANGE_JUICE.get());   
                output.accept(ModItems.APPLE_JUICE.get());   
                output.accept(ModItems.NAQUADAH_MILK.get());
                output.accept(ModItems.LENINADE.get()); 
                output.accept(ModItems.VODKA.get());       
                output.accept(ModItems.PURPLE_DRINK.get()); 
                output.accept(ModItems.ETRIPS.get());       
                output.accept(ModItems.SPARKLING_WATER.get());
                output.accept(ModItems.BEER.get());   
                output.accept(ModItems.QINGDAO_BEER.get());  
                output.accept(ModItems.GUINNESS_DRAUGHT.get());
                output.accept(ModItems.MURPHYS_IRISH_STOUT.get());
                output.accept(ModItems.BEAMISH_IRISH_STOUT.get());
                output.accept(ModItems.SMITHWICKS_RED_ALE.get());
                output.accept(ModItems.FRAOCH_HEATHER_ALE.get());
                output.accept(ModItems.THEAKSTON_OLD_PECULIER.get());
                output.accept(ModItems.FULLERS_LONDON_PRIDE.get());
                output.accept(ModItems.HOLY_BOUNTY_OYSTER_STOUT.get());
                output.accept(ModItems.ORIGINAL_LEIPZIGER_GOSE.get());
                output.accept(ModItems.UERIGE_ALT.get());
                output.accept(ModItems.SCHNEIDER_AVENTINUS_EISBOCK.get());
                output.accept(ModItems.LEIKEIM_STEINBIER.get());
                output.accept(ModItems.TUCHER_NUERNBERGER_ROTBIER.get());
                output.accept(ModItems.OBERPFAELZER_ZOIGL.get());
                output.accept(ModItems.BERLINER_KINDL_WEISSE_HIMBEERE.get());
                output.accept(ModItems.HACKER_PSCHORR_OKTOBERFEST_MAERZEN.get());
                output.accept(ModItems.ROGGENBIER.get());
                output.accept(ModItems.ZWIESELER_DAMPFBIER.get());
                output.accept(ModItems.BROYHAN.get());
                output.accept(ModItems.KOTTBUSSER.get());
                output.accept(ModItems.OHARAS_BARREL_AGED_LEANN_FOLLAIN.get());
                output.accept(ModItems.MOORHOUSES_BLACK_CAT_MILD.get());
                output.accept(ModItems.JW_LEES_HARVEST_ALE.get());
                output.accept(ModItems.PURPLE_MOOSE_CWRW_YSGAWEN.get());
                output.accept(ModItems.STADTBIER_MUENSTER_1480.get());
                output.accept(ModItems.RIEDENBURGER_HISTORISCHES_EMMERBIER.get());
                output.accept(ModItems.RITTERGUTS_LICHTENHAINER_WEISSE.get());
                output.accept(ModItems.NEUZELLER_KARTOFFELBIER.get());
                output.accept(ModItems.INSEL_KREIDE.get());
                output.accept(ModItems.DORTMUNDER_ADAM.get());
                output.accept(ModItems.BRAUNSCHWEIGER_MUMME_BIER.get());
                output.accept(ModItems.KUERBIS_KING.get());
                output.accept(ModItems.YBNSTOKER_SIBIR.get());
                output.accept(ModItems.ODIN_HONIGBIER.get());
                output.accept(ModItems.GRUIBINGER_BROTBIER.get());
                output.accept(ModItems.RIEDENBURGER_HIRSE_BIER.get());
                output.accept(ModItems.FRUEH_KOELSCH.get());
                output.accept(ModItems.AYINGER_ALTBAIRISCH_DUNKEL.get());
                output.accept(ModItems.PAULANER_NATUR_RADLER.get());
                output.accept(ModItems.CANTILLON_GUEUZE.get());
                output.accept(ModItems.RODENBACH_GRAND_CRU.get());
                output.accept(ModItems.SAISON_DUPONT.get());
                output.accept(ModItems.WESTMALLE_TRIPEL.get());
                output.accept(ModItems.ST_BERNARDUS_ABT_12.get());
                output.accept(ModItems.CANTILLON_KRIEK.get());
                output.accept(ModItems.ORVAL.get());
                output.accept(ModItems.DUVEL.get());
                output.accept(ModItems.HOEGAARDEN_ORIGINAL.get());
                output.accept(ModItems.LIEFMANS_OUD_BRUIN.get());
                output.accept(ModItems.WESTMALLE_DUBBEL.get());
                output.accept(ModItems.CHIMAY_DOREE.get());
                output.accept(ModItems.LINDEMANS_FARO.get());
                output.accept(ModItems.DE_KONINCK_BOLLEKE.get());
                output.accept(ModItems.DE_RANKE_XX_BITTER.get());
                output.accept(ModItems.GENTSE_GRUUT_AMBER.get());
                output.accept(ModItems.GOUDEN_CAROLUS_CHRISTMAS.get());
                output.accept(ModItems.HERCULE_STOUT.get());
                output.accept(ModItems.PAUWEL_KWAK.get());
                output.accept(ModItems.KASTEEL_ROUGE.get());
                output.accept(ModItems.SEEFBIER.get());
                output.accept(ModItems.CANTILLON_GRAND_CRU_BRUOCSELLA.get());
                output.accept(ModItems.CANTILLON_SAINT_LAMVINUS.get());
                output.accept(ModItems.CHOUFFE_IPA.get());
                output.accept(ModItems.SILLY_SCOTCH.get());
                output.accept(ModItems.VICARIS_TRIPEL_GUEUZE.get());
                output.accept(ModItems.JENLAIN_AMBREE.get());
                output.accept(ModItems.PIETRA_CHESTNUT_BEER.get());
                output.accept(ModItems.LANCELOT_TELENN_DU.get());
                output.accept(ModItems.METEOR_DE_PRINTEMPS.get());
                output.accept(ModItems.MONT_BLANC_LA_VIOLETTE.get());
                output.accept(ModItems.BOBS_BEER_PIMENT.get());
                output.accept(ModItems.GARRIGUES_BARRIQUE_CALVADOS.get());
                output.accept(ModItems.COLOMBA.get());
                output.accept(ModItems.BIERE_BOURBON_DODO.get());
                output.accept(ModItems.VOLCABESSE_GENTIANE_AMBER_ALE.get());
                output.accept(ModItems.OTTAKRINGER_WIENER_SPEZIAL.get());
                output.accept(ModItems.OTTAKRINGER_ROTES_ZWICKL.get());
                output.accept(ModItems.SCHLOSS_EGGENBERG_SAMICHLAUS_CLASSIC.get());
                output.accept(ModItems.SCHLOSS_EGGENBERG_URBOCK_23.get());
                output.accept(ModItems.WILDSHUT_BIO_ANTIQUE.get());
                output.accept(ModItems.STIEGL_GOLDBRAEU.get());
                output.accept(ModItems.STIEGL_PARACELSUS_BIO_ZWICKL.get());
                output.accept(ModItems.TRUMER_PILS.get());
                output.accept(ModItems.SCHREMSER_ROGGEN_BIO_BIER.get());
                output.accept(ModItems.GOESSER_STIFTS_ZWICKL_DUNKEL.get());
                output.accept(ModItems.DREHER_BAK.get());
                output.accept(ModItems.DREHER_HIDEGKOMLOS.get());
                output.accept(ModItems.SZENT_ANDRAS_OARANY.get());
                output.accept(ModItems.SZENT_ANDRAS_NAPKINCS.get());
                output.accept(ModItems.SZENT_ANDRAS_KORTES_BUZA.get());
                output.accept(ModItems.SZENT_ANDRAS_ALMAS_RETES.get());
                output.accept(ModItems.SZENT_ANDRAS_ESTHAJNAL_26.get());
                output.accept(ModItems.SZENT_ANDRAS_MONARCHISTA.get());
                output.accept(ModItems.MONYO_FLYING_RABBIT.get());
                output.accept(ModItems.MONYO_INVISIBLE_BIKINI.get());
                output.accept(ModItems.ZLATY_BAZANT_73.get());
                output.accept(ModItems.URPINER_DARK_11.get());
                output.accept(ModItems.URPINER_IPL_13_DRY_HOPPED.get());
                output.accept(ModItems.URPINER_EXCLUSIVE_16.get());
                output.accept(ModItems.ERB_WEIZEN.get());
                output.accept(ModItems.ERB_ZIBEN.get());
                output.accept(ModItems.ERB_BRAXATORIS.get());
                output.accept(ModItems.KALTENECKER_BROKAT.get());
                output.accept(ModItems.STUPAVAR_BLACK_IPA.get());
                output.accept(ModItems.STUPAVAR_PIVOVICA.get());
                output.accept(ModItems.PILSNER_URQUELL.get());
                output.accept(ModItems.BUDVAR_ORIGINAL.get());
                output.accept(ModItems.KOZEL_MIX.get());
                output.accept(ModItems.U_FLEKU_FLEKOVSKY_TMAVY_LEZAK.get());
                output.accept(ModItems.BERNARD_BOHEMIAN_ALE.get());
                output.accept(ModItems.PRIMATOR_WEIZEN.get());
                output.accept(ModItems.PRIMATOR_24_DOUBLE.get());
                output.accept(ModItems.MATUSKA_RAPTOR.get());
                output.accept(ModItems.SVIJANSKY_KNIZE_13.get());
                output.accept(ModItems.ZICHOVEC_NECTAR_OF_HAPPINESS_17.get());
                output.accept(ModItems.PIWO_GRODZISKIE.get());
                output.accept(ModItems.ZYWIEC_PORTER.get());
                output.accept(ModItems.PG4_JOPENBIER.get());
                output.accept(ModItems.WRCLW_SCHOPS.get());
                output.accept(ModItems.KORMORAN_IMPERIUM_PRUNUM.get());
                output.accept(ModItems.AMBER_KOZLAK.get());
                output.accept(ModItems.PINTA_ATAK_CHMIELU.get());
                output.accept(ModItems.PINTA_KWAS_JOTA.get());
                output.accept(ModItems.PINTA_OTO_MATA_IPA.get());
                output.accept(ModItems.KORMORAN_ORKISZOWE_Z_CZOSNKIEM.get());
                output.accept(ModItems.BIRRA_DEL_BORGO_EQUILIBRISTA.get());
                output.accept(ModItems.BIRRIFICIO_ITALIANO_TIPOPILS.get());
                output.accept(ModItems.BALADIN_NORA.get());
                output.accept(ModItems.BALADIN_ISAAC.get());
                output.accept(ModItems.BALADIN_XYAUYU.get());
                output.accept(ModItems.BIRRA_DEL_BORGO_DUCHESSA.get());
                output.accept(ModItems.VERDI_IMPERIAL_STOUT.get());
                output.accept(ModItems.BIRRIFICIO_DEL_DUCATO_LA_LUNA_ROSSA.get());
                output.accept(ModItems.BIRRA_DEL_BORGO_REALE_EXTRA.get());
                output.accept(ModItems.MENABREA_150_BIONDA.get());
                output.accept(ModItems.INEDIT_DAMM.get());
                output.accept(ModItems.ESTRELLA_GALICIA_1906_RESERVA_ESPECIAL.get());
                output.accept(ModItems.VOLL_DAMM_DOBLE_MALTA.get());
                output.accept(ModItems.MALQUERIDA.get());
                output.accept(ModItems.ALHAMBRA_RESERVA_1925.get());
                output.accept(ModItems.ALHAMBRA_NUMERADA_AMONTILLADO.get());
                output.accept(ModItems.LA_SAGRA_BOHIO.get());
                output.accept(ModItems.DOUGALLS_942.get());
                output.accept(ModItems.BASQUELAND_IMPARABLE.get());
                output.accept(ModItems.ESTRELLA_GALICIA_1906_BLACK_COUPAGE.get());
                output.accept(ModItems.LAMMIN_SAHTI.get());
                output.accept(ModItems.COOLHEAD_SALTED_LICORICE_RASPBERRY_SOUR.get());
                output.accept(ModItems.OLVI_SUOMALAINEN_OLUT.get());
                output.accept(ModItems.KOFF_PORTER.get());
                output.accept(ModItems.MALMGARD_EMMER_IPA.get());
                output.accept(ModItems.TEERENPELI_LAISKAJAAKKO.get());
                output.accept(ModItems.BYGLAND_VOSS.get());
                output.accept(ModItems.STOLT_STJORDALSOL.get());
                output.accept(ModItems.EIK_TID_KRYPTO.get());
                output.accept(ModItems.KINN_SLATTEOL.get());
                output.accept(ModItems.NOGNE_O_DARK_HORIZON_9_WHISKEY_EDITION.get());
                output.accept(ModItems.AEGIR_HABANERO_HELLES.get());
                output.accept(ModItems.GOTLANDSDRICKA.get());
                output.accept(ModItems.OMNIPOLLO_NOA_PECAN_MUD_CAKE.get());
                output.accept(ModItems.DUGGES_TROPIC_THUNDER.get());
                output.accept(ModItems.NARKE_KAGGEN_STORMAKTSPORTER.get());
                output.accept(ModItems.NILS_OSCAR_GOD_LAGER.get());
                output.accept(ModItems.WISBY_KLOSTER.get());
                output.accept(ModItems.HERSLEV_MARK_HO.get());
                output.accept(ModItems.TUBORG_JULEBRYG.get());
                output.accept(ModItems.CARLSBERG_1883.get());
                output.accept(ModItems.MIKKELLER_BEER_GEEK_BREAKFAST.get());
                output.accept(ModItems.TO_OL_GOSE_TO_HOLLYWOOD.get());
                output.accept(ModItems.TO_OL_45_DAYS_ORGANIC_PILSNER.get());
                output.accept(ModItems.BORG_SNORRI_10.get());
                output.accept(ModItems.EINSTOK_ICELANDIC_WEE_HEAVY.get());
                output.accept(ModItems.EINSTOK_ARCTIC_BERRY_ALE.get());
                output.accept(ModItems.BORG_GARUN_19.get());
                output.accept(ModItems.BORG_ULFUR_3.get());
                output.accept(ModItems.EINSTOK_ICELANDIC_WHITE_ALE.get());
                output.accept(ModItems.VOLKAN_BLACK.get());
                output.accept(ModItems.RED_DONKEY.get());
                output.accept(ModItems.SOLO_HORIATIKI.get());
                output.accept(ModItems.NISSOS_7_BEAUFORT.get());
                output.accept(ModItems.CHIOS_SMOKED_ROBUST_PORTER.get());
                output.accept(ModItems.TORCH_HONEY_PEPPER_ALE.get());
                output.accept(ModItems.TORCH_TOKYO_ZEN_LAGER.get());
                output.accept(ModItems.GARA_GUZU_MAYHOS.get());
                output.accept(ModItems.EFES_HAUS_RYE_IPA.get());
                output.accept(ModItems.BOMONTI_FILTRESIZ.get());
                output.accept(ModItems.CYPRUS_BRONZE_AGE_ALE.get());
                output.accept(ModItems.CYPRUS_GRAPE_ALE_RUBY.get());
                output.accept(ModItems.KEO_BEER.get());
                output.accept(ModItems.CROSSLINE_NOISE.get());
                output.accept(ModItems.CROSSLINE_ATHOC.get());
                output.accept(ModItems.ORIEL_CUVEE_PERSICA.get());
                output.accept(ModItems.HOP_HOOLIGANS_DARK_SWARM.get());
                output.accept(ModItems.ZAGANU_ADONIS_PALE_ALE.get());
                output.accept(ModItems.HILLS_HEART_BEET.get());
                output.accept(ModItems.HILLS_DOUBLE_RAUCH.get());
                output.accept(ModItems.DOGMA_SERBIAN_BARRELS_NO_7.get());
                output.accept(ModItems.KABINET_PLAVO.get());
                output.accept(ModItems.BRLOG_NINSKA_GOSE.get());
                output.accept(ModItems.MEDVEDGRAD_GRICKA_VJESTICA.get());
                output.accept(ModItems.RESERVOIR_DOGS_LONE_WOLF.get());
                output.accept(ModItems.LOBIK_DIVJAK.get());
                output.accept(ModItems.GORSTAK_BORISLAV.get());
                output.accept(ModItems.MAMMUT_PUNCH.get());
                output.accept(ModItems.SKOPSKO_WEISS.get());
                output.accept(ModItems.BIRRA_KORCA_E_ZEZE.get());
                output.accept(ModItems.PEJA_BEER_HELLES.get());
                output.accept(ModItems.SOFIISKI_WEISSE.get());
                output.accept(ModItems.JOPEN_KOYT.get());
                output.accept(ModItems.DE_WIJKSE_DIKKE.get());
                output.accept(ModItems.OEDIPUS_THAI_THAI.get());
                output.accept(ModItems.TEXELS_SKUUMKOPPE.get());
                output.accept(ModItems.LA_TRAPPE_ISIDOR.get());
                output.accept(ModItems.OURDALLER_WELLEN.get());
                output.accept(ModItems.OURDALLER_KAREL.get());
                output.accept(ModItems.BATTIN_FRUITEE.get());
                output.accept(ModItems.TWISTED_CAT_RUBY_BARREL_AGED_TRIPLE_ALE.get());
                output.accept(ModItems.TWISTED_CAT_DIDDELENGER_PILS.get());
                output.accept(ModItems.BFM_LA_MEULE.get());
                output.accept(ModItems.CIAO_CASTEGNA.get());
                output.accept(ModItems.APPENZELLER_HANFBLUETE_NATURTRUEB.get());
                output.accept(ModItems.BFM_LABBAYE_DE_SAINT_BON_CHIEN.get());
                output.accept(ModItems.TSCHLIN_AMBRA.get());
                output.accept(ModItems.LETRA_RED_PUMPKIN.get());
                output.accept(ModItems.DOIS_CORVOS_HORACIO_MUSCATEER.get());
                output.accept(ModItems.CORAL_TONICA.get());
                output.accept(ModItems.MELO_ABREU_ESPECIAL.get());
                output.accept(ModItems.SUPER_BOCK_SELECAO_1927_BARREL_AGED_PREMIUM_LAGER.get());
                output.accept(ModItems.LORD_CHAMBRAY_PRICKLY_PEAR_JUICY_IPA.get());
                output.accept(ModItems.LORD_CHAMBRAY_CANTALOUPE_ISLAND_GOZE.get());
                output.accept(ModItems.LORD_CHAMBRAY_SAN_BLAS.get());
                output.accept(ModItems.FARSONS_LACTO_MILK_STOUT.get());
                output.accept(ModItems.CISK_LAGER.get());
                output.accept(ModItems.ALIVARIA_KALYADNY_TSUD_WITH_TANGERINE.get());
                output.accept(ModItems.ALIVARIA_KRAUT_TOMATO_GOSE.get());
                output.accept(ModItems.ALIVARIA_KRAUT_CHERRY_ALE.get());
                output.accept(ModItems.LIDSKOE_STARY_ZAMOK.get());
                output.accept(ModItems.HAS_BREW_HOP_BLUES_SABRO.get());
                output.accept(ModItems.ZAVOD_BLOODY_MARY.get());
                output.accept(ModItems.BALTIKA_NO_6_PORTER.get());
                output.accept(ModItems.ZHIGULEVSKOYE.get());
                output.accept(ModItems.JAWS_ATOMNAYA_PRACHECHNAYA.get());
                output.accept(ModItems.AF_BREW_LOBOTOMY_2026.get());
                output.accept(ModItems.TSYPA_PID_SMEREKOV.get());
                output.accept(ModItems.UMANPIVO_UKRAINIAN_GOLDEN_ALE.get());
                output.accept(ModItems.LVIVSKE_RIZDVYANE.get());
                output.accept(ModItems.OBOLON_VELVET.get());
                output.accept(ModItems.UMANSKE_HONEY.get());
                //胶囊 GTFO守门员
                output.accept(ModItems.FERMENTED_CHORUS_CAPSULE.get()); 
                output.accept(ModItems.GELATIN_CAPSULE.get()); 
                output.accept(ModItems.PARACETAMOL_CAPSULE.get());
                output.accept(ModItems.VIBRANT_CAPSULE.get()); 
                output.accept(ModItems.PLUTONIUM_241_CAPSULE.get()); 
                //黑刺李浆果 马斯卡葡萄 榅桲 氧葡萄 棱珠 诡异挂果 杨桃 榴莲 柚子 哈密瓜 黑莓 覆盆子 黑加仑 醋栗 车厘子 橄榄 李子 杏子 青梅 青提 百香果 火龙果 红心火龙果 冬青果 
                //山楂 石榴 无花果 牛油果 西柚 荔枝 木瓜 灯笼果 姬海棠 蛋黄果 朽老苹果 柿子 山竹 杨梅 椰枣
                //佛手柑 嘉宝果 火参果 红毛丹 海葡萄 杜鹃莓 野莓 金桔 香蕉 暗紫浆果 接骨木莓
                //巴坦木 开心果 松子 板栗 腰果 榛子 杏仁 核桃      
                //腐芋 香芋 
                //三叶虾 恐龙 帝王蟹 鲍鱼 龙虾 鹿肉 山羊肉 野猪肉 野牛肉
                //
                output.accept(ModItems.SPECIAL_WHEAT_FLOUR.get());  //特制面粉
                //output.accept(ModItems..get());  //莲蓉和咸蛋黄
                //output.accept(ModItems..get());  //果仁和火腿
                //output.accept(ModItems..get());  //黑芝麻和豆沙
                //output.accept(ModItems..get());  //糯米和椰蓉
                //output.accept(ModItems..get());  //莲蓉双黄月饼
                output.accept(ModItemsMooncake.FIVE_KERNALS_HAM_MOONCAKE.get());  //五仁火腿月饼
                output.accept(ModItemsMooncake.BLACK_SESAME_RED_BEAN_PASTE_MOONCAKE.get());  //芝麻豆沙月饼
                output.accept(ModItemsMooncake.SNOW_SKIN_COCONUT_MOONCAKE.get());  //冰皮椰蓉月饼    
                output.accept(ModItemsMooncake.SLOE_BERRIES_MOONCAKE.get());  //换色月饼
                output.accept(ModItemsMooncake.MUSCADINE_GRAPES_MOONCAKE.get());
                output.accept(ModItemsMooncake.MEMBRILLO_MOONCAKE.get());
                output.accept(ModItemsMooncake.OXYGRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.PEARLIPEARL_MOONCAKE.get());
                output.accept(ModItemsMooncake.WARPED_LAUREL_MOONCAKE.get());
                output.accept(ModItemsMooncake.ROSE_HIPS_MOONCAKE.get());
                output.accept(ModItemsMooncake.BLACK_OLIVE_FRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.LANTERN_FRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.HIMEKAIDO_MOONCAKE.get());
                output.accept(ModItemsMooncake.LUCUMA_MOONCAKE.get());
                output.accept(ModItemsMooncake.HOARY_APPLE_MOONCAKE.get());
                output.accept(ModItemsMooncake.SEA_GRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.ARBUTUS_BERRIES_MOONCAKE.get());
                output.accept(ModItemsMooncake.WILDBERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.GEARO_BERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.BLACK_GRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.WARPED_GRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.CRIMSON_GRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.LAPISBERRIES_MOONCAKE.get());
                output.accept(ModItemsMooncake.SPONGEKIN_MOONCAKE.get());
                output.accept(ModItemsMooncake.ROTBULB_MOONCAKE.get());
                output.accept(ModItemsMooncake.UBE_MOONCAKE.get());
                output.accept(ModItemsMooncake.STARFRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.DURIAN_MOONCAKE.get());
                output.accept(ModItemsMooncake.GREEN_POMELO_MOONCAKE.get());
                output.accept(ModItemsMooncake.CANTALOUPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.PEAR_MOONCAKE.get());
                output.accept(ModItemsMooncake.RASPBERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.BLACKCURRANT_MOONCAKE.get());
                output.accept(ModItemsMooncake.GOOSEBERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.CHERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.OLIVE_MOONCAKE.get());
                output.accept(ModItemsMooncake.PLUM_MOONCAKE.get());
                output.accept(ModItemsMooncake.APRICOT_MOONCAKE.get());
                output.accept(ModItemsMooncake.GREEN_PLUM_MOONCAKE.get());
                output.accept(ModItemsMooncake.GREEN_GRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.PASSION_FRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.DRAGON_FRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.RED_DRAGON_FRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.HOLLY_BERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.HAWTHORN_MOONCAKE.get());
                output.accept(ModItemsMooncake.POMEGRANATE_MOONCAKE.get());
                output.accept(ModItemsMooncake.FIG_MOONCAKE.get());
                output.accept(ModItemsMooncake.AVOCADO_MOONCAKE.get());
                output.accept(ModItemsMooncake.GRAPEFRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.LYCHEE_MOONCAKE.get());
                output.accept(ModItemsMooncake.PAPAYA_MOONCAKE.get());
                output.accept(ModItemsMooncake.MANGOSTEEN_MOONCAKE.get());
                output.accept(ModItemsMooncake.WAXBERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.DATE_MOONCAKE.get());
                output.accept(ModItemsMooncake.BERGAMOT_MOONCAKE.get());
                output.accept(ModItemsMooncake.JABUTICABA_MOONCAKE.get());
                output.accept(ModItemsMooncake.KIWANO_MOONCAKE.get());
                output.accept(ModItemsMooncake.RAMBUTAN_MOONCAKE.get());
                output.accept(ModItemsMooncake.KUMQUAT_MOONCAKE.get());
                output.accept(ModItemsMooncake.BANANA_MOONCAKE.get());
                output.accept(ModItemsMooncake.ELDERBERRY_MOONCAKE.get());
                output.accept(ModItemsMooncake.ALMOND_MOONCAKE.get());
                output.accept(ModItemsMooncake.PISTACHIO_MOONCAKE.get());
                output.accept(ModItemsMooncake.PINE_NUT_MOONCAKE.get());
                output.accept(ModItemsMooncake.CHESTNUT_MOONCAKE.get());
                output.accept(ModItemsMooncake.CASHEW_MOONCAKE.get());
                output.accept(ModItemsMooncake.HAZELNUT_MOONCAKE.get());
                output.accept(ModItemsMooncake.WALNUT_MOONCAKE.get());
                output.accept(ModItemsMooncake.WHITE_GRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.RED_GRAPE_MOONCAKE.get());
                output.accept(ModItemsMooncake.CITRON_MOONCAKE.get());
                output.accept(ModItemsMooncake.GREEN_APPLE_MOONCAKE.get());
                output.accept(ModItemsMooncake.KIWI_MOONCAKE.get());
                output.accept(ModItemsMooncake.PERSIMMON_MOONCAKE.get());   
                output.accept(ModItemsMooncake.WHITE_STRAWBERRIES_MOONCAKE.get());
                output.accept(ModItemsMooncake.STYGIAN_POMEGRANATE_MOONCAKE.get());
                output.accept(ModItemsMooncake.VILLAGE_LIME_MOONCAKE.get());
                output.accept(ModItemsMooncake.THUNDER_FRUIT_MOONCAKE.get());
                output.accept(ModItemsMooncake.CLOUD_BERRIES_MOONCAKE.get());
                output.accept(ModItemsMooncake.LEMON_MOONCAKE.get());
                output.accept(ModItemsMooncake.PEACH_MOONCAKE.get());             
                //output.accept(ModItems..get());
                //output.accept(ModItems..get()); 
                //output.accept(ModItems..get());       
                //output.accept(ModItems..get());
                //output.accept(ModItems..get());      
                //output.accept(ModItems..get());
                output.accept(ModItems.BETEL_NUT_DRIED.get());       //干制槟榔
                /*
                output.accept(ModItems.ADZUKI_CURRY_CUP.get()); //集成式捆绑
                output.accept(ModItems.ADZUKI_MILK_TEA_CUP.get());
                output.accept(ModItems.BEER_GLASS.get());
                output.accept(ModItems.BEER_SWIG.get());
                output.accept(ModItems.BLACK_TEA_CUP.get());
                output.accept(ModItems.BLOODY_MARY_GLASS.get());
                output.accept(ModItems.BLOODY_MARY_SWIG.get());
                output.accept(ModItems.BORSCHT.get());
                output.accept(ModItems.BORSCHT_CUP.get());
                output.accept(ModItems.COFFEE_CUP.get());
                output.accept(ModItems.DANDELION_TEA_CUP.get());
                output.accept(ModItems.DREAD_NOG_GLASS.get());
                output.accept(ModItems.DREAD_NOG_SWIG.get());
                output.accept(ModItems.EGG_GROG_GLASS.get());
                output.accept(ModItems.EGG_GROG_SWIG.get());
                output.accept(ModItems.GLITTERING_GRENADINE_GLASS.get());
                output.accept(ModItems.GLITTERING_GRENADINE_SWIG.get());
                output.accept(ModItems.GREEN_TEA_CUP.get());
                output.accept(ModItems.KOMBUCHA_GLASS.get());
                output.accept(ModItems.KOMBUCHA_SWIG.get());
                output.accept(ModItems.LONG_BLACK_TEA_CUP.get());
                output.accept(ModItems.LONG_COFFEE_CUP.get());
                output.accept(ModItems.LONG_DANDELION_TEA_CUP.get());
                output.accept(ModItems.LONG_GREEN_TEA_CUP.get());
                output.accept(ModItems.LONG_YELLOW_TEA_CUP.get());
                output.accept(ModItems.MEAD_GLASS.get());
                output.accept(ModItems.MEAD_SWIG.get());
                output.accept(ModItems.MINT_GREEN_TEA_CUP.get());
                output.accept(ModItems.MOCHA_COFFEE_CUP.get());
                output.accept(ModItems.NETTLE_SOUP.get());
                output.accept(ModItems.NETTLE_SOUP_CUP.get());
                output.accept(ModItems.PALE_JANE_GLASS.get());
                output.accept(ModItems.PALE_JANE_SWIG.get());
                output.accept(ModItems.POWDERED_BLACK_TEA_LEAVES.get());
                output.accept(ModItems.POWDERED_GREEN_TEA_LEAVES.get());
                output.accept(ModItems.POWDERED_MINT_LEAVES.get());
                output.accept(ModItems.POWDERED_VANILLA_PODS.get());
                output.accept(ModItems.POWDERED_YELLOW_TEA_LEAVES.get());
                output.accept(ModItems.PURULENT_TEA_CUP.get());
                output.accept(ModItems.RADIANT_BREW.get());
                output.accept(ModItems.RADIANT_BREW_GLASS.get());
                output.accept(ModItems.RADIANT_BREW_SWIG.get());
                output.accept(ModItems.RED_RUM_GLASS.get());
                output.accept(ModItems.RED_RUM_SWIG.get());
                output.accept(ModItems.RICE_WINE_GLASS.get());
                output.accept(ModItems.RICE_WINE_SWIG.get());
                output.accept(ModItems.ROOT_BEER.get());
                output.accept(ModItems.ROOT_BEER_GLASS.get());
                output.accept(ModItems.ROOT_BEER_SWIG.get());
                output.accept(ModItems.ROSE_HIP_TEA_CUP.get());
                output.accept(ModItems.SACCHARINE_RUM_GLASS.get());
                output.accept(ModItems.SACCHARINE_RUM_SWIG.get());
                output.accept(ModItems.SALTY_FOLLY_GLASS.get());
                output.accept(ModItems.SALTY_FOLLY_SWIG.get());
                output.accept(ModItems.SCARLET_CHEESEBURGER.get());
                output.accept(ModItems.STEEL_TOE_STOUT_GLASS.get());
                output.accept(ModItems.STEEL_TOE_STOUT_SWIG.get());
                output.accept(ModItems.STRONGROOT_ALE_GLASS.get());
                output.accept(ModItems.STRONGROOT_ALE_SWIG.get());
                output.accept(ModItems.STRONG_BLACK_TEA_CUP.get());
                output.accept(ModItems.STRONG_COFFEE_CUP.get());
                output.accept(ModItems.STRONG_GREEN_TEA_CUP.get());
                output.accept(ModItems.STRONG_PURULENT_TEA_CUP.get());
                output.accept(ModItems.STRONG_ROSE_HIP_TEA_CUP.get());
                output.accept(ModItems.STRONG_YELLOW_TEA_CUP.get());
                output.accept(ModItems.VANILLA_MILK_TEA_CUP.get());
                output.accept(ModItems.VODKA_GLASS.get());
                output.accept(ModItems.VODKA_SWIG.get());
                output.accept(ModItems.WHITE_STRAWBERRY_CAKE_SLICE.get());
                output.accept(ModItems.WHITE_STRAWBERRY_ICE_CREAM.get());
                output.accept(ModItems.WHITE_STRAWBERRY_MILKSHAKE.get());
                output.accept(ModItems.WITHERING_DROSS_GLASS.get());
                output.accept(ModItems.WITHERING_DROSS_SWIG.get());
                output.accept(ModItems.YELLOW_TEA_CUP.get());
                output.accept(ModItems.POWDERED_ADZUKI_BEANS.get());//集成守门员
                 */
                output.accept(ModItems.BLACK_BURGER.get());       //黑麦汉堡
                output.accept(ModItems.BLACK_BURGER_BOTTOM.get());       //黑麦汉堡底
                output.accept(ModItems.BLACK_BURGER_TOP.get());       //黑麦汉堡顶
                output.accept(ModItems.BARLEY_BURGER.get());       //大麦汉堡
                output.accept(ModItems.BARLEY_BURGER_BOTTOM.get());       //大麦汉堡底
                output.accept(ModItems.BARLEY_BURGER_TOP.get());       //大麦汉堡顶
                output.accept(ModItems.CASSAVA_BURGER.get());       //木薯汉堡
                output.accept(ModItems.CASSAVA_BURGER_BOTTOM.get());       //木薯汉堡底
                output.accept(ModItems.CASSAVA_BURGER_TOP.get());       //木薯汉堡顶
                output.accept(ModItems.CORN_BURGER.get());       //玉米汉堡
                output.accept(ModItems.CORN_BURGER_BOTTOM.get());       //玉米汉堡底
                output.accept(ModItems.CORN_BURGER_TOP.get());       //玉米汉堡顶
                output.accept(ModItems.EVOLUTCORN_BURGER.get());       //白垩玉藜堡 
                output.accept(ModItems. EVOLUTCORN_BURGER_BOTTOM.get());       //白垩玉藜堡底
                output.accept(ModItems.EVOLUTCORN_BURGER_TOP.get());       //白垩玉藜堡顶
                output.accept(ModItems.KWAT_WHEAT_BURGER.get());       //瓦斯麦堡 
                output.accept(ModItems.KWAT_WHEAT_BURGER_BOTTOM.get());       //瓦斯麦堡底
                output.accept(ModItems.KWAT_WHEAT_BURGER_TOP.get());       //瓦斯麦堡顶
                output.accept(ModItems.BLACK_OAK_BURGER.get());         //黑橡子
                output.accept(ModItems.BLACK_OAK_BURGER_BOTTOM.get());             //黑橡子
                output.accept(ModItems.BLACK_OAK_BURGER_TOP.get());                //黑橡子
                output.accept(ModItems.OAK_BURGER.get());       //橡子
                output.accept(ModItems.OAK_BURGER_BOTTOM.get());       //橡子
                output.accept(ModItems.OAK_BURGER_TOP.get());       //橡子
                output.accept(ModItems.SWEET_POTATO_BURGER.get());       //红薯
                output.accept(ModItems.SWEET_POTATO_BURGER_BOTTOM.get());       //红薯
                output.accept(ModItems.SWEET_POTATO_BURGER_TOP.get());       //红薯
                output.accept(ModItems.PUMPKIN_BURGER.get());       //南瓜
                output.accept(ModItems.PUMPKIN_BURGER_BOTTOM.get());       //南瓜
                output.accept(ModItems.PUMPKIN_BURGER_TOP.get());       //南瓜
                output.accept(ModItems.NUT_BURGER.get());       //坚果
                output.accept(ModItems.NUT_BURGER_BOTTOM.get());       //坚果
                output.accept(ModItems.NUT_BURGER_TOP.get());       //坚果
                output.accept(ModItems.GHAST_BURGER.get());       //恶魂
                output.accept(ModItems.GHAST_BURGER_BOTTOM.get());       //恶魂
                output.accept(ModItems.GHAST_BURGER_TOP.get());       //恶魂
                output.accept(ModItems.BANANA_BURGER.get());       //香蕉
                output.accept(ModItems.BANANA_BURGER_BOTTOM.get());       //香蕉
                output.accept(ModItems.BANANA_BURGER_TOP.get());       //香蕉
                output.accept(ModItems.POTATO_BURGER.get());       //马铃薯
                output.accept(ModItems.POTATO_BURGER_BOTTOM.get());       //马铃薯
                output.accept(ModItems.POTATO_BURGER_TOP.get());       //马铃薯
                output.accept(ModItems.DIAMOND_LATTICE_POTATO_BURGER.get());       //晶格马铃薯
                output.accept(ModItems.DIAMOND_LATTICE_POTATO_BURGER_BOTTOM.get());       //晶格马铃薯
                output.accept(ModItems.DIAMOND_LATTICE_POTATO_BURGER_TOP.get());       //晶格马铃薯
                output.accept(ModItems.NEUTRONIUM_BURGER.get());       //简并态汉堡
                output.accept(ModItems.NEUTRONIUM_BURGER_BOTTOM.get());       //简并态汉堡底
                output.accept(ModItems.NEUTRONIUM_BURGER_TOP.get());       //
                output.accept(ModItems.NEUTRONIUM_BUTTER.get());       //中子素黄油
                output.accept(ModItems.RYE_DOUGH.get());
                output.accept(ModItems.BARLEY_DOUGH.get());
                output.accept(ModItems.GIANT_CLAM_MEAT.get());     //砗磲肉
                output.accept(ModItems.CRAB_MEAT.get());   //蟹肉
                output.accept(ModItems.WAGYU_BEEF.get());
                output.accept(ModItems.SOUR_CREAM.get());  //酸奶油   酱料类在此！！！
                output.accept(ModItems.ANCIENT_SAUCE.get());
                output.accept(ModItems.BBQ_SAUCE.get());
                output.accept(ModItems.BLAZE_SAUCE.get());
                output.accept(ModItems.LIME_SAUCE.get());
                output.accept(ModItems.MAYO_SAUCE.get());
                output.accept(ModItems.PEPPER_SAUCE.get());
                output.accept(ModItems.PIZZA_SAUCE_ALFREDO.get());
                output.accept(ModItems.PIZZA_SAUCE_BLAZE.get());
                output.accept(ModItems.PIZZA_SAUCE_SEAFOOD.get());
                output.accept(ModItems.PIZZA_SAUCE_TOMATO.get());
                output.accept(ModItems.PIZZA_SAUCE_TORCH.get());
                output.accept(ModItems.POMEGRANATE_SAUCE.get());
                output.accept(ModItems.SEAFOOD_SAUCE.get());
                output.accept(ModItems.URCHIN_SAUCE.get());                  //酱料类 汉堡店的结束别这插入了
                output.accept(ModItems.BECHAMEL_SAUCE.get());
                output.accept(ModItems.ESPAGNOLE_SAUCE.get());
                output.accept(ModItems.FRENCH_TOMATO_SAUCE.get());
                output.accept(ModItems.HOLLANDAISE_SAUCE.get());
                output.accept(ModItems.VELOUTE_SAUCE.get());   //酱料类 在这后面插入
                output.accept(ModItems.TOMATO_PASTE.get());
                output.accept(ModItems.GOKIBURI_YAKI.get()); //蟑螂乐事？
                output.accept(ModItems.JUICY_ROAST_ROACH.get());
                output.accept(ModItems.PROTEIN_BLOCK.get());
                output.accept(ModItems.ROACH_BURGER.get());
                output.accept(ModItems.ROACH_PATTY.get());
                output.accept(ModItems.ROACH_ROLL.get());
                output.accept(ModItems.ROACH_SALAD_PLATTER.get());
                output.accept(ModItems.ROACH_SANDWICH.get());
                output.accept(ModItems.ROACH_SKEWER.get());
                output.accept(ModItems.ROACH_WHISKER_CANDY.get());
                output.accept(ModItems.ROACH_MEATBALL.get());
                output.accept(ModItemsJelly.SLOE_BERRIES_JELLY.get());
                output.accept(ModItemsJelly.MUSCADINE_GRAPES_JELLY.get());
                output.accept(ModItemsJelly.MEMBRILLO_JELLY.get());
                output.accept(ModItemsJelly.OXYGRAPE_JELLY.get());
                output.accept(ModItemsJelly.PEARLIPEARL_JELLY.get());
                output.accept(ModItemsJelly.WARPED_LAUREL_JELLY.get());
                output.accept(ModItemsJelly.ROSE_HIPS_JELLY.get());
                output.accept(ModItemsJelly.BLACK_OLIVE_FRUIT_JELLY.get());
                output.accept(ModItemsJelly.LANTERN_FRUIT_JELLY.get());
                output.accept(ModItemsJelly.HIMEKAIDO_JELLY.get());
                output.accept(ModItemsJelly.LUCUMA_JELLY.get());
                output.accept(ModItemsJelly.HOARY_APPLE_JELLY.get());
                output.accept(ModItemsJelly.SEA_GRAPE_JELLY.get());
                output.accept(ModItemsJelly.ARBUTUS_BERRIES_JELLY.get());
                output.accept(ModItemsJelly.WILDBERRY_JELLY.get());
                output.accept(ModItemsJelly.GEARO_BERRY_JELLY.get());
                output.accept(ModItemsJelly.BLACK_GRAPE_JELLY.get());
                output.accept(ModItemsJelly.WARPED_GRAPE_JELLY.get());
                output.accept(ModItemsJelly.CRIMSON_GRAPE_JELLY.get());
                output.accept(ModItemsJelly.LAPISBERRIES_JELLY.get());
                output.accept(ModItemsJelly.SPONGEKIN_JELLY.get());
                output.accept(ModItemsJelly.STRAWBERRIES_JELLY.get());
                output.accept(ModItemsJelly.WHITE_STRAWBERRIES_JELLY.get());
                output.accept(ModItemsJelly.STYGIAN_POMEGRANATE_JELLY.get());
                output.accept(ModItemsJelly.VILLAGE_LIME_JELLY.get());
                output.accept(ModItemsJelly.THUNDER_FRUIT_JELLY.get());
                output.accept(ModItemsJelly.CLOUD_BERRIES_JELLY.get());
                output.accept(ModItemsJelly.CHERRY_JELLY.get());
                output.accept(ModItemsSmokerFish.SMOKER_COD.get());   //烟熏系列
                output.accept(ModItemsSmokerFish.SMOKER_SALMON.get());
                output.accept(ModItemsSmokerFish.SMOKER_TROPICAL_FISH.get());
                output.accept(ModItemsSmokerFish.SMOKER_PUFFERFISH.get());
                output.accept(ModItemsSmokerFish.SMOKER_CATFISH.get());
                //output.accept(ModItems..get());
                //output.accept(ModItems..get());
                
            })
            .build()
    );
 
                /*
                我是真的没想到啊
                几年前的大饼居然在这里去做了
                不过优先统计特殊I和II的食物
                特殊I：不可制作
                特殊II：可以制作但是限定

                I不可制作：
                大神爱心慕斯蛋糕、可乐小子饼干、树根蛋糕、彩虹天堂-零卡、彩虹天堂、超豪华鸡腿便当、干净的罐头
                西瓜冰沙、牛奶雪糕、Q软彩虹糖
                七巧五子拼盘、甜蜜七巧果、浓情巧克力慕斯、恋语棉花糖、爱心甜甜圈
                生日蛋糕、爱心巧克力
                手工饺子、思念彩虹糖
                自制石头烤肉、飘香荷叶烤鸡、冰爽莓莓                   来源：周末巡逻-克里斯
                活力热狗、铁板鱿鱼、午后巡逻套餐                       来源：周末巡逻-海德尔
                销魂叉烧饭、焦糖布丁、青草地甜筒、虾尾拌面、芥末虾球    来源：周末巡逻-巴格克星
                派对拐杖糖、赤郡奶酪、肥仔米、滋补椰子鸡               来源：周末巡逻-朵洛希·哈维
                秘制油泼面、海鲜烩饭、绵绵泡芙、香甜柿饼               来源：周末巡逻-海伦娜·薇恩
                珍珠丸子、红枣糕、甜水面、肉酱千层面                   来源：周末巡逻-海德尔
                三鲜冰粉、糯米糖藕                                    来源：周末巡逻-哈提  
                秘制烤肉              
                糖年糕、莓果蛋糕、百物炖肉菜、金银满屋、雪人糯米滋
                新禧春卷、年年有鱼、吉祥年糕、五福饺子             来源：历年春节活动
                庆典蛋糕                                         来源：周年活动
                杏仁布丁、圣诞姜饼、奶油玉米浓汤
                汉堡王狂欢套餐、大士神仙水                        来源：联动
                爱意巧克力、白巧克力
                嫩烤香草羊排
                九转大肠
                好事者的玩笑
                染毒烤肉串、整蛊果子、快过期的罐头
                方便面、奇怪的方便面
                海鲜全家福、海陆豪华大餐
                四叶草抹茶慕斯、四叶草鲜奶油蛋糕、幸运香草舒芙蕾、幸福四叶草巴菲、四叶草彩虹蛋糕、幸运香草马克龙
                糖霜李子、枫叶棒棒糖、紫藤花茶、樱花果冻

                II可以制作但是限定
                麻辣肉片、鸳鸯鱼丸、养生蔬菜
                椒盐藕饼、藕粉羹
                金鱼果汤、金!鱼果汤
                惊奇南瓜切片
                菊花茶
                白条鱼生、烤赤魟、烤针鱼、油炸雨鱼
                魔鬼鱼与小丑鱼料理

                元宵节
                中秋节
                端午节
                感恩节

                完事之后就是零食和餐厅快餐了
                餐厅快餐有从神秘的kfc里面发现更神秘的吮指原味鸡全家桶了
                吮指原味鸡和他的附庸 吮指原味鸡 原味鸡肉霸堡 原味鸡焖拌饭 奥利奥味原味鸡汉堡 原味鸡汉堡 原味鸡拿铁 汤咖喱原味鸡
                奥利奥：
                吮指原味鸡味奥利奥 满堂金橘味奥利奥
                原神联动：
                公爵茶歇红茶黑巧味脆脆鲨涂层威化饼干 蹦蹦火花草莓爆米花味脆脆鲨威化饼干
                */

    // 农作物标签页
    public static final RegistryObject<CreativeModeTab> CROPS_TAB = CREATIVE_TABS.register("crops_crops", () ->
            CreativeModeTab.builder()
                    .title(REGISTRATE.addLang("itemGroup", ListMod.rl("crops_crops"), "Crops"))  // 语言键: itemGroup.listmod.crops
                    .icon(() -> new ItemStack(ModBlocks.RED_ONION.asItem()))
                    .displayItems((parameters, output) -> {
                    //output.accept(ModItems.SPRING_BAMBOO_SHOOT.get());     // 春笋   //明日之后蔬菜
                    //output.accept(ModItems.HAIRY_BAMBOO_SHOOT.get());      // 毛笋
                    //output.accept(ModItems.LOTUS_ROOT.get());              // 莲藕
                    //output.accept(ModItems.GLUTINOUS_RICE.get());          // 糯米
                    //output.accept(ModItems.MUNG_BEAN.get());               // 绿豆
                    //output.accept(ModItems.SESAME_SEED.get());             // 芝麻
                    //output.accept(ModItems.RAPESEED.get());                // 油菜
                    //output.accept(ModItems.CHRYSANTHEMUM.get());           // 菊花
                    output.accept(ModItems.HARSH_WINTER_STRAWBERRY.get());       //凛冬草莓
                    output.accept(ModBlocks.HARSH_WINTER_STRAWBERRY.asItem());     //凛冬草莓种子
                    //output.accept(ModItems.PARSNIP.get());                 // 防风草     //蔬菜 星露谷
                    //output.accept(ModItems.SNOW_YAM.get());                // 雪山药
                    //output.accept(ModBlocks.WHITE_RADISH.asItem());            // 白萝卜
                    //output.accept(ModItems.AMARANTH.get());                // 苋菜
                    output.accept(ModItems.RED_CABBAGE.get());               //红叶卷心菜
                    output.accept(ModBlocks.RED_CABBAGES.asItem());         //红叶卷心菜种子
                    //output.accept(ModItems.GOLDEN_ZUCCHINI.get());  //金皮西葫芦
                    //output.accept(ModItems.ARTICHOKE.get());        //洋蓟
                    //output.accept(ModItems.BOK_CHOY.get());         //小白菜
                    //output.accept(ModItems.YAM.get());              //山药
                    //output.accept(ModItems.FROSTED_MELON.get());    //霜瓜
                    //output.accept(ModItems.CABBAGE.get());          //甘蓝菜
                    //output.accept(ModItems.WINTER_ROOT.get());      //冬根
                    //output.accept(ModItems.QI_GUAN.get());          //齐瓜
                    //output.accept(ModItems.WILD_WASABI.get());       //野山葵
                    //output.accept(ModItems.WASABI_ROOT.get());       //山葵根       //蔬菜 星露谷聚宝盆mod
                    //output.accept(ModItems.HOROPPA.get());           //胡罗巴
                    //output.accept(ModItems.MUSTARD.get());           //芥菜
                    //output.accept(ModItems.CHIVES.get());            //细香葱
                    //output.accept(ModItems.OKRA.get());              //秋葵
                    //output.accept(ModItems.THYMUS.get());            //百里香
                    //output.accept(ModItems.CATNIP.get());            //猫薄荷
                    //output.accept(ModItems.BAY_LEAF.get());          //月桂叶
                    //output.accept(ModItems.LENTIL.get());            //扁豆
                    //output.accept(ModItems.FENNEL.get());            //小茴香
                    //output.accept(ModItems.CILANTRO.get());          //香菜
                    //output.accept(ModItems.ROSEMARY.get());          //迷迭香
                    //output.accept(ModItems.DILL.get());              //莳萝
                    //output.accept(ModItems.CELERY.get());            //芹菜
                    //output.accept(ModItems.TARRAGON.get());          //龙蒿
                    //output.accept(ModItems.BEAN_SPROUT.get());       //豆芽
                    //output.accept(ModItems.ALOE.get());              //芦荟
                    //output.accept(ModItems.WORMWOOD.get());          //苦艾
                    //output.accept(ModItems.RAPESEED_FLOWER.get());   //油菜花
                    //output.accept(ModItems.PERILLA_LEAF.get());      //紫苏叶
                    output.accept(ModItems.PEA_POD.get());
                    output.accept(ModBlocks.PEA.asItem());
                    //output.accept(ModItems.RED_BEAN.get());          //赤豆
                    output.accept(ModBlocks.RED_ONION.asItem());           //红洋葱
                    //output.accept(ModItems.WHITE_ONION.get());       //白洋葱
                    output.accept(ModBlocks.WHITE_RADISH.asItem());        //白萝卜
                    output.accept(ModBlocks.GREEN_RADISH.asItem());
                    output.accept(ModBlocks.ICE_CREAM_RADISH.asItem());
                    output.accept(ModItems.AVALANCHE_BEETROOT.get());
                    output.accept(ModBlocks.AVALANCHE_BEETROOT.asItem());
                    output.accept(ModBlocks.BLACK_CARROT.asItem());
                    output.accept(ModBlocks.JAUNE_DU_DOUBS.asItem());
                    output.accept(ModBlocks.RED_CARROT.asItem());
                    output.accept(ModBlocks.WHITE_CARROT.asItem());
                    output.accept(ModBlocks.YELLOW_CARROT.asItem());
                    output.accept(ModBlocks.ADIRONDACK_BLUE.asItem());
                    output.accept(ModBlocks.AMAROSA.asItem());
                    output.accept(ModBlocks.BLACKBERRY_POTATO.asItem());
                    output.accept(ModBlocks.BLUE_BELLE.asItem());
                    output.accept(ModBlocks.PINTO_GOLD.asItem());
                    output.accept(ModBlocks.RED_LA_SODA.asItem());
                    output.accept(ModBlocks.PURPLE_SWEET_POTATO.asItem());
                    //output.accept(ModItems.SPEARMINT.get());            //香花薄荷
                    //output.accept(ModItems.AGAVE.get());                //龙舌兰
                    //output.accept(ModItems.BLUE_AGAVE.get());           //蓝龙舌兰
                    //output.accept(ModItems.SHALLOT.get());              //红葱头（红葱头一般叫红毛葱）
                    //output.accept(ModItems.RED_KIDNEY_BEAN.get());      //红腰豆（有毒）
                    //output.accept(ModItems.NAVY_BEAN.get());            //海军豆
                    //output.accept(ModItems.PURPLE_YAM.get());           //紫山药
                    //output.accept(ModItems.LICORICE_ROOT.get());        //洋甘草根
                    //output.accept(ModItems.HAVANA_CHILI.get());         //哈瓦那辣椒
                    //output.accept(ModItems.ASPARAGUS.get());            //芦笋
                    //output.accept(ModItems.CREAM_PUMPKIN.get());        //奶油南瓜
                    //output.accept(ModItems.QUINOA.get());               //藜麦
                    // output.accept(ModItems.BUCKWHEAT.get());            //荞麦
                    //output.accept(ModItems.SAGE.get());                 //鼠尾草
                    //output.accept(ModItems.GINSENG.get());              //人参
                    //output.accept(ModItems.LAYER_TREE_LEAF.get());      //千层树叶
                    //output.accept(ModItems.CAMPHOR_LEAF.get());         //樟树叶
                    //output.accept(ModItems.EUCALYPTUS_LEAF.get());      //桉树叶
                    output.accept(ModItems.ANCIENT_FRUIT.get());          //上古水果（星露谷水果，反正分不清了就这样吧）
                    output.accept(ModBlocks.ANCIENT_FRUIT.asItem());          //上古水果种子
                    output.accept(ModItems.GEMBERRY.get());               //宝石甜莓
                    output.accept(ModBlocks.GEMBERRY.asItem());            //宝石甜莓种子
                    output.accept(ModItems.CRYSTAL_FRUIT.get());          //水晶果
                    //output.accept(ModItems.LUOHAN_ORANGE.get());          //罗汉橙
                    //output.accept(ModItems.AMERICAN_RASPBERRY.get());     //美洲大树莓
                    //output.accept(ModItems.BREADFRUIT.get());             //面包果
                    //output.accept(ModItems.FRAGRANT_BERRY.get());         //香味浆果
                    //output.accept(ModItems.MUSK_MELON.get());             //香瓜
                    //output.accept(ModItems.GOLDEN_MELON.get());           //金丝甜瓜
                    output.accept(ModItems.NECTARINE.get());              //油桃
                    output.accept(ModItems.PECAN.get());                  //碧根果
                    output.accept(ModItems.YELLOW_PEACH.get());           //黄桃（明日之后 水果 真的很少）
                    //output.accept(ModItems.SEA_BUCKTHORN.get());          //沙棘果
                    //output.accept(ModItems.LONGAN.get());                 //龙眼
                    //output.accept(ModItems.MULBERRY.get());               //桑葚
                    //output.accept(ModItems.WINTER_JUJUBE.get());          //冬枣
                    //output.accept(ModItems.WATERMELON_84.get());          //84西瓜
                    //output.accept(ModItems..get());       //黑美人西瓜
                    //output.accept(ModItems..get());       //宁夏晒砂瓜
                    //output.accept(ModItems..get());       //黄金麒麟瓜 （外部金黄，黄色肉）
                    //output.accept(ModItems..get());       //金色罗黄西瓜 （黄色肉，外部绿黑）
                    //output.accept(ModItems..get());       //圣彩西瓜（外部绿黑，内部橙红色）
                    //output.accept(ModItems..get());       //赤肉甜西瓜（Crimson Sweet）
                    //output.accept(ModItems..get());       //三白瓜 （就是全白的西瓜）
                    //output.accept(ModItems..get());       //新红宝西瓜
                    //output.accept(ModItems..get());       //墨童西瓜
                    //output.accept(ModItems..get());       //日本Densuke黑皮西瓜（伝助スイカ）  英文：Japanese Densuke Black Watermelon
                    //output.accept(ModItems..get());       //打瓜 （籽瓜）
                    //output.accept(ModItems..get());       //石山西瓜
                    //output.accept(ModItems..get());       //Moon & Stars Watermelon
                    //output.accept(ModItems..get());       //非洲野西瓜 Citrullus lanatus var. citroides
                    //output.accept(ModItems..get());       //药西瓜（有毒）
                    //output.accept(ModItems.DURIO_GRAVEOLENS.get());       //红肉榴莲 拉丁学名Durio graveolens
                    //output.accept(ModItems..get());       //龟榴莲   拉丁学名Durio testudinarum
                    //output.accept(ModItems..get());       //古泰榴莲 拉丁学名Durio kutejensis
                    //output.accept(ModItems..get());       //奥氏榴莲 拉丁学名Durio oxleyanus
                    //output.accept(ModItems..get());       //大花榴莲 拉丁学名Durio grandiflorus
                    //output.accept(ModItems..get());       //黑刺榴莲 这玩意不是野生品种了
                    //output.accept(ModItems..get());       //犀牛蕉
                    //output.accept(ModItems..get());       //千指蕉
                    //output.accept(ModItems..get());       //小王子蕉
                    //output.accept(ModItems..get());       //象腿蕉
                    //output.accept(ModItems..get());       //朝天蕉  不是tmd重庆那个朝天椒
                    output.accept(ModItems.RED_DACCA_BANANA_BUNCH.get());       //南洋红香蕉
                    output.accept(ModItems.RED_DACCA_BANANA.get());
                    output.accept(ModItems.BLUE_JAVA_BANANA_BUNCH.get());       //蓝爪哇香蕉 Blue Java   题外话：FUCK JAVA!!!
                    output.accept(ModItems.BLUE_JAVA_BANANA.get());
                    output.accept(ModItems.PLANTAIN_BUNCH.get());
                    output.accept(ModItems.PLANTAIN.get());
                    //output.accept(ModItems..get());       //大麦克香蕉
                    //output.accept(ModItems..get());       //红宝石香蕉
                    //output.accept(ModItems..get());       //巨人香蕉
                    //output.accept(ModItems..get());       //Isla Banana  紫皮偏黑？  Thai Black Banana（泰黑蕉）？
                    //output.accept(ModItems..get());       //菜蕉
                    //output.accept(ModItems..get());       //皇帝蕉
                    //output.accept(ModItems..get());       //费香蕉  应该是学名fe’i banana
                    //output.accept(ModItems..get());       //野蕉（香蕉老祖）
                    //output.accept(ModItems..get());       //小果野蕉（香蕉老祖）
                    output.accept(ModItems.RED_PINEAPPLE.get());       //红菠萝 外皮红色
                    output.accept(ModBlocks.RED_PINEAPPLE.asItem());            //红菠萝苗
                    output.accept(ModItems.TAIWAN_GREEN_PINEAPPLE.get());       //台湾菠萝
                    output.accept(ModBlocks.TAIWAN_GREEN_PINEAPPLE.asItem());   //台湾菠萝苗
                    //output.accept(ModItems..get());       //粉红菠萝 pinkglow 内部粉红
                    output.accept(ModItems.PERFUME_PINEAPPLE.get());       //香水凤梨
                    output.accept(ModBlocks.PERFUME_PINEAPPLE.asItem());        //香水凤梨苗
                    //output.accept(ModItems..get());       //黄金椰子
                    //output.accept(ModItems..get());       //海底椰
                    output.accept(ModItems.NYPA.get());       //水椰
                    //output.accept(ModItems..get());       //糖棕 Borassus flabellifer
                    //output.accept(ModItems..get());       //西谷椰子
                    //output.accept(ModItems..get());       //砂糖椰子 /桄榔
                    //output.accept(ModItems..get());       //椰柿 Quararibea cordata
                    //output.accept(ModItems..get());       //丑橘
                    //output.accept(ModItems..get());       //蜜柑 嗯...群友（（   日语みかん不过我觉得还是拉丁更权威
                    //output.accept(ModItems..get());       //红心柚
                    //output.accept(ModItems..get());       //小青柠
                    //output.accept(ModItems..get());       //手指柠檬/澳洲指橙
                    //output.accept(ModItems..get());       //苦橙 Citrus aurantium
                    //output.accept(ModItems..get());       //木橘 Aegle marmelos
                    //output.accept(ModItems..get());       //象橘 Limonia acidissima
                    output.accept(ModItems.CHOCOLAT_PERSIMMON.get());       //巧克力柿/黑肉柿
                    output.accept(ModItems.BETEL_NUT.get());       //槟榔
                    output.accept(ModItems.ELM_FRUITS.get());   //榆树钱
                    output.accept(ModItems.LOCUST_FLOWERS.get());  //槐花
                    output.accept(ModItems.OSMANTHUS.get());  //桂花
                    output.accept(ModItems.TOON_SPROUTS.get());   //香椿芽
                    //output.accept(ModItems..get());       //黑柿
                    //output.accept(ModItems..get());       //德州小黑柿
                    //output.accept(ModItems..get());       //火晶柿子
                    //output.accept(ModItems..get());       //老鸦柿
                    //output.accept(ModItems..get());       //君迁子
                        // output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //中国南瓜 Cucurbita moschata
                    //output.accept(ModItems..get());       //蓝哈伯德南瓜Blue Hubbard
                    //output.accept(ModItems..get());       //意大利青皮南瓜 Marina di Chioggia
                    //output.accept(ModItems..get());       //大西洋巨人南瓜 Cucurbita maxima, Atlantic Giant
                    //output.accept(ModItems..get());       //西非牡蛎瓜 Cucumeropsis mannii
                    //output.accept(ModItems..get());       //白沙蜜甜瓜（都白）
                    //output.accept(ModItems..get());       //羊角密瓜
                    //output.accept(ModItems..get());       //玲珑密瓜（绿肉）
                    //output.accept(ModItems..get());       //香妃密瓜（黄皮黄肉）
                    //output.accept(ModItems..get());       //白兰瓜（白皮绿肉）
                    //output.accept(ModItems..get());       //伊丽莎白（黄皮白肉）
                    //output.accept(ModItems..get());       //脆宝甜瓜（全绿的甜瓜）
                    //output.accept(ModItems..get());       //江西梨瓜（白皮绿肉的甜瓜）
                    //output.accept(ModItems..get());       //流星甜瓜（白皮白肉甜瓜）
                    //output.accept(ModItems..get());       //博洋9号密瓜
                    //output.accept(ModItems..get());       //面瓜
                    //output.accept(ModItems..get());       //花皮冬瓜
                    //output.accept(ModItems..get());       //菜瓜（烧瓜）
                    //output.accept(ModItems..get());       //冬瓜
                    //output.accept(ModItems..get());       //蛇瓜
                    //output.accept(ModItems..get());       //瓠瓜
                    //output.accept(ModItems..get());       //佛手瓜
                    //output.accept(ModItems..get());       //苦瓜
                    //output.accept(ModItems..get());       //苹果苦瓜
                    //output.accept(ModItems..get());       //丝瓜
                    //output.accept(ModItems..get());       //马泡瓜 学名Cucumis melo var. agrestis
                    //output.accept(ModItems..get());       //拇指西瓜（糙毛马㼎儿）学名Melothria scabra
                    //output.accept(ModItems..get());       //蒙特可可 Theobroma bicolor
                    output.accept(ModItems.WILD_SOYBEAN_POD.get());
                    output.accept(ModBlocks.GLYCINE_SOJA.asItem());
                    output.accept(ModItems.AGLIO_ROSSO_DI_SULMONA.get());
                    output.accept(ModBlocks.AGLIO_ROSSO_DI_SULMONA.asItem());
                    output.accept(ModItems.AGLIO_BIANCO_POLESANO.get());
                    output.accept(ModBlocks.AGLIO_BIANCO_POLESANO.asItem());
                    output.accept(ModItems.ARTICHOKES.get());
                    output.accept(ModBlocks.ARTICHOKES.asItem());               //洋蓟种子
                    output.accept(ModItems.BEEFSTEAK_TOMATO.get());
                    output.accept(ModBlocks.BEEFSTEAK_TOMATO.asItem());         //牛排番茄种子
                    output.accept(ModItems.BUTTERHEAD_LETTUCE.get());
                    output.accept(ModBlocks.BUTTERHEAD_LETTUCE.asItem());       //黄油头生菜种子
                    output.accept(ModItems.GREEN_ZEBRA_TOMATO.get());
                    output.accept(ModBlocks.GREEN_ZEBRA_TOMATO.asItem());
                    output.accept(ModItems.LEMON_BOY_TOMATO.get());
                    output.accept(ModBlocks.LEMON_BOY_TOMATO.asItem());
                    output.accept(ModItems.VALENCIA_TOMATO.get());
                    output.accept(ModBlocks.VALENCIA_TOMATO.asItem());
                    output.accept(ModItems.BLACK_BEAUTY_TOMATO.get());
                    output.accept(ModBlocks.BLACK_BEAUTY_TOMATO.asItem());
                    output.accept(ModItems.WHITE_BEAUTY_TOMATO.get());
                    output.accept(ModBlocks.WHITE_BEAUTY_TOMATO.asItem());
                    output.accept(ModItems.PINK_BERKELEY_TIE_DYE_TOMATO.get());
                    output.accept(ModBlocks.PINK_BERKELEY_TIE_DYE_TOMATO.asItem());
                    output.accept(ModItems.STRIPED_GERMAN_TOMATO.get());
                    output.accept(ModBlocks.STRIPED_GERMAN_TOMATO.asItem());
                    output.accept(ModItems.CAFONA_APRICOT.get());
                    output.accept(ModItems.CETRIOLO_IUNGO.get());
                    output.accept(ModBlocks.CETRIOLO_IUNGO.asItem());          //意大利长黄瓜种子
                    output.accept(ModItems.CEYLON_CINNAMON.get());
                    output.accept(ModItems.CINNAMON_FRUIT.get());
                    output.accept(ModBlocks.CIPOLLA_DI_CERTALDO.asItem());
                    output.accept(ModItems.CORATION_OLIVE.get());
                    output.accept(ModItems.DEKOPON_ORANGE.get());
                    output.accept(ModItems.GENOVESE_BASIL_LEAF.get());
                    output.accept(ModBlocks.GENOVESE_BASIL.asItem());   //热那亚罗勒种子

                    output.accept(ModBlocks.HORSERADISH.asItem());
                    output.accept(ModItems.ITALIAN_LONG_EGGPLANT.get());
                    output.accept(ModBlocks.ITALIAN_LONG_EGGPLANT.asItem());   //意大利长黑茄种子
                    output.accept(ModItems.KENT_MANGO.get());
                    output.accept(ModItems.MAGNUM_HOP.get());
                    output.accept(ModItems.OREGANO_LEAF.get());
                    output.accept(ModBlocks.OREGANO.asItem());   //牛至种子
                    output.accept(ModItems.SWEET_CORN.get());
                    output.accept(ModBlocks.SWEET_CORN.asItem());              //水果玉米种子
                    output.accept(ModBlocks.LONG_GRAIN_RICE.asItem());
                    output.accept(ModItems.LONG_GRAIN_RICE_PANICLE.get());
                    output.accept(ModItems.GROS_MICHEL_BANANA.get());         //大麦克香蕉
                    output.accept(ModItems.DWARF_COCONUT_FRUIT.get());       //矮种椰子果实
                    output.accept(ModItems.GIZA_COTTON.get());
                    output.accept(ModBlocks.GIZA_COTTON.asItem());
                    output.accept(ModItems.NEBBIOLO_GRAPE.get());     //葡萄
                    output.accept(ModItems.FIANO_WHITE_GRAPE.get());     //葡萄
                    output.accept(ModBlocks.EUROPEAN_BLACKBERRY.asItem());       //欧洲黑莓
                    output.accept(ModBlocks.AMERICAN_BLACK_CURRANT.asItem());       //黑醋栗
                    output.accept(ModBlocks.ROVADA_RED_CURRANT.asItem());       //红醋栗
                    output.accept(ModBlocks.VERSAILLES_WHITE_CURRANT.asItem());       //白醋栗
                    output.accept(ModItems.ORIENTAL_STRAWBERRY.get());       //东方草莓
                    output.accept(ModBlocks.ORIENTAL_STRAWBERRY.asItem());         //东方草莓种子
                    output.accept(ModBlocks.LINGONBERRY.asItem());       //越橘
                    output.accept(ModBlocks.HASCHBERG_ELDERBERRY.asItem());       //哈施贝格接骨木莓
                    output.accept(ModBlocks.LARGE_CRANBERRY.asItem());       //大果蔓越莓
                    output.accept(ModBlocks.EUROPEAN_RED_RASPBERRY.asItem());       //欧洲红莓
                    output.accept(ModBlocks.NORTHERN_HIGHBUSH_BLUEBERRY.asItem());       //北高从蓝莓
                    output.accept(ModItems.FINGER_LEMON.get());
                    output.accept(ModItems.SMALL_LIME.get());
                    output.accept(ModItems.GUIWEI_LITCHI.get());
                    output.accept(ModItems.LITCHI_KING.get());
                    output.accept(ModBlocks.BLACK_BEAUTY_MELON.get());
                    output.accept(ModBlocks.BLACK_BEAUTY_MELON_STEM.asItem());  //黑皮西瓜种子
                    output.accept(ModBlocks.GEM_MELON.get());
                    output.accept(ModBlocks.GEM_MELON_STEM.asItem());           //宝石甜瓜种子
                    output.accept(ModBlocks.FROST_MELON.get());
                    output.accept(ModBlocks.FROST_MELON_STEM.asItem());         //霜瓜种子
                    output.accept(ModBlocks.QI_MELON.get());
                    output.accept(ModBlocks.QI_MELON_STEM.asItem());            //齐瓜种子
                        // output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //
                    //output.accept(ModItems..get());       //

                    output.accept(ModItems.STRAW_MUSHROOM.get());
                    //output.accept(ModItems.香菇.get());
                    output.accept(ModItems.SEA_MUSHROOM.get());
                    output.accept(ModItems.CAVE_MUSHROOM.get());
                    //白松露

                    //output.accept(ModItems.紫蘑菇.get());
                    //output.accept(ModItems.熔岩蘑菇.get());
                    //output.accept(ModItems.鸡油菌.get());
                    //output.accept(ModItems.鸡冠菌.get())；
                    /*
                    Armillaria mellea（蜜环菌）
                    Leccinum scabrum，中文常称为“桦褐牛肝菌”
                    Russula vesca（中文常译作“肉色红菇”或“裸齿红菇”）
                    Suillus luteus（中文常称“黄油蘑”或“黏盖牛肝菌”）
                    Lactarius torminosus 是一种乳菇属（Lactarius）的蘑菇，常被称为“绒毛乳菇”或“羊毛乳菇”
                    Lactarius resimus 乳白乳菇
                    Tricholoma terreum，中文常称为灰骑士菇或灰色骑士菇
                    Lactarius deterrimus（中文常译为“云杉乳菇”）
                    Sparassis crispa，中文常称“皱褶花菜菌”或“松茸花菜菌”
                    Craterellus cornucopioides，中文常称为“黑喇叭菌”或“丰收之角”
                    Amanita caesarea（中文常译作“凯撒鹅膏”或“凯撒菌”）
                    Marasmius oreades（中文常译作“仙环伞”或“草地小皮伞”）
                    Clitocybe nebularis（中文常译作“云灰漏斗伞”或“云状漏斗菌”
                    Wood blewit  别名：紫菇、蓝脚菌、Blewit
                    Pied de mouton（学名 Hydnum repandum），中文常译作“刺蘑”或“羊肚菌蘑”
                    St. George's mushroom 圣乔治蘑菇（Calocybe gambosa）是一种可食用的春季真菌，属于白蘑科 几乎不存在亚洲市场
                    Parasol mushroom 伞菌（学名 Macrolepiota procera）是一种大型可食用蘑菇或者应该被称为巨伞菌
                    Craterellus tubaeformis（中文常称“黄褐刺蘑”或“喇叭菌”）
                    Lactarius deliciosus 是一种属于乳菇属（Lactarius）的可食用真菌，常被称为“松乳菇”或“红乳牛肝菌”
                    Suillus spp. 指的是牛肝菌科的一属真菌，常被称为“滑菇”或“油头菇”
                    Leccinum scabrum 桦树林牛肝菌
                    
                    

                    美洲：
                    “Chicken of the woods”（中文常称“硫磺菌”或“硫磺多孔菌”）
                    舞茸（Hen of the Woods / Maitake）
                    Agaricus blazei是一种原产于巴西东南部山区的伞菌类真菌，隶属蘑菇科。因据称具有保健与药理作用，被称为“巴西蘑菇”或“姬松茸”
                    Pleurotus djamor（中文名：粉牡蛎菇、火烈鸟菇）

                    非洲：
                    Afroboletus 是一个非洲产的牛肝菌属真菌，隶属于牛肝菌科 非洲牛肝菌


                    云南：
                    鸡枞菌
                    松茸
                    牛肝菌
                    见手青
                    干巴菌
                    青头菌

                    东北：
                    榛蘑
                    褐牛肝菌

                    全球通用商业种
                    平菇
                    杏鲍菇
                    金针菇
                    白蘑菇
                    黑木耳

                    商业种增长中：
                    猴头菇
                    茶树菇
                    蟹味菇
                    竹荪
                    */

                    output.accept(ModItems.STRAW_MUSHROOM_COLONY.get());
                    output.accept(ModItems.SEA_MUSHROOM_COLONY.get());
                    output.accept(ModItems.CAVE_MUSHROOM_COLONY.get());
                    //output.accept(ModItems..get());       //不明GTFO种子
                    //output.accept(ModItems..get()); 
                    })
                    .build()
    );


    // 杂项
    public static final RegistryObject<CreativeModeTab> MANMADETAB = CREATIVE_TABS.register("other", () ->
            CreativeModeTab.builder()
                    .title(REGISTRATE.addLang("itemGroup", ListMod.rl("other"), "other"))  // 语言键: itemGroup.listmod.crops
                    .icon(() -> new ItemStack(ModBlocks.RED_ONION.asItem()))
                    .displayItems((parameters, output) -> {
                        //output.accept(ModItems..get());       //粗制花瓣饲料
                        //output.accept(ModItems..get());       //粗制瓜藤饲料
                        //output.accept(ModItems..get());       //粗制茄叶饲料
                        output.accept(ModItems.PURE_PUMKIN_FEED.get());       //纯净南瓜饲料
                        //output.accept(ModItems..get());       //纯净萝卜饲料
                        output.accept(ModItems.PURE_TOMATO_FEED.get());       //纯净番茄饲料
                        output.accept(ModItems.ADVANCED_PURE_MELON_MELON_FEED.get());       //高级瓜瓜纯净饲料
                        //output.accept(ModItems..get());       //高级84西瓜纯净饲料
                        output.accept(ModItems.ADVANCED_PURE_PEACH_FEED.get());       //高级桃桃纯净饲料
                        output.accept(ModItems.ADVANCED_PURE_FRUIT_FEED.get());       //高级水果纯净饲料
                        //output.accept(ModItems..get());       //高级蔬菜纯净饲料
                        //output.accept(ModItems..get());       //粗制腐肉饲料
                        output.accept(ModItems.PURE_BEEF_FEED.get());       //纯净牛肉饲料
                        output.accept(ModItems.PURE_PORKCHOP_FEED.get());       //纯净猪肉饲料
                        output.accept(ModItems.ADVANCED_PURE_MEAT_FEED.get());       //高级肉类饲料
                        output.accept(ModItems.PETRI_DISH.get());
                        output.accept(ModItems.PENICILLIUM_ROQUEFORTI_PETRI_DISH.get());
                        output.accept(ModItems.BACILLUS_SUBTILIS_PETRI_DISH.get());
                        output.accept(ModItems.LACTOBACILLUS_PENTOSIS_PETRI_DISH.get());
                        output.accept(ModItems.PHYCOMYCES_BLAKESLEEANUS_PETRI_DISH.get());
                        output.accept(ModItems.BREVIBACTERIUM_PETRI_DISH.get());
                        output.accept(ModItems.BIFIDOBACTERIUM_PETRI_DISH.get());
                        output.accept(ModItems.ESCHERICHIA_PETRI_DISH.get());
                        output.accept(ModItems.STREPTOCOCCUS_PYOGENES_PETRI_DISH.get());
                        output.accept(ModItems.CUPRIAVIDUS_PETRI_DISH.get());
                        output.accept(ModItems.SHEWANELLA_PETRI_DISH.get());
                        output.accept(ModItems.CLOSTRIDIUM_PASTEURINUM_PETRI_DISH.get());
                        //output.accept(ModItems..get());
                        output.accept(ModItems.PEARL_DUST.get());
                        output.accept(ModItems.WOODEN_SAND_FIXATION_GRID.get());       //木制固沙方格
                        output.accept(ModItems.WINE_VIAL.get());
                        output.accept(ModItems.WINE_BOTTLE.get());
                        output.accept(ModItems.EMPTY_CORNucOPIA.get());
                        output.accept(ModItems.PAN.get());
                        output.accept(ModItems.CAN.get()); 
                        output.accept(ModItems.EMPTY_CAN.get()); 
                        output.accept(ModItems.METAL_SKEWER.get()); 
                        output.accept(ModItems.EMPTY_COPPER_MOLD.get()); 
                        output.accept(ModItems.DITALINI_MOLD.get()); 
                        output.accept(ModItems.LASAGNA_MOLD.get()); 
                        output.accept(ModItems.PASTA_MOLD.get()); 
                        output.accept(ModItems.RIGATONI_MOLD.get()); 
                        output.accept(ModItems.SPAGHETTI_MOLD.get()); 
                        output.accept(ModItems.TAGLIATELLE_MOLD.get()); 
                        //output.accept(ModItems..get()); 
                        //output.accept(ModItems..get());
                        output.accept(ModItems.SYALS_BAG.get()); 
                        output.accept(ModItems.CHIPS_BAG.get());
                        output.accept(ModItems.CERAMIC_CLAY.get());
                        output.accept(ModItems.EARTH_BRICK.get());
                        output.accept(ModItems.MUD_BRICK.get());
                        output.accept(ModItems.UNFIRED_BOWL.get());
                        output.accept(ModItems.UNFIRED_PLATE.get());
                        output.accept(ModItems.PORCELAIN_BOWL.get());
                        output.accept(ModItems.PORCELAIN_PLATE.get());
                        output.accept(ModItems.TUNGSTEN_STEEL.get()); 
                        output.accept(ModItems.ALUMINUM_FOIL.get()); 
                        output.accept(ModItems.TREE_SAP.get());
                        output.accept(ModItems.RAW_LACQUER_BUCKET.get());
                        output.accept(ModItems.URUSHI_BUCKET.get());
                        output.accept(ModItems.AZURE_NEODYMIUM_KNIFE.get());      
                        output.accept(ModItems.SCARLET_NEODYMIUM_KNIFE.get());      
                        output.accept(ModItems.CLEAVER_OF_HEAVY_BONE.get());      
                        output.accept(ModBlocks.CURING_SAND.get());
                        output.accept(ModBlocks.CURING_RED_SAND.get());
                        output.accept(ModBlocks.CURING_GRAVEL.get());
                        output.accept(ModBlocks.RED_GRANITE.get());
                        output.accept(ModBlocks.BLACK_GRANITE.get());
                        output.accept(ModBlocks.QUARTZITE.get());
                        output.accept(ModBlocks.KIMBERLITE.get());
                        output.accept(ModBlocks.BLUESCHIST.get());
                        output.accept(ModBlocks.GREENSCHIST.get());
                        output.accept(ModBlocks.KOMATIITE.get());
                        output.accept(ModBlocks.SLATE.get());
                        output.accept(ModBlocks.SHALE.get());
                        //output.accept(ModItems..get());       //
                        output.accept(ModBlocks.BURROWED_SAND.get());
                        output.accept(ModBlocks.BURROWED_GRAVEL.get());
                        output.accept(ModBlocks.BURROWED_CLAY.get());
                        output.accept(ModBlocks.BURROWED_DIRT.get());
                        output.accept(ModBlocks.BURROWED_MUD.get());
                        output.accept(ModBlocks.WATERMELON_BLOCK_SIDE.get());
                        output.accept(ModBlocks.WATERMELON_BLOCK_CORNER.get());
                        output.accept(ModBlocks.WATERMELON_FLESH_BLOCK.get());
                        output.accept(ModBlocks.BURROWED_LUSH_CAVES_CLAY.get());
                        output.accept(ModBlocks.BURROWED_RIVER_SAND.get());
                        output.accept(ModBlocks.BURROWED_RIVER_GRAVEL.get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModItems..get()); 
                        //output.accept(ModItems..get()); 

                        output.accept(ModBlocks.PECAN_BAG.get());
                        output.accept(ModBlocks.ALLIUM_CRATE.get());       //囤积
                        output.accept(ModBlocks.AZURE_BLUET_CRATE.get());
                        output.accept(ModBlocks.BAKED_POTATO_CRATE.get());
                        output.accept(ModBlocks.BEEF_CRATE.get());
                        output.accept(ModBlocks.BEETROOT_CRATE.get());
                        output.accept(ModBlocks.BEETROOT_SEEDS_BAG.get());
                        output.accept(ModBlocks.BLACK_DYE_BUCKET.get());
                        output.accept(ModBlocks.BLAZE_POWDER_BAG.get());
                        output.accept(ModBlocks.BLAZE_ROD_BUNDLE.get());
                        output.accept(ModBlocks.BLUE_DYE_BUCKET.get());
                        output.accept(ModBlocks.BULE_ORCHID_CRATE.get());
                        output.accept(ModBlocks.BONE_PILE.get());
                        output.accept(ModBlocks.BOOK_PILE.get());
                        output.accept(ModBlocks.BOTTLE_RACK.get());
                        output.accept(ModBlocks.BREAD_CRATE.get());
                        output.accept(ModBlocks.BROWM_DYE_BUCKET.get());
                        output.accept(ModBlocks.CACTUS_BUNDLE.get());
                        output.accept(ModBlocks.CARROT_CRATE.get());
                        output.accept(ModBlocks.CHICKEN_CRATE.get());
                        output.accept(ModBlocks.CHORUS_FRUIT_CRATE.get());
                        output.accept(ModBlocks.COCOA_BEANS_BAG.get());
                        output.accept(ModBlocks.COD_BARREL.get());
                        output.accept(ModBlocks.COOKED_BEEF_CRATE.get());
                        output.accept(ModBlocks.COOKED_CHICKEN_CRATE.get());
                        output.accept(ModBlocks.COOKED_COD_BARREL.get());
                        output.accept(ModBlocks.COOKED_MUTTON_CRATE.get());
                        output.accept(ModBlocks.COOKED_RABBIT_CRATE.get());
                        output.accept(ModBlocks.COOKED_SALMON_BARREL.get());
                        output.accept(ModBlocks.COOKIE_CRATE.get());
                        output.accept(ModBlocks.CORNFLOWER_CRATE.get());
                        output.accept(ModBlocks.CRIMSON_FUNGUS_CRATE.get());
                        output.accept(ModBlocks.CYAN_DYE_BUCKET.get());
                        output.accept(ModBlocks.DANDELION_CRATE.get());
                        output.accept(ModBlocks.LILY_CRATE.get());
                        output.accept(ModBlocks.OXEYE_DAISY_CRATE.get());
                        output.accept(ModBlocks.POPPY_CRATE.get());
                        output.accept(ModBlocks.ORANGE_TULIP_CRATE.get());
                        output.accept(ModBlocks.PINK_TULIP_CRATE.get());
                        output.accept(ModBlocks.RED_TULIP_CRATE.get());
                        output.accept(ModBlocks.WHITE_TULIP_CRATE.get());
                        output.accept(ModBlocks.TORCHFLOWER_CRATE.get());
                        output.accept(ModBlocks.GOLDEN_APPLE_CRATE.get());
                        output.accept(ModBlocks.POISONOUS_POTATO_CRATE.get());
                        output.accept(ModBlocks.RED_MUSHROOM_CRATE.get());
                        output.accept(ModBlocks.GOLDEN_CARROT_CRATE.get());
                        output.accept(ModBlocks.SWEET_BERRIES_CRATE.get());
                        output.accept(ModBlocks.GLOW_BERRIES_CRATE.get());
                        output.accept(ModBlocks.MUTTON_CRATE.get());
                        output.accept(ModBlocks.RABBIT_CRATE.get());
                        output.accept(ModBlocks.RABBIT_FOOT_CRATE.get());
                        output.accept(ModBlocks.PORKCHOP_CRATE.get());
                        output.accept(ModBlocks.ENDER_EYE_CRATE.get());
                        output.accept(ModBlocks.ENDER_PEARL_CRATE.get());
                        output.accept(ModBlocks.ROTTEN_FLESH_CRATE.get());
                        output.accept(ModBlocks.SPIDER_EYE_CRATE.get());
                        output.accept(ModBlocks.FERMENTED_SPIDER_EYE_CRATE.get());
                        output.accept(ModBlocks.WARPED_FUNGUS_CRATE.get());
                        output.accept(ModBlocks.NETHER_WART_CRATE.get());
                        output.accept(ModBlocks.WITHER_ROSE_CRATE.get());
                        output.accept(ModBlocks.POPPED_CHORUS_FRUIT_CRATE.get());
                        output.accept(ModBlocks.SALMON_BARREL.get());
                        output.accept(ModBlocks.INK_SAC_BARREL.get());
                        output.accept(ModBlocks.GLOW_INK_SAC_BARREL.get());
                        output.accept(ModBlocks.PUFFERFISH_BARREL.get());
                        output.accept(ModBlocks.TROPICAL_FISH_BARREL.get());
                        output.accept(ModBlocks.WHITE_DYE_BUCKET.get());
                        output.accept(ModBlocks.ORANGE_DYE_BUCKET.get());
                        output.accept(ModBlocks.MAGENTA_DYE_BUCKET.get());
                        output.accept(ModBlocks.LIGHT_BLUE_DYE_BUCKET.get());
                        output.accept(ModBlocks.YELLOW_DYE_BUCKET.get());
                        output.accept(ModBlocks.LIME_DYE_BUCKET.get());
                        output.accept(ModBlocks.PINK_DYE_BUCKET.get());
                        output.accept(ModBlocks.GRAY_DYE_BUCKET.get());
                        output.accept(ModBlocks.LIGHT_GRAY_DYE_BUCKET.get());
                        output.accept(ModBlocks.PURPLE_DYE_BUCKET.get());
                        output.accept(ModBlocks.GREEN_DYE_BUCKET.get());
                        output.accept(ModBlocks.RED_DYE_BUCKET.get());
                        output.accept(ModBlocks.EGG_RACK.get());
                        output.accept(ModBlocks.TURTLE_EGG_RACK.get());
                        output.accept(ModBlocks.SUGAR_BAG.get());
                        output.accept(ModBlocks.GUNPOWDER_BAG.get());
                        output.accept(ModBlocks.FEATHER_BAG.get());
                        output.accept(ModBlocks.WHEAT_SEEDS_BAG.get());
                        output.accept(ModBlocks.MELON_SEEDS_BAG.get());
                        output.accept(ModBlocks.PUMPKIN_SEEDS_BAG.get());
                        output.accept(ModBlocks.TORCHFLOWER_SEEDS_BAG.get());
                        output.accept(ModBlocks.FLINT_BLOCK.get());
                        output.accept(ModBlocks.NETHER_STAR_BLOCK.get());
                        output.accept(ModBlocks.LEATHER_BLOCK.get());
                        output.accept(ModBlocks.SUGARCANE_BUNDLE.get());
                        output.accept(ModBlocks.STICK_BUNDLE.get());
                        output.accept(ModBlocks.GLISTERING_MELON.get());
                        output.accept(ModBlocks.SPOOL.get());
                        output.accept(ModBlocks.PAPER_STACK.get());
                        output.accept(ModBlocks.SCUTE_BLOCK.get());
                        output.accept(ModBlocks.PHANTOM_MEMBRANE_BLOCK.get());
                        output.accept(ModBlocks.MAGMA_CREAM_BLOCK.get());
                        output.accept(ModBlocks.NAUTILUS_BLOCK.get());
                        for (ModOres.Gem gem : ModOres.gems()) {
                            for (ModOres.Grade grade : ModOres.Grade.values()) output.accept(gem.item(grade));
                        }
                        ModOres.gemOres().forEach(ore -> output.accept(ore.get()));
                        ModOres.displayItems(output);
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());
                        //output.accept(ModBlocks..get());


                    })
                    .build()
    );


    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }
}
