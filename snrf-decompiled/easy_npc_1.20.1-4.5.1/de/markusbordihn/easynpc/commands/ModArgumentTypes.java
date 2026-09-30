/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.synchronization.ArgumentTypeInfo
 *  net.minecraft.commands.synchronization.ArgumentTypeInfos
 *  net.minecraft.commands.synchronization.SingletonArgumentInfo
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package de.markusbordihn.easynpc.commands;

import de.markusbordihn.easynpc.commands.arguments.EasyNPCArgument;
import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class ModArgumentTypes {
    public static final DeferredRegister<ArgumentTypeInfo<?, ?>> COMMAND_ARGUMENT_TYPES = DeferredRegister.create((IForgeRegistry)ForgeRegistries.COMMAND_ARGUMENT_TYPES, (String)"easy_npc");
    public static final RegistryObject<SingletonArgumentInfo<EasyNPCArgument>> EASY_NPC_ARGUMENT = COMMAND_ARGUMENT_TYPES.register("easy_npc", () -> (SingletonArgumentInfo)ArgumentTypeInfos.registerByClass(EasyNPCArgument.class, (ArgumentTypeInfo)SingletonArgumentInfo.m_235451_(EasyNPCArgument::new)));

    private ModArgumentTypes() {
    }
}

