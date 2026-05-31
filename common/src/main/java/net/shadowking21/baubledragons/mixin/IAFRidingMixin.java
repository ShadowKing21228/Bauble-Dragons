package net.shadowking21.baubledragons.mixin;

import com.iafenvoy.iceandfire.entity.DragonBaseEntity;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.utils.Utils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DragonBaseEntity.class)
public class IAFRidingMixin {

    @Redirect(
            method = "mobInteract",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"
            ),
            remap = false
    )

    private boolean mobInteractMixin(ItemStack stack) {
        return Utils.isMountBauble(stack) || stack.isEmpty();
    }

}
