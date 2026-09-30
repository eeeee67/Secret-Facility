/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.electronwill.nightconfig.core.Config
 *  com.electronwill.nightconfig.core.ConfigSpec
 *  com.electronwill.nightconfig.core.file.CommentedFileConfig
 *  net.minecraftforge.fml.loading.FMLPaths
 */
package malte0811.ferritecore.mixin.platform;

import com.electronwill.nightconfig.core.Config;
import com.electronwill.nightconfig.core.ConfigSpec;
import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import java.nio.file.Path;
import java.util.List;
import malte0811.ferritecore.mixin.config.FerriteConfig;
import net.minecraftforge.fml.loading.FMLPaths;

public class ConfigFileHandler {
    public static void finish(List<FerriteConfig.Option> options) {
        ConfigSpec spec = new ConfigSpec();
        for (FerriteConfig.Option o : options) {
            spec.define(o.getName(), (Object)o.getDefaultValue());
        }
        CommentedFileConfig configData = ConfigFileHandler.read(FMLPaths.CONFIGDIR.get().resolve("ferritecore-mixin.toml"));
        for (FerriteConfig.Option o : options) {
            configData.setComment(o.getName(), o.getComment());
        }
        spec.correct((Config)configData);
        configData.save();
        for (FerriteConfig.Option o : options) {
            o.set(arg_0 -> ((CommentedFileConfig)configData).get(arg_0));
        }
    }

    private static CommentedFileConfig read(Path configPath) {
        CommentedFileConfig configData = (CommentedFileConfig)CommentedFileConfig.builder((Path)configPath).sync().preserveInsertionOrder().build();
        configData.load();
        return configData;
    }
}

