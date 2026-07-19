package com.vorquel.similsaxtranstructors.registry;

import com.vorquel.similsaxtranstructors.SimilsaxTranstructors;
import com.vorquel.similsaxtranstructors.item.ItemSimilsax;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SimilsaxRegistry {

  public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, SimilsaxTranstructors.MODID);
  public static final DeferredHolder<Item, Item> BASIC = ITEMS.register("transtructor_basic", () -> new ItemSimilsax(new Item.Properties().durability(800)));
  public static final DeferredHolder<Item, Item> ADVANCED = ITEMS.register("transtructor_advanced", () -> new ItemSimilsax(new Item.Properties().durability(9000)));
}
