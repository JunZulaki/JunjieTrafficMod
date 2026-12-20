
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package mcscjunjie.junzulaki.trafficmod.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import mcscjunjie.junzulaki.trafficmod.JunjietrafficmodMod;

public class JunjietrafficmodModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, JunjietrafficmodMod.MODID);
	public static final RegistryObject<CreativeModeTab> TAB_PILLAR = REGISTRY.register("tab_pillar",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.junjietrafficmod.tab_pillar")).icon(() -> new ItemStack(JunjietrafficmodModBlocks.BASSWHITE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(JunjietrafficmodModBlocks.BASSBLUE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.BASSWHITE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.PILLARBLUE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.PILLARWHITE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.PILLAR_CROSS_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.PILLAR_SIDE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_PILLAR_BASE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_PILLAR_HIGH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_PILLAR_TOP.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.PILLAR_CROSS_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.PILLAR_CROSS_T.get().asItem());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> TAB_HOR_2_SIGN = REGISTRY.register("tab_hor_2_sign",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.junjietrafficmod.tab_hor_2_sign")).icon(() -> new ItemStack(JunjietrafficmodModBlocks.INTERCHANGE_2KM.get())).displayItems((parameters, tabData) -> {
				tabData.accept(JunjietrafficmodModBlocks.HORDRIVETIREDLY.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HORREAREND.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HORKEEPSPACE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.INTERCHANGE_2KM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.INTERCHANGE_1KM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CARMODELLIMITPART_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CARMODELLIMITPART_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CARMODELLIMIT_ADDON.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.INTERCHANGE_A_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.INTERCHANGE_A_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.INTERCHANGE_B_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.INTERCHANGE_B_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPLACEREPORT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HOR_EXITNUMBER_0.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HOR_EXITNUMBER_A.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HOR_EXITNUMBER_B.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HOR_12.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RAHFM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.DIAOTOUAHEAD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPBS_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPBS_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPBS_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RBIXIAN_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RBIXIAN_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RBIXIANNOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RLS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RLSAHEAD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RLSR.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RCROSSWIND.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RXJFM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RMWATER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RTOLLG.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RTOLLS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RTOLLGADD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RTOLLSADD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RLONGDOWNBEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RLONGDOWNFINISH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RLONGUPBEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RLONGUPFINISH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RNOPARKSLOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RNOPARKVILLAGE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RNOTURNLEFT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RNOTURNRIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RACCIDENT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RGREENLINE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_5.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_6.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_7.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWE_8.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_5.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_6.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_7.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWR_8.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWT_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWT_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HO_RPREVIEWT_3.get().asItem());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> TAB_T_LIGHT = REGISTRY.register("tab_t_light",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.junjietrafficmod.tab_t_light")).icon(() -> new ItemStack(JunjietrafficmodModBlocks.TLIGHT_L_2.get())).displayItems((parameters, tabData) -> {
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_5.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_6.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_R.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_L_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_L_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TLIGHT_L_3.get().asItem());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> TAB_DELETE = REGISTRY.register("tab_delete",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.junjietrafficmod.tab_delete")).icon(() -> new ItemStack(Blocks.BARRIER)).displayItems((parameters, tabData) -> {
				tabData.accept(JunjietrafficmodModBlocks.EXITG.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXITS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXITXY.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXITR.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXITN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_3KM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_2KM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_1KM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_500M.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXITNOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ETOLLGATE_500M.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ETOLLGATE_0M.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EEXITNUMBER.get().asItem());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> TAB_PILLAR_SIGN = REGISTRY.register("tab_pillar_sign",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.junjietrafficmod.tab_pillar_sign")).icon(() -> new ItemStack(JunjietrafficmodModBlocks.BAD_WEATHER.get())).displayItems((parameters, tabData) -> {
				tabData.accept(JunjietrafficmodModBlocks.SIDEDRIVETIREDLY.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SIDEREAREND.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SIDEKEEPSPACE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_SIDE_G.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_SIDE_S.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_SIDE_XY.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ENTRANCE_E_1_G.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ENTRANCE_E_1_S.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ENTRANCE_E_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ENTRANCE_E_3500M.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ENTRANCE_E_3R.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ENTRANCE_E_3L.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.FWQ_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.FWQ_21.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.FWQ_22.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.LEFT_ARROW_SIDE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.RIGHT_ARROW_SIDE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STRAIGHT_ARROW_SIDE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ECROSS_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ECROSS_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ECROSS_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ECROSS_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ENOPHONE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EWEIGHINGSTATION.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EBARRIER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ETUNNEL.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.WATER_PROTECT_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.WATER_PROTECT_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.WATER_PROTECT_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.WATER_PROTECT_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TRUCKRIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.BAD_WEATHER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.LAND_SLIDE_AREA.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.BRIDGE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXITREPORT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.NEXTEXIT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXPWY_EXIT_STRAIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXPWY_EXIT_RIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_EXIT_STRAIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_EXIT_RIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_231.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_232.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_233.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_234.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_235.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_236.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_237.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_238.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_231.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_232.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_233.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_234.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_235.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_236.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_237.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_238.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SIDE_EXITNUMBER_0.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SIDE_EXITNUMBER_A.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SIDE_EXITNUMBER_B.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EAHFM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SIDE_12.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EPBS_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EPBS_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EPBS_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EBIXIAN_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EBIXIAN_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EBIXIANNOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ELS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ELSAHEAD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ELSREMAINING.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ECROSSWIND.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EXJFM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EMWATER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EOPENTD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EOPENTL.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EOPENTR.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EOPEXIT_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EOPEXIT_200.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EOPEXITL.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EOPEXITR.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.OVERLOADINGROAD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ETOLLG.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ETOLLS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ETOLLGADD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ETOLLSADD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ELONGDOWNBEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ELONGDOWNFINISH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ELONGUPBEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ELONGUPFINISH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ENOPARKSLOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ENOPARKVILLAGE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ENOTURNLEFT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_ENOTURNRIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EACCIDENT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SID_EGREENLINE.get().asItem());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> TAB_HOR_1_SIGN = REGISTRY.register("tab_hor_1_sign",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.junjietrafficmod.tab_hor_1_sign")).icon(() -> new ItemStack(JunjietrafficmodModBlocks.EXPWY_G.get())).displayItems((parameters, tabData) -> {
				tabData.accept(JunjietrafficmodModBlocks.HORKEEP_0.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HORKEEP_15.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.HORKEEP_30.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_G.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_S.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.ROAD_XY.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXPWY_G.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXPWY_S.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MILEAGE_R.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MILEAGE_RG.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MILEAGE_RS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MILEAGE_RXY.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MILEAGE_RN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.LEFT_ARROW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.RIGHT_ARROW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STRAIGHT_ARROW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SEATBELT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STRICT_ROAD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_5.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_6.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_7.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_8.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_9.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_10.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_11.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_12.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_13.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.TIP_14.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GUO_3NOOUT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CALLPHONE_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CALLPHONE_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STRICT_ROAD_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.SERVICE_AREA_ENTRANCE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NUMBER_SHOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.AH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.DIRECTION_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.DIRECTION_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.DIRECTION_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MINIEXITL_100.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MINIEXITL_200.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MINIEXITL_300.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MINIEXITR_100.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MINIEXITR_200.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.MINIEXITR_300.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CESUAHEAD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CESUBEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CESUFINISH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CESULENGTH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.DIAOTOUNOW.get().asItem());
			})

					.build());
	public static final RegistryObject<CreativeModeTab> TAB_GANTRY_SIGN = REGISTRY.register("tab_gantry_sign",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.junjietrafficmod.tab_gantry_sign")).icon(() -> new ItemStack(JunjietrafficmodModBlocks.LIMIT_CAR.get())).displayItems((parameters, tabData) -> {
				tabData.accept(JunjietrafficmodModBlocks.LIMIT_CAR.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.LIMIT_TRUCK.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.LIMIT_EMERGENCY.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_PILE_NUMBER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_EXPWY_GNUMBER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_EXPWY_SNUMBER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_EXPWY_BEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_EXPWY_END.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_8.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_3.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_4.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_5.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_6.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.CROSS_7.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_G_INTER_STRAIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_G_INTER_RIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_G_INTER_LEFT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_S_INTER_STRAIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_S_INTER_RIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_S_INTER_LEFT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_231.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_232.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_233.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_234.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_235.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_236.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_237.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_GANTRY_238.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_231.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_232.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_233.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_234.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_235.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_236.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_237.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.EXIT_NOW_GANTRY_238.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_EXITNUMBER_0.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_EXITNUMBER_A.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_EXITNUMBER_B.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YPBS_2.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YPBS_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YPBS_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YBIXIAN_1.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YBIXIAN_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YBIXIANNOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTRY_LONGSTRAIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YLSAHEAD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YLSREMAINING.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YCROSSWIND.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YXJFM.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YMWATER.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YOPENTD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YOPENTL.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YOPENTR.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YOPEXIT_500.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YOPEXIT_200.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YOPEXITL.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YOPEXITR.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STARTLIMITEG.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STARTLIMITES.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STARTLIMITRG.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.STARTLIMITRS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YTOLLG.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YTOLLS.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YTOLLGADD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YTOLLSADD.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YLONGDOWNBEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YLONGDOWNFINISH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YLONGUPBEGIN.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YLONGUPFINISH.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YNOPARKSLOW.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YNOPARKVILLAGE.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YNOTURNLEFT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YNOTURNRIGHT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YACCIDENT.get().asItem());
				tabData.accept(JunjietrafficmodModBlocks.GANTR_YGREENLINE.get().asItem());
			})

					.build());
}
