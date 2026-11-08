package ianm1647.expandeddelight.common;

import ianm1647.expandeddelight.common.registry.EDItems;
import net.minecraft.client.RecipeBookType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.List;
import java.util.function.Supplier;

public class EnumParameters {
    public static final EnumProxy<RecipeBookType> PROXY_JUICING_SEARCH = new EnumProxy<>(
            RecipeBookType.class, (Supplier<List<ItemStack>>) () -> List.of(new ItemStack(Items.COMPASS))
    );
    public static final EnumProxy<RecipeBookType> PROXY_JUICING_DRINKS = new EnumProxy<>(
            RecipeBookType.class, (Supplier<List<ItemStack>>) () -> List.of(new ItemStack(EDItems.APPLE_JUICE.get()))
    );
    public static final EnumProxy<RecipeBookType> PROXY_JUICING_MISC = new EnumProxy<>(
            RecipeBookType.class, (Supplier<List<ItemStack>>) () -> List.of(new ItemStack(Items.APPLE))
    );


    public EnumParameters() {
    }
}
