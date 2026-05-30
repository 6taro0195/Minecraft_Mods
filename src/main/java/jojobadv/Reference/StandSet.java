package jojobadv.Reference;

import net.minecraft.item.ItemStack;

public class StandSet {

	public static int StandType(ItemStack item) {

		if(item.getItemDamage() > 1) {
			return item.getItemDamage() - 2;
		}
		return 0;
	}

	public static String getEntityToSpawnName(int type) {
		switch(type) {

		case Statics.Stand.SampleStand:
			return "jojobadv.SampleStand";

		case Statics.Stand.Starplatinum:
			return "jojobadv.Starplatinum";

		default: return null;
		}
	}
}
