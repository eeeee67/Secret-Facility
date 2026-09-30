/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.tree.ClassNode
 */
package com.railwayteam.railways.forge.asm.testing;

import com.railwayteam.railways.forge.asm.RollingModeEnumAdder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.jetbrains.annotations.ApiStatus;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.tree.ClassNode;

@Deprecated(forRemoval=true)
@ApiStatus.Internal
public class TMPMain {
    public static void main(String[] args) {
        ClassReader reader;
        Path path = Path.of("/home/sam/MinecraftFabric/Railway/forge/run/config/in.class", new String[0]);
        try {
            reader = new ClassReader(Files.readAllBytes(path));
        }
        catch (IOException ignored) {
            System.out.println("Failed");
            return;
        }
        ClassNode classNode = new ClassNode();
        reader.accept((ClassVisitor)classNode, 0);
        System.out.println("Processing...");
        RollingModeEnumAdder.processRollingMode(classNode);
        System.out.println("Success!");
    }
}

