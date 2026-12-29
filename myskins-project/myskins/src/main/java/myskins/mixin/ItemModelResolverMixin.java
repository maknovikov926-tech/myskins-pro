package myskins.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import myskins.Config;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelResolver.class)
public class ItemModelResolverMixin {
    // Подменяет только то, что видишь ты: сам предмет не меняется
    @ModifyVariable(method = "appendItemLayers", at = @At("STORE"))
    private Identifier myskins$swapSword(Identifier model, @Local(argsOnly = true) ItemStack stack) {
        if (Config.sword > 0 && model != null
                && model.getNamespace().equals("minecraft")
                && model.getPath().endsWith("_sword")) {
            return Identifier.fromNamespaceAndPath("myskins", "sword_" + Config.sword);
        }
        return model;
    }
}
