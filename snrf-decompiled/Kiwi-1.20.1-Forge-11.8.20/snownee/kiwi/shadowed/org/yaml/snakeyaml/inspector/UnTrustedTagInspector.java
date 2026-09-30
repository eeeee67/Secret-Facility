/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.org.yaml.snakeyaml.inspector;

import snownee.kiwi.shadowed.org.yaml.snakeyaml.inspector.TagInspector;
import snownee.kiwi.shadowed.org.yaml.snakeyaml.nodes.Tag;

public final class UnTrustedTagInspector
implements TagInspector {
    @Override
    public boolean isGlobalTagAllowed(Tag tag) {
        return false;
    }
}

