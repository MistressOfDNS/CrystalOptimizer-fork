package psychodreams.optimizer.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static psychodreams.optimizer.Optimizer.*;

@Mixin({EndCrystalItem.class})
public class EndCrystalItemMixin {
    @Inject(method = {"useOn"}, at = {@At("HEAD")}, cancellable = true)
    private void modifyDecrementAmount(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir)
    {
        ItemStack mainHandStack = mc.player.getMainHandItem();
        if (mainHandStack.is(Items.END_CRYSTAL))
        {
            BlockHitResult lookPos = generalLookPos();
            if (isLookingAt(Blocks.OBSIDIAN, lookPos.getBlockPos())
                    || isLookingAt(Blocks.BEDROCK, lookPos.getBlockPos()))
            {
                HitResult hitResult = mc.hitResult;
                if (hitResult instanceof BlockHitResult hit)
                {
                    BlockPos block = hit.getBlockPos();
                    if (canPlaceCrystalServer(block))
                        context.getItemInHand().grow(1);
                }
            }
        }
    }
}
