package com.vorquel.similsaxtranstructors;

import com.lothrazar.library.render.RenderBlockOverlay;
import com.vorquel.similsaxtranstructors.item.ItemSimilsax;
import com.vorquel.similsaxtranstructors.registry.ConfigHandlerST;
import com.vorquel.similsaxtranstructors.registry.SimilsaxRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(SimilsaxTranstructors.MODID)
public class SimilsaxTranstructors {

  public static final String MODID = "similsaxtranstructors";

  public SimilsaxTranstructors(IEventBus eventBus, ModContainer container) {
    new ConfigHandlerST(container);
    SimilsaxRegistry.ITEMS.register(eventBus);
    eventBus.addListener(this::addTabContents);
    if (FMLEnvironment.getDist() == Dist.CLIENT) {
      //FLib's confirmed-working 26.1 build (0.2.7/8426319) doesn't have setAlpha(float) yet - that
      //was added in a later FLib build (0.2.8/8462848) whose RenderBlockOverlay constructor still
      //uses the pre-26.1 ResourceLocation type and won't compile here.
      NeoForge.EVENT_BUS.register(new RenderBlockOverlay(MODID + ":overlay_renderer", Identifier.fromNamespaceAndPath(MODID, "textures/overlay.png"), ItemSimilsax.class));
    }
  }

  private void addTabContents(final BuildCreativeModeTabContentsEvent event) {
    if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
      event.accept(SimilsaxRegistry.BASIC.get());
      event.accept(SimilsaxRegistry.ADVANCED.get());
    }
  }
}
