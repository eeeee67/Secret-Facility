/*
 * Decompiled with CFR 0.152.
 */
package snownee.kiwi.shadowed.org.yaml.snakeyaml.inspector;

import java.util.List;
import snownee.kiwi.shadowed.org.yaml.snakeyaml.inspector.TagInspector;
import snownee.kiwi.shadowed.org.yaml.snakeyaml.nodes.Tag;

public final class TrustedPrefixesTagInspector
implements TagInspector {
    private final List<String> trustedList;

    public TrustedPrefixesTagInspector(List<String> trustedList) {
        this.trustedList = trustedList;
    }

    @Override
    public boolean isGlobalTagAllowed(Tag tag) {
        for (String trusted : this.trustedList) {
            if (!tag.getClassName().startsWith(trusted)) continue;
            return true;
        }
        return false;
    }
}

