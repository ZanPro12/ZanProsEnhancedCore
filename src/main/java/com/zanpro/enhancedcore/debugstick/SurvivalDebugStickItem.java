package com.zanpro.enhancedcore.debugstick;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class SurvivalDebugStickItem extends Item {
    public SurvivalDebugStickItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        return InteractionResult.SUCCESS;
    }

    public void handleLeftClick(ServerPlayer player, Level level, BlockPos pos, ItemStack stack, boolean reverse) {
        BlockState state = level.getBlockState(pos);
        List<Property<?>> properties = new ArrayList<>(state.getProperties());
        if (!properties.isEmpty()) {
            int currentIndex = (Integer)stack.getOrDefault(ModComponents.SELECTED_PROPERTY_INDEX, 0);
            int nextIndex = reverse ? Math.floorMod(currentIndex - 1, properties.size()) : Math.floorMod(currentIndex + 1, properties.size());
            stack.set(ModComponents.SELECTED_PROPERTY_INDEX, nextIndex);
            Property<?> next = properties.get(nextIndex);
            this.sendStatus(player, "Selected \"" + this.formatName(next.getName()) + "\"");
        }
    }

    public void handleRightClick(ServerPlayer player, Level level, BlockPos pos, ItemStack stack, boolean reverse) {
        BlockState state = level.getBlockState(pos);
        List<Property<?>> properties = new ArrayList<>(state.getProperties());
        if (!properties.isEmpty()) {
            int index = Math.floorMod((Integer)stack.getOrDefault(ModComponents.SELECTED_PROPERTY_INDEX, 0), properties.size());
            Property<?> selected = properties.get(index);
            BlockState newState = this.cycleSelectedValue(state, selected, reverse);
            if (newState != state) {
                level.setBlockAndUpdate(pos, newState);
            }

            this.sendStatus(player, this.formatName(selected.getName()) + " = " + this.selectedValueToString(newState, selected));
        }
    }

    private void sendStatus(ServerPlayer player, String text) {
        player.sendSystemMessage(Component.literal(text), true);
    }

    private String formatName(String raw) {
        String[] parts = raw.replace('_', ' ').split(" ");
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            if (!part.isEmpty()) {
                if (!result.isEmpty()) {
                    result.append(' ');
                }

                result.append(Character.toUpperCase(part.charAt(0)));
                if (part.length() > 1) {
                    result.append(part.substring(1));
                }
            }
        }

        return result.toString();
    }

    private <T extends Comparable<T>> BlockState cycleSelectedValue(BlockState state, Property<T> property, boolean reverse) {
        if (!reverse) {
            return (BlockState)state.cycle(property);
        } else {
            List<T> values = new ArrayList<>(property.getPossibleValues());
            T currentValue = (T)state.getValue(property);
            int index = values.indexOf(currentValue);
            int previousIndex = Math.floorMod(index - 1, values.size());
            return (BlockState)state.setValue(property, values.get(previousIndex));
        }
    }

    private <T extends Comparable<T>> String selectedValueToString(BlockState state, Property<T> property) {
        return this.formatName(String.valueOf(state.getValue(property)));
    }
}
