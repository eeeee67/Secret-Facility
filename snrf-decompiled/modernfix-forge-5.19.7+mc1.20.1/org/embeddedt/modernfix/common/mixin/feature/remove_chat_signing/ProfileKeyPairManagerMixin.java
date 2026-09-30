/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.UserApiService
 *  net.minecraft.client.User
 *  net.minecraft.client.multiplayer.ProfileKeyPairManager
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 */
package org.embeddedt.modernfix.common.mixin.feature.remove_chat_signing;

import com.mojang.authlib.minecraft.UserApiService;
import java.nio.file.Path;
import net.minecraft.client.User;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(value={ProfileKeyPairManager.class})
@ClientOnlyMixin
public interface ProfileKeyPairManagerMixin {
    @Overwrite
    public static ProfileKeyPairManager m_252915_(UserApiService userApiService, User user, Path gameDirectory) {
        return ProfileKeyPairManager.f_252532_;
    }
}

