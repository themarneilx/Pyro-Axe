package com.themarneilx.pyroaxe;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

public final class PyroAxeItems {
	public static final Item LEGACY_BASE_ITEM = Items.DIAMOND_AXE;
	public static final Item NEW_BASE_ITEM = Items.NETHERITE_AXE;
	public static final Item BASE_ITEM = NEW_BASE_ITEM;

	private static final String MARKER_KEY = "themarneilx_pyroaxe";

	private PyroAxeItems() {
	}

	public static ItemStack create(RegistryAccess registryAccess) {
		return create(registryAccess, BASE_ITEM);
	}

	public static ItemStack createLegacy(RegistryAccess registryAccess) {
		return create(registryAccess, LEGACY_BASE_ITEM);
	}

	public static ItemStack createNew(RegistryAccess registryAccess) {
		return create(registryAccess, NEW_BASE_ITEM);
	}

	private static ItemStack create(RegistryAccess registryAccess, Item baseItem) {
		ItemStack stack = new ItemStack(baseItem);
		stack.set(DataComponents.CUSTOM_NAME, Component.literal(PyroAxeRules.ITEM_NAME).withStyle(ChatFormatting.DARK_RED));
		stack.set(DataComponents.LORE, new ItemLore(List.of(
				Component.literal(PyroAxeRules.LORE).withStyle(ChatFormatting.DARK_RED)
		)));
		stack.set(DataComponents.CUSTOM_DATA, CustomData.of(markerTag()));
		stack.set(DataComponents.ATTRIBUTE_MODIFIERS, attributeModifiers());
		stack.enchant(enchantment(registryAccess, Enchantments.SHARPNESS), 5);
		stack.enchant(enchantment(registryAccess, Enchantments.FIRE_ASPECT), 2);
		return stack;
	}

	public static boolean isPyroAxe(ItemStack stack) {
		if (stack == null || stack.isEmpty() || !isPyroAxeBaseItem(stack.getItem())) {
			return false;
		}

		CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
		return customData != null && customData.copyTag().getBooleanOr(MARKER_KEY, false);
	}

	private static boolean isPyroAxeBaseItem(Item item) {
		return item == LEGACY_BASE_ITEM || item == NEW_BASE_ITEM;
	}

	private static CompoundTag markerTag() {
		CompoundTag tag = new CompoundTag();
		tag.putBoolean(MARKER_KEY, true);
		return tag;
	}

	private static ItemAttributeModifiers attributeModifiers() {
		double attackSpeedModifier = PyroAxeRules.ATTACK_SPEED - Attributes.DEFAULT_ATTACK_SPEED;

		return ItemAttributeModifiers.builder()
				.add(
						Attributes.ATTACK_DAMAGE,
						new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, PyroAxeRules.ATTACK_DAMAGE, AttributeModifier.Operation.ADD_VALUE),
						EquipmentSlotGroup.MAINHAND
				)
				.add(
						Attributes.ATTACK_SPEED,
						new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, attackSpeedModifier, AttributeModifier.Operation.ADD_VALUE),
						EquipmentSlotGroup.MAINHAND
				)
				.build();
	}

	private static net.minecraft.core.Holder.Reference<Enchantment> enchantment(
			RegistryAccess registryAccess,
			ResourceKey<Enchantment> enchantment
	) {
		return registryAccess.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(enchantment);
	}
}
