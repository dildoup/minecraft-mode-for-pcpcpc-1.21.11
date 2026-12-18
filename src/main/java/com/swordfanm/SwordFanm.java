package com.swordfanm;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class SwordFanm implements ModInitializer {
    public static final String MOD_ID = "swordfanm";
    public static final Identifier SWORD_ID = Identifier.of(MOD_ID, "mech_ostroty");

    public static final Item MECH_OSTROTY = Registry.register(
        Registries.ITEM,
        SWORD_ID,
        new Item(new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, SWORD_ID))
            .maxCount(1)
            .maxDamage(1800))
    );

    @Override
    public void onInitialize() {
        System.out.println("[SwordFanm] МечОстроты зарегистрирован.");
    }
}
