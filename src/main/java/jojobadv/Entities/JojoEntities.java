package jojobadv.Entities;

import cpw.mods.fml.common.registry.EntityRegistry;
import jojobadv.Entities.Punch.EntityStarplatinum_punchL;
import jojobadv.Entities.Punch.EntityStarplatinum_punchR;
import jojobadv.Entities.Stand.EntityStarplatinum;
import jojobadv.Entities.Testmob.EntitySampleStand;
import jojobadv.Entities.Testmob.EntityTest;
import jojobadv.Entities.Testmob.EntityTimer;
import jojobadv.ModBase.JojoBAdv;


public class JojoEntities {

	private static int modEntityID = 4000;

	public static void createregistry(Class entity, String name, int id) {
		EntityRegistry.registerModEntity(entity, name, modEntityID + id, JojoBAdv.instance, 250, 3, true);
	}

	public static void registryMob() {
		createregistry(EntitySampleStand.class, "SampleStand", 0);
		createregistry(EntityStarplatinum.class, "Starplatinum", 1);
		createregistry(EntityStarplatinum_punchL.class, "Starplatinum_punchL", 101);
		createregistry(EntityStarplatinum_punchR.class, "Starplatinum_punchR", 102);
		createregistry(EntityTimeStop.class, "TimeStop", 7000);
		createregistry(EntityTimer.class, "EntityTimer", 7001);

		createregistry(EntityTest.class, "EntityTest", 1006);
	}
}
