/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 *  net.minecraft.util.GsonHelper
 */
package software.bernie.geckolib.loading.json.raw;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import javax.annotation.Nullable;
import net.minecraft.util.GsonHelper;
import software.bernie.geckolib.util.JsonUtil;

public record ModelProperties(@Nullable Boolean animationArmsDown, @Nullable Boolean animationArmsOutFront, @Nullable Boolean animationDontShowArmor, @Nullable Boolean animationInvertedCrouch, @Nullable Boolean animationNoHeadBob, @Nullable Boolean animationSingleArmAnimation, @Nullable Boolean animationSingleLegAnimation, @Nullable Boolean animationStationaryLegs, @Nullable Boolean animationStatueOfLibertyArms, @Nullable Boolean animationUpsideDown, @Nullable String identifier, @Nullable Boolean preserveModelPose, double textureHeight, double textureWidth, @Nullable Double visibleBoundsHeight, double[] visibleBoundsOffset, @Nullable Double visibleBoundsWidth) {
    public static JsonDeserializer<ModelProperties> deserializer() throws JsonParseException {
        return (json, type, context) -> {
            JsonObject obj = json.getAsJsonObject();
            Boolean animationArmsDown = JsonUtil.getOptionalBoolean(obj, "animationArmsDown");
            Boolean animationArmsOutFront = JsonUtil.getOptionalBoolean(obj, "animationArmsOutFront");
            Boolean animationDontShowArmor = JsonUtil.getOptionalBoolean(obj, "animationDontShowArmor");
            Boolean animationInvertedCrouch = JsonUtil.getOptionalBoolean(obj, "animationInvertedCrouch");
            Boolean animationNoHeadBob = JsonUtil.getOptionalBoolean(obj, "animationNoHeadBob");
            Boolean animationSingleArmAnimation = JsonUtil.getOptionalBoolean(obj, "animationSingleArmAnimation");
            Boolean animationSingleLegAnimation = JsonUtil.getOptionalBoolean(obj, "animationSingleLegAnimation");
            Boolean animationStationaryLegs = JsonUtil.getOptionalBoolean(obj, "animationStationaryLegs");
            Boolean animationStatueOfLibertyArms = JsonUtil.getOptionalBoolean(obj, "animationStatueOfLibertyArms");
            Boolean animationUpsideDown = JsonUtil.getOptionalBoolean(obj, "animationUpsideDown");
            String identifier = GsonHelper.m_13851_((JsonObject)obj, (String)"identifier", null);
            Boolean preserveModelPose = JsonUtil.getOptionalBoolean(obj, "preserve_model_pose");
            double textureHeight = GsonHelper.m_144784_((JsonObject)obj, (String)"texture_height");
            double textureWidth = GsonHelper.m_144784_((JsonObject)obj, (String)"texture_width");
            Double visibleBoundsHeight = JsonUtil.getOptionalDouble(obj, "visible_bounds_height");
            double[] visibleBoundsOffset = JsonUtil.jsonArrayToDoubleArray(GsonHelper.m_13832_((JsonObject)obj, (String)"visible_bounds_offset", null));
            Double visibleBoundsWidth = JsonUtil.getOptionalDouble(obj, "visible_bounds_width");
            return new ModelProperties(animationArmsDown, animationArmsOutFront, animationDontShowArmor, animationInvertedCrouch, animationNoHeadBob, animationSingleArmAnimation, animationSingleLegAnimation, animationStationaryLegs, animationStatueOfLibertyArms, animationUpsideDown, identifier, preserveModelPose, textureHeight, textureWidth, visibleBoundsHeight, visibleBoundsOffset, visibleBoundsWidth);
        };
    }
}

