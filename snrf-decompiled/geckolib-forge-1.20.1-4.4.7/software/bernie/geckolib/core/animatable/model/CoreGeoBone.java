/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.animatable.model;

import java.util.List;
import software.bernie.geckolib.core.state.BoneSnapshot;

public interface CoreGeoBone {
    public String getName();

    public CoreGeoBone getParent();

    public float getRotX();

    public float getRotY();

    public float getRotZ();

    public float getPosX();

    public float getPosY();

    public float getPosZ();

    public float getScaleX();

    public float getScaleY();

    public float getScaleZ();

    public void setRotX(float var1);

    public void setRotY(float var1);

    public void setRotZ(float var1);

    default public void updateRotation(float xRot, float yRot, float zRot) {
        this.setRotX(xRot);
        this.setRotY(yRot);
        this.setRotZ(zRot);
    }

    public void setPosX(float var1);

    public void setPosY(float var1);

    public void setPosZ(float var1);

    default public void updatePosition(float posX, float posY, float posZ) {
        this.setPosX(posX);
        this.setPosY(posY);
        this.setPosZ(posZ);
    }

    public void setScaleX(float var1);

    public void setScaleY(float var1);

    public void setScaleZ(float var1);

    default public void updateScale(float scaleX, float scaleY, float scaleZ) {
        this.setScaleX(scaleX);
        this.setScaleY(scaleY);
        this.setScaleZ(scaleZ);
    }

    public void setPivotX(float var1);

    public void setPivotY(float var1);

    public void setPivotZ(float var1);

    default public void updatePivot(float pivotX, float pivotY, float pivotZ) {
        this.setPivotX(pivotX);
        this.setPivotY(pivotY);
        this.setPivotZ(pivotZ);
    }

    public float getPivotX();

    public float getPivotY();

    public float getPivotZ();

    public boolean isHidden();

    public boolean isHidingChildren();

    public void setHidden(boolean var1);

    public void setChildrenHidden(boolean var1);

    public void saveInitialSnapshot();

    public void markScaleAsChanged();

    public void markRotationAsChanged();

    public void markPositionAsChanged();

    public boolean hasScaleChanged();

    public boolean hasRotationChanged();

    public boolean hasPositionChanged();

    public void resetStateChanges();

    public BoneSnapshot getInitialSnapshot();

    public List<? extends CoreGeoBone> getChildBones();

    default public BoneSnapshot saveSnapshot() {
        return new BoneSnapshot(this);
    }
}

