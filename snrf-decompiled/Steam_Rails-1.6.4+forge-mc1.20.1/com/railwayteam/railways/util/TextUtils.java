/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.Style
 *  org.apache.commons.lang3.StringUtils
 */
package com.railwayteam.railways.util;

import com.simibubi.create.foundation.utility.Components;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import org.apache.commons.lang3.StringUtils;

public class TextUtils {
    public static String titleCaseConversion(String inputString) {
        if (StringUtils.isBlank((CharSequence)inputString)) {
            return "";
        }
        if (StringUtils.length((CharSequence)inputString) == 1) {
            return inputString.toUpperCase(Locale.ROOT);
        }
        StringBuffer resultPlaceHolder = new StringBuffer(inputString.length());
        Stream.of(inputString.split(" ")).forEach(stringPart -> {
            if (stringPart.length() > 1) {
                resultPlaceHolder.append(stringPart.substring(0, 1).toUpperCase(Locale.ROOT)).append(stringPart.substring(1).toLowerCase(Locale.ROOT));
            } else {
                resultPlaceHolder.append(stringPart.toUpperCase(Locale.ROOT));
            }
            resultPlaceHolder.append(" ");
        });
        return StringUtils.trim((String)resultPlaceHolder.toString());
    }

    public static Component translateWithFormatting(String key, Object ... args) {
        MutableComponent base = Components.translatable((String)key, (Object[])args);
        StringBuilder partsStringBuilder = new StringBuilder();
        base.m_7451_((style, part) -> {
            partsStringBuilder.append(part);
            return Optional.empty();
        }, Style.f_131099_);
        return Components.literal((String)partsStringBuilder.toString());
    }

    public static String joinSpace(String ... strings) {
        return TextUtils.join(" ", strings);
    }

    public static String joinUnderscore(String ... strings) {
        return TextUtils.join("_", strings);
    }

    public static String join(String separator, String ... strings) {
        String[] filtered = (String[])Stream.of(strings).filter(s -> !s.isEmpty()).toArray(String[]::new);
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < filtered.length; ++i) {
            out.append(filtered[i]);
            if (i >= filtered.length - 1) continue;
            out.append(separator);
        }
        return out.toString();
    }
}

