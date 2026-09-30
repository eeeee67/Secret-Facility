/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.http.util.Asserts
 */
package com.lowdragmc.shimmer.config;

import com.google.gson.annotations.SerializedName;
import com.lowdragmc.shimmer.config.Check;
import com.lowdragmc.shimmer.config.Light;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.util.Asserts;

public class ItemLight
extends Light
implements Check {
    @SerializedName(value="item_id")
    public String itemName;
    @SerializedName(value="item_tag")
    public String itemTag;

    @Override
    public void check() {
        super.check();
        Asserts.check((StringUtils.isNotEmpty((CharSequence)this.itemName) || StringUtils.isNotEmpty((CharSequence)this.itemTag) ? 1 : 0) != 0, (String)"one of Field item_id ot item_tag must be specified for ItemLight");
    }
}

