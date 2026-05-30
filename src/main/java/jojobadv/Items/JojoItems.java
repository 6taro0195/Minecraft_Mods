package jojobadv.Items;

import cpw.mods.fml.common.registry.GameRegistry;

public class JojoItems {

	//追加するアイテムの宣言
	public static final ItemStandArrow ItemStandArrow = new ItemStandArrow();

	public static final ItemTimer ItemTimer = new ItemTimer();
	public static final ItemAnitestEgg ItemAnitestEgg = new ItemAnitestEgg();

	//GameRegistryへの登録
	public static void registerItems() {
		GameRegistry.registerItem(ItemStandArrow, "ItemStandArrow");
		GameRegistry.registerItem(ItemTimer, "ItemTimer");
		GameRegistry.registerItem(ItemAnitestEgg, "ItemAnitestEgg");
	}
}
