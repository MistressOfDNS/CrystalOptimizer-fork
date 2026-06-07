package psychodreams.optimizer.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import psychodreams.optimizer.Optimizer;
import psychodreams.optimizer.command.EnableCommand;
import static psychodreams.optimizer.Optimizer.limitPackets;
import static psychodreams.optimizer.Optimizer.mc;

@Mixin(Minecraft.class)
public abstract class MinecraftClientMixin
{
    @Inject(at = @At("HEAD"), method = "startUseItem", cancellable = true)
    private void onDoItemUse(CallbackInfo ci)
    {
        if (EnableCommand.fCrystal && mc.player != null)
        {
            ItemStack mainHand = mc.player.getMainHandItem();
            if (mainHand.is(Items.END_CRYSTAL))
                if (Optimizer.hitCount != limitPackets())
                    ci.cancel();
        }
    }
}
