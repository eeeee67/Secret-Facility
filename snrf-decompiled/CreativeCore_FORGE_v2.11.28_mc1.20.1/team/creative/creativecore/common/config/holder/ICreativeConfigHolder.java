/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package team.creative.creativecore.common.config.holder;

import com.google.gson.JsonObject;
import java.util.Collection;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.api.IConfigObject;
import team.creative.creativecore.common.config.holder.ConfigKey;
import team.creative.creativecore.common.config.sync.ConfigSynchronization;

public interface ICreativeConfigHolder
extends IConfigObject {
    public ICreativeConfigHolder parent();

    default public String getName() {
        return this.path()[this.path().length - 1];
    }

    public String[] path();

    public Collection<? extends ConfigKey> fields();

    public Collection<String> names();

    public Object get(String var1);

    public ConfigKey getField(String var1);

    public void load(boolean var1, boolean var2, JsonObject var3, Side var4);

    public JsonObject save(boolean var1, boolean var2, Side var3);

    public boolean isEmpty(Side var1);

    public boolean isEmptyWithoutForce(Side var1);

    public ConfigSynchronization synchronization();

    public void configured(Side var1);
}

