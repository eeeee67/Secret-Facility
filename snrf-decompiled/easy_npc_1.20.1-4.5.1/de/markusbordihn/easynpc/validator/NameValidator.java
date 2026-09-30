/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.validator;

public class NameValidator {
    private static final String USER_REGEX = "^\\w{2,16}$";

    private NameValidator() {
    }

    public static boolean isValidPlayerName(String name) {
        return name != null && name.length() >= 3 && name.length() <= 16 && !name.startsWith("http") && !name.equals("htt") && name.matches(USER_REGEX);
    }
}

