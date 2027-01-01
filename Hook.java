package dev.worldw1.inventorysearch.mixin;

import dev.worldw1.inventorysearch.InventorySearch;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(net.minecraft.client.gui.screens.inventory.AbstractContainerScreen.class)
public abstract class Hook extends net.minecraft.client.gui.screens.Screen {
  protected Hook() {
    super(Component.empty());
  }

  @Unique private net.minecraft.client.gui.components.EditBox searchField;

  @Inject(method = "init", at = @At("TAIL"))
  private void create(CallbackInfo ci) {
    searchField =
        new net.minecraft.client.gui.components.EditBox(
            font, 4, 4, 88, 14, Component.literal("Find"));
    searchField.setHint(Component.literal("Find..."));
    addRenderableWidget(searchField);
  }

  @Inject(method = "renderSlot", at = @At("TAIL"))
  private void match(
      GuiGraphics g, net.minecraft.world.inventory.Slot slot, int a, int b, CallbackInfo ci) {
    if (searchField == null || searchField.getValue().isBlank() || !slot.hasItem() || slot.getItem().getCount()<InventorySearch.num("minCount",1)) return;
    if (slot.getItem()
        .getHoverName()
        .getString()
        .toLowerCase(java.util.Locale.ROOT)
        .contains(searchField.getValue().toLowerCase(java.util.Locale.ROOT)))
      g.fill(
          slot.x,
          slot.y,
          slot.x + 16,
          slot.y + 16,
          0x66000000 | InventorySearch.num("rgb", 0x59ffbd));
  }

  @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
  private void key(net.minecraft.client.input.KeyEvent event, CallbackInfoReturnable<Boolean> ci) {
    if (searchField != null && searchField.isFocused()) {
      if (event.key() == 256) setFocused(null);
      else searchField.keyPressed(event);
      ci.setReturnValue(true);
    }
  }
}
