package dev.worldw1.inventorysearch;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.world.item.*;

public final class InventorySearch implements ClientModInitializer {
  private static final Config C = new Config("minCount", "1", "rgb", "0x59FFBD");

  public static int num(String key, int fallback) {
    return switch (key) {
      case "minCount" -> C.number(key, fallback, 1, 99);
      case "rgb" -> C.number(key, fallback, 0, 16777215);
      default -> fallback;
    };
  }

  public void onInitializeClient() {}
}
