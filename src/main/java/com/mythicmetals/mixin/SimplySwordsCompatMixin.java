package com.mythicmetals.mixin;

import com.mythicmetals.MythicMetals;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@Mixin(targets = "net.sweenus.simplyswords.compat.MythicMetalsCompat", remap = false)
public class SimplySwordsCompatMixin {

    @Inject(method = "registerItems", at = @At("HEAD"), cancellable = true, remap = false)
    private static void mythicmetals$deferUntilToolsReady(Map<String, Float> modifiers, CallbackInfo ci) {
        if (!MythicMetals.isToolsInitialized()) {
            Map<String, Float> snapshot = new HashMap<>(modifiers);
            MythicMetals.runAfterToolsInitialized(() -> {
                try {
                    Method m = Class.forName("net.sweenus.simplyswords.compat.MythicMetalsCompat")
                        .getDeclaredMethod("registerItems", Map.class);
                    m.setAccessible(true);
                    m.invoke(null, snapshot);
                } catch (Exception e) {
                    MythicMetals.LOGGER.error("[Mythic Metals] Failed to run deferred Simply Swords compat registration", e);
                }
            });
            ci.cancel();
        }
    }
}
