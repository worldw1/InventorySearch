package dev.worldw1.inventorysearch;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.world.item.*;

public final class InventorySearch implements ClientModInitializer {
  private static final Config C = new Config("minCount", "1", "rgb", "0x59FFBD");

  public static int num(String key, int fallback) {
    return C.number(key, fallback, -16777215, 16777215);
  }

  public void onInitializeClient() {}
}
