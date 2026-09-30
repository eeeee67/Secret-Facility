/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.meta.TypeQualifierDefault
 *  org.jetbrains.annotations.NotNull
 */
package snownee.kiwi.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import javax.annotation.meta.TypeQualifierDefault;
import org.jetbrains.annotations.NotNull;

@TypeQualifierDefault(value={ElementType.METHOD, ElementType.PARAMETER})
@Target(value={ElementType.TYPE, ElementType.PACKAGE})
@NotNull
public @interface NotNullByDefault {
}

