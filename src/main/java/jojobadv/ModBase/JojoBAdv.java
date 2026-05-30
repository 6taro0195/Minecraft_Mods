package jojobadv.ModBase;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;
import jojobadv.Entities.JojoEntities;
import jojobadv.Event.EventAttackEntity;
import jojobadv.Event.EventTick;
import jojobadv.Items.JojoItems;
import jojobadv.Key.EventKeyInput;
import jojobadv.Key.EventKeyPressed;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.common.MinecraftForge;

@Mod(modid = "jojobadv", name = "JojoMod", version = "1.0.0")
public class JojoBAdv {

	@Mod.Instance("jojobadv")
	public static JojoBAdv instance;
	@SidedProxy(clientSide="jojobadv.ModBase.ClientProxy",serverSide = "jojobadv.ModBase.CommonProxy")
	public static CommonProxy proxy;
	public static SimpleNetworkWrapper K;
	public static CreativeTabs tabJojoBAdvMain;

	@Mod.EventHandler
	public void perInit(FMLPreInitializationEvent event) {

		//Itemのインスタンスを生成し、代入する
		//クリエイティブタブの登録
		tabJojoBAdvMain = new CreativeTabs("tabJojoBAdv")
	    {
			public Item getTabIconItem() { return JojoItems.ItemStandArrow; }
		};

		//キーの登録
		proxy.registerClientInfo();
		
		//イベントの登録
		FMLCommonHandler.instance().bus().register(new EventKeyInput());
		FMLCommonHandler.instance().bus().register(new EventTick());

		//パケットの登録
		K = NetworkRegistry.INSTANCE.newSimpleChannel("JojoBAdvKey");
		K.registerMessage(EventKeyPressed.EventKeyPressedHandler.class, EventKeyPressed.class, 0, Side.SERVER);

		//アイテムのregisterの登録
		JojoItems.registerItems();

		//Entityの登録
		JojoEntities.registryMob();

		//EntityのRenderを登録する
		proxy.render();

		proxy.thePlayer();
	}

	@Mod.EventHandler
	 public void Init(FMLInitializationEvent event) {

		MinecraftForge.EVENT_BUS.register(new EventHandlerJojoMod());
		MinecraftForge.EVENT_BUS.register(new EventAttackEntity());

	 }

}

