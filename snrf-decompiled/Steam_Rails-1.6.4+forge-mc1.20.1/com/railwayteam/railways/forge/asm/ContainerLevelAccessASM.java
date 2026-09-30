/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.modlauncher.api.INameMappingService$Domain
 *  net.minecraftforge.fml.util.ObfuscationReflectionHelper
 *  org.objectweb.asm.Label
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LabelNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package com.railwayteam.railways.forge.asm;

import cpw.mods.modlauncher.api.INameMappingService;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;
import org.objectweb.asm.Label;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public class ContainerLevelAccessASM {
    public static void processNode(ClassNode classNode) {
        for (MethodNode node : classNode.methods) {
            if (!node.name.equals(ObfuscationReflectionHelper.remapName((INameMappingService.Domain)INameMappingService.Domain.METHOD, (String)"m_39289_"))) continue;
            InsnList instructions = node.instructions;
            InsnList newInstructions = new InsnList();
            newInstructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
            newInstructions.add((AbstractInsnNode)new MethodInsnNode(184, "com/railwayteam/railways/content/moving_bes/GuiBlockUtils", "createNewGuiContraptionWorld", "(Lnet/minecraft/world/level/Level;)Lcom/railwayteam/railways/content/moving_bes/GuiBlockLevelAccess;", false));
            newInstructions.add((AbstractInsnNode)new InsnNode(89));
            LabelNode label = new LabelNode(new Label());
            newInstructions.add((AbstractInsnNode)new JumpInsnNode(198, label));
            newInstructions.add((AbstractInsnNode)new InsnNode(176));
            newInstructions.add((AbstractInsnNode)label);
            newInstructions.add((AbstractInsnNode)new InsnNode(87));
            instructions.insertBefore(instructions.getFirst(), newInstructions);
        }
    }
}

