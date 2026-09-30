/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.registry.exception;

import team.creative.creativecore.common.util.registry.exception.RegistryException;

public class IdNotFoundException
extends RegistryException {
    public IdNotFoundException(String id) {
        super("'" + id + "' not found");
    }
}

