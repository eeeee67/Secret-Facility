/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  net.minecraft.FileUtil
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.packs.PackType
 *  net.minecraft.server.packs.repository.FolderRepositorySource
 *  net.minecraft.server.packs.repository.Pack
 *  net.minecraft.server.packs.repository.Pack$Position
 *  net.minecraft.server.packs.repository.Pack$ResourcesSupplier
 *  net.minecraft.server.packs.repository.PackSource
 *  org.slf4j.Logger
 */
package snownee.kiwi.util.resource;

import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.Path;
import java.util.function.Consumer;
import net.minecraft.FileUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import org.slf4j.Logger;

public class RequiredFolderRepositorySource
extends FolderRepositorySource {
    private static final Logger LOGGER = LogUtils.getLogger();

    public RequiredFolderRepositorySource(Path pFolder, PackType pPackType, PackSource pPackSource) {
        super(pFolder, pPackType, pPackSource);
    }

    public void m_7686_(Consumer<Pack> pOnLoad) {
        try {
            FileUtil.m_257659_((Path)this.f_10382_);
            RequiredFolderRepositorySource.m_247293_((Path)this.f_10382_, (boolean)false, (path, resourcesSupplier) -> {
                String s = RequiredFolderRepositorySource.m_246927_((Path)path);
                Pack pack = Pack.m_245429_((String)("file/" + s), (Component)Component.m_237113_((String)s), (boolean)true, (Pack.ResourcesSupplier)resourcesSupplier, (PackType)this.f_243749_, (Pack.Position)Pack.Position.TOP, (PackSource)this.f_10383_);
                if (pack != null) {
                    pOnLoad.accept(pack);
                }
            });
        }
        catch (IOException ioexception) {
            LOGGER.warn("Failed to list packs in {}", (Object)this.f_10382_, (Object)ioexception);
        }
    }
}

