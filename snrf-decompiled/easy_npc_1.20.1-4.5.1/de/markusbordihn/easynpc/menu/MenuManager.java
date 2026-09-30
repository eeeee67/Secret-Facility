/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.menu;

import de.markusbordihn.easynpc.menu.MenuHandlerInterface;

public class MenuManager {
    private static MenuHandlerInterface menuHandlerInterface;

    private MenuManager() {
    }

    public static void registerMenuHandler(MenuHandlerInterface menuHandler) {
        menuHandlerInterface = menuHandler;
    }

    public static MenuHandlerInterface getMenuHandler() {
        return menuHandlerInterface;
    }
}

