package betterwithmods.library.core;

import betterwithmods.library.core.mixin.BWMixins;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

import java.util.Map;

@IFMLLoadingPlugin.SortingIndex(2000)
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.TransformerExclusions({"betterwithmods.library.core"})
public class LoadingPlugin implements IFMLLoadingPlugin {

    @Override
    public String[] getASMTransformerClass() {
        return new String[]{ ClassTransformer.class.getName() };
    }

    @Override
    public String getModContainerClass() {
        return null;
    }

    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
        // called after all coremods are constructed, so any mixin provider is on the classpath by now
        if (BWMixins.enabled())
            BWMixins.Loader.load();
    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }

}
