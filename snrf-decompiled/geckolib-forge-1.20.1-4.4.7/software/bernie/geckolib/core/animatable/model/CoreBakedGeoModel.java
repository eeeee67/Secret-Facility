/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.animatable.model;

import java.util.List;
import java.util.Optional;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;

public interface CoreBakedGeoModel {
    public List<? extends CoreGeoBone> getBones();

    public Optional<? extends CoreGeoBone> getBone(String var1);

    default public CoreGeoBone searchForChildBone(CoreGeoBone parent, String name) {
        if (parent.getName().equals(name)) {
            return parent;
        }
        for (CoreGeoBone coreGeoBone : parent.getChildBones()) {
            if (coreGeoBone.getName().equals(name)) {
                return coreGeoBone;
            }
            CoreGeoBone subChildBone = this.searchForChildBone(coreGeoBone, name);
            if (subChildBone == null) continue;
            return subChildBone;
        }
        return null;
    }
}

