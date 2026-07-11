package moe.qbyte.proxies.api.mergers;

import net.neoforged.neoforge.capabilities.BlockCapability;

import java.util.HashMap;

public class MergerFunctionMap extends HashMap<BlockCapability<?, ?>, IMergerFunction<?>> {
    public <T> IMergerFunction<T> getMergerFunction(BlockCapability<T, ?> capability){
        //noinspection unchecked
        return (IMergerFunction<T>) this.get(capability);
    }

    public <T> void putMergerFunction(BlockCapability<T, ?> capability, IMergerFunction<T> mergerFunction){
        this.put(capability,mergerFunction);
    }
}
