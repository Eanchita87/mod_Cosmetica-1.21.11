/*
 * Client-side protection added for Chita.
 *
 * Blocks the local client from sending the "skin" command.
 * This does NOT prevent other players from using /skin on the server.
 */
package cc.cosmetica.cosmetica.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class SkinCommandBlockMixin {
    @Inject(method = "sendCommand", at = @At("HEAD"), cancellable = true)
    private void cosmetica$blockSkinCommand(String command, CallbackInfo ci) {
        if (command == null) {
            return;
        }

        String trimmed = command.trim();
        if (trimmed.equalsIgnoreCase("skin")
                || trimmed.regionMatches(true, 0, "skin ", 0, 5)) {
            ci.cancel();
        }
    }
}
