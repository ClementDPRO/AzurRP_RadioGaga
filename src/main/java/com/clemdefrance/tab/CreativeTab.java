package com.clemdefrance.tab;


import com.clemdefrance.Radiogaga;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class CreativeTab extends CreativeTabs {
    public CreativeTab() {
        super("radiogaga_tab");
    }

    @Override
    public ItemStack getTabIconItem() {
        return new ItemStack(Radiogaga.radio);
    }
}
