/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.renderer.texture.Stitcher$Entry
 *  net.minecraft.client.renderer.texture.Stitcher$Holder
 *  org.lwjgl.stb.STBRPRect
 */
package org.embeddedt.modernfix.textures;

import com.mojang.datafixers.util.Pair;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.texture.Stitcher;
import org.lwjgl.stb.STBRPRect;

public class StbStitcher {
    private static final MethodHandle MH_rect_shortSet;
    private static final MethodHandle MH_rect_intSet;
    private static final MethodHandle MH_rect_intX;
    private static final MethodHandle MH_rect_intY;
    private static final MethodHandle MH_rect_shortX;
    private static final MethodHandle MH_rect_shortY;

    public static STBRPRect setWrapper(STBRPRect rect, int id, int width, int height, int x, int y, boolean was_packed) {
        try {
            if (MH_rect_shortSet != null) {
                return MH_rect_shortSet.invokeExact(rect, id, (short)width, (short)height, (short)x, (short)y, was_packed);
            }
            return MH_rect_intSet.invokeExact(rect, id, width, height, x, y, was_packed);
        }
        catch (Throwable e) {
            throw new AssertionError((Object)e);
        }
    }

    public static int getX(STBRPRect rect) {
        try {
            if (MH_rect_shortX != null) {
                return MH_rect_shortX.invokeExact(rect);
            }
            return MH_rect_intX.invokeExact(rect);
        }
        catch (Throwable e) {
            throw new AssertionError((Object)e);
        }
    }

    public static int getY(STBRPRect rect) {
        try {
            if (MH_rect_shortX != null) {
                return MH_rect_shortY.invokeExact(rect);
            }
            return MH_rect_intY.invokeExact(rect);
        }
        catch (Throwable e) {
            throw new AssertionError((Object)e);
        }
    }

    /*
     * Exception decompiling
     */
    public static <T extends Stitcher.Entry> Pair<Pair<Integer, Integer>, List<LoadableSpriteInfo<T>>> packRects(Stitcher.Holder<T>[] holders) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    static {
        IllegalStateException e;
        MethodHandle shortM = null;
        MethodHandle intM = null;
        ArrayList<ReflectiveOperationException> exceptions = new ArrayList<ReflectiveOperationException>();
        try {
            intM = MethodHandles.publicLookup().findVirtual(STBRPRect.class, "set", MethodType.methodType(STBRPRect.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE));
        }
        catch (ReflectiveOperationException e2) {
            exceptions.add(e2);
        }
        try {
            shortM = MethodHandles.publicLookup().findVirtual(STBRPRect.class, "set", MethodType.methodType(STBRPRect.class, Integer.TYPE, Short.TYPE, Short.TYPE, Short.TYPE, Short.TYPE, Boolean.TYPE));
        }
        catch (ReflectiveOperationException e3) {
            exceptions.add(e3);
        }
        if (shortM == null && intM == null) {
            e = new IllegalStateException("An STBRPRect set method could not be located");
            exceptions.forEach(e::addSuppressed);
            throw e;
        }
        MH_rect_shortSet = shortM;
        MH_rect_intSet = intM;
        exceptions.clear();
        try {
            intM = MethodHandles.publicLookup().findVirtual(STBRPRect.class, "x", MethodType.methodType(Integer.TYPE));
        }
        catch (ReflectiveOperationException e4) {
            exceptions.add(e4);
        }
        try {
            shortM = MethodHandles.publicLookup().findVirtual(STBRPRect.class, "x", MethodType.methodType(Short.TYPE));
        }
        catch (ReflectiveOperationException e5) {
            exceptions.add(e5);
        }
        if (shortM == null && intM == null) {
            e = new IllegalStateException("An STBRPRect x() method could not be located");
            exceptions.forEach(e::addSuppressed);
            throw e;
        }
        MH_rect_shortX = shortM;
        MH_rect_intX = intM;
        try {
            if (MH_rect_shortX != null) {
                MH_rect_shortY = MethodHandles.publicLookup().findVirtual(STBRPRect.class, "y", MethodType.methodType(Short.TYPE));
                MH_rect_intY = null;
            } else {
                MH_rect_intY = MethodHandles.publicLookup().findVirtual(STBRPRect.class, "y", MethodType.methodType(Integer.TYPE));
                MH_rect_shortY = null;
            }
        }
        catch (ReflectiveOperationException e6) {
            throw new IllegalStateException("An STBRPRect y() method could not be located", e6);
        }
    }

    public static class LoadableSpriteInfo<T extends Stitcher.Entry> {
        public final T info;
        public final int width;
        public final int height;
        public final int x;
        public final int y;

        LoadableSpriteInfo(T info, int width, int height, int x, int y) {
            this.info = info;
            this.width = width;
            this.height = height;
            this.x = x;
            this.y = y;
        }
    }
}

