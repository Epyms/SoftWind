/*
 * This file includes code from NBTtooltips (https://github.com/MisionThi/NBTtooltips)
 * Copyright (c) 2022 MisionThi
 * Licensed under the MIT License
 */

package ua.zeros.softwind.mixin.nbttooltips;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.TooltipChanger;

import java.util.ArrayList;

@Mixin(ItemStack.class)
public class MixinTooltipChanger {

    @Inject(method = "getTooltipLines", at = @At("RETURN"), cancellable = true)
    protected void injectEditTooltipmethod(Player player, TooltipFlag context, CallbackInfoReturnable<ArrayList<Component>> info) {

//        int code = InputUtil.fromTranslationKey(NBTtooltipsMod.KEYBIND.getBoundKeyTranslationKey()).getCode();
//        boolean isKeybindPressed = InputUtil.isKeyPressed(Minecraft.getInstance().getWindow().getWindow(), code);

        boolean isKeybindPressed = InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), InputConstants.KEY_LSHIFT);

        // If the advanced tooltips are on and the shift key is pressed the method is run.
        if (context.isAdvanced() && isKeybindPressed && player.getAbilities().instabuild) {
            // initialise the needed data
            ItemStack itemStack = ( ItemStack ) ( Object ) this;
            ArrayList<Component> list = info.getReturnValue();

			/*
				Before calling the main method from the `tooltip changer` class.
				We check if the item even has custom NBT.
			 */
            if (itemStack.hasTag()) {
//                info.setReturnValue(TooltipChanger.Main(client, itemStack, list));
                info.setReturnValue(TooltipChanger.Main(itemStack, list));
            }

        }
    }

}
