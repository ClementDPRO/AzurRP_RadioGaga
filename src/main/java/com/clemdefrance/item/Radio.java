package com.clemdefrance.item;

import com.clemdefrance.Radiogaga;
import com.clemdefrance.gui.RadioGUI;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class Radio extends Item {
    public Radio() {
        setUnlocalizedName("radio");
        setRegistryName("radio");
        setNoRepair();
        setCreativeTab(Radiogaga.RADIO_TAB);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIN, EnumHand handIn) {
        if(worldIn.isRemote) {
            openRadioGui();
        }

        return new ActionResult<>(EnumActionResult.SUCCESS, playerIN.getHeldItem(handIn));
    }


    @SideOnly(Side.CLIENT)
    private void openRadioGui() {
        Minecraft.getMinecraft().displayGuiScreen(new RadioGUI());
    }
}
