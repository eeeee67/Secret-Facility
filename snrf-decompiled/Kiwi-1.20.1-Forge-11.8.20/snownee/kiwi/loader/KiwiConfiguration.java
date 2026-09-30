/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package snownee.kiwi.loader;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import snownee.kiwi.KiwiAnnotationData;

public class KiwiConfiguration {
    @SerializedName(value="Optional")
    public List<KiwiAnnotationData> optionals = List.of();
    @SerializedName(value="LoadingCondition")
    public List<KiwiAnnotationData> conditions = List.of();
    @SerializedName(value="KiwiModule")
    public List<KiwiAnnotationData> modules = List.of();
    @SerializedName(value="KiwiPacket")
    public List<KiwiAnnotationData> packets = List.of();
    @SerializedName(value="KiwiConfig")
    public List<KiwiAnnotationData> configs = List.of();
}

