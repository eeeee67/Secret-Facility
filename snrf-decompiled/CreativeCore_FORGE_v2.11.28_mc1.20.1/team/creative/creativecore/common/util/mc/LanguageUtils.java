/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.locale.Language
 */
package team.creative.creativecore.common.util.mc;

import java.util.IllegalFormatException;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.locale.Language;
import team.creative.creativecore.CreativeCore;

public class LanguageUtils {
    public static boolean can(String name) {
        return I18n.m_118936_((String)name);
    }

    public static String translate(String name) {
        if (CreativeCore.loader().getOverallSide().isClient()) {
            return I18n.m_118938_((String)name, (Object[])new Object[0]);
        }
        return Language.m_128107_().m_6834_(name);
    }

    public static String translateOr(String name, String defaultString) {
        String result = LanguageUtils.translate(name);
        if (name.equals(result)) {
            return defaultString;
        }
        return result;
    }

    public static String translate(String name, Object ... args) {
        if (CreativeCore.loader().getOverallSide().isClient()) {
            return I18n.m_118938_((String)name, (Object[])args);
        }
        try {
            return String.format(Language.m_128107_().m_6834_(name), args);
        }
        catch (IllegalFormatException illegalformatexception) {
            return "Format error: " + name;
        }
    }
}

