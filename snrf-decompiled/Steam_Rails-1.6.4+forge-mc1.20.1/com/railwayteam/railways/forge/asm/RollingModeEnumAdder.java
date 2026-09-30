/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.Label
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.MethodNode
 */
package com.railwayteam.railways.forge.asm;

import org.objectweb.asm.Label;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

public abstract class RollingModeEnumAdder {
    public static void processRollingMode(ClassNode classNode) {
        FieldNode TRACK_REPLACE_field = new FieldNode(16409, "TRACK_REPLACE", "Lcom/simibubi/create/content/contraptions/actors/roller/RollerBlockEntity$RollingMode;", null, null);
        classNode.fields.add(3, TRACK_REPLACE_field);
        for (MethodNode node : classNode.methods) {
            if (node.name.equals("<clinit>")) {
                int count = 3;
                AbstractInsnNode[] end = new AbstractInsnNode[count];
                for (int i = count - 1; i >= 0; --i) {
                    AbstractInsnNode[] insnNode = node.instructions.getLast();
                    node.instructions.remove((AbstractInsnNode)insnNode);
                    end[i] = insnNode;
                }
                Label label = new Label();
                node.visitLabel(label);
                node.visitLineNumber(150, label);
                node.visitTypeInsn(187, "com/simibubi/create/content/contraptions/actors/roller/RollerBlockEntity$RollingMode");
                node.visitInsn(89);
                node.visitLdcInsn((Object)"TRACK_REPLACE");
                node.visitInsn(6);
                node.visitFieldInsn(178, "com/railwayteam/railways/registry/CRIcons", "I_SWAP_TRACKS", "Lcom/railwayteam/railways/registry/CRIcons;");
                node.visitMethodInsn(183, "com/simibubi/create/content/contraptions/actors/roller/RollerBlockEntity$RollingMode", "<init>", "(Ljava/lang/String;ILcom/simibubi/create/foundation/gui/AllIcons;)V", false);
                node.visitFieldInsn(179, "com/simibubi/create/content/contraptions/actors/roller/RollerBlockEntity$RollingMode", "TRACK_REPLACE", "Lcom/simibubi/create/content/contraptions/actors/roller/RollerBlockEntity$RollingMode;");
                for (AbstractInsnNode insnNode : end) {
                    node.instructions.add(insnNode);
                }
            }
            if (!node.name.equals("$values")) continue;
            AbstractInsnNode labelInsn = node.instructions.get(0);
            AbstractInsnNode lineNumInsn = node.instructions.get(1);
            AbstractInsnNode sizeInsn = node.instructions.get(2);
            node.instructions.remove(labelInsn);
            node.instructions.remove(lineNumInsn);
            node.instructions.remove(sizeInsn);
            node.instructions.insert((AbstractInsnNode)new InsnNode(7));
            node.instructions.insert(lineNumInsn);
            node.instructions.insert(labelInsn);
            AbstractInsnNode ret = node.instructions.getLast();
            node.instructions.remove(ret);
            node.visitInsn(89);
            node.visitInsn(6);
            node.visitFieldInsn(178, "com/simibubi/create/content/contraptions/actors/roller/RollerBlockEntity$RollingMode", "TRACK_REPLACE", "Lcom/simibubi/create/content/contraptions/actors/roller/RollerBlockEntity$RollingMode;");
            node.visitInsn(83);
            node.instructions.add(ret);
        }
    }
}

