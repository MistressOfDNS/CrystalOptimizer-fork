package psychodreams.optimizer.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import psychodreams.optimizer.Optimizer;
import psychodreams.optimizer.command.EnableCommand;

@Mixin(LocalPlayer.class)
public abstract class ClientPlayerEntityMixin
{
    @Inject(at = @At("HEAD"), method = "tick()V")
    private void useOwnTicks(CallbackInfo ci)
    {
        if (EnableCommand.fCrystal)
        {
            Optimizer.useOwnTicks();
        }
    }
}
