package net.shadowking21.baubledragons.mixin;

import com.github.alexthe666.iceandfire.entity.EntityDragonBase;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.Baublemounts;
import net.shadowking21.baublemounts.utils.MountUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = EntityDragonBase.class)
public class Ridingiafmixin {

    @Redirect(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z"))
    private boolean mobInteractMixin (ItemStack instance)
    {
        return instance.is(MountUtils.mountBaubles.get().get(0)) || instance.isEmpty();
    }
}
