package moe.qbyte.proxies.api.mergers;

import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Combines several {@link EnergyHandler}s into one; the item and fluid
 * counterparts are covered by NeoForge's CombinedResourceHandler.
 */
public class MergerEnergyHandler implements EnergyHandler {
    public final List<EnergyHandler> handlers = new ArrayList<>();

    public MergerEnergyHandler(EnergyHandler... handlers) {
        this(Arrays.asList(handlers));
    }

    public MergerEnergyHandler(List<EnergyHandler> handlers) {
        //flattening for optimization
        for(EnergyHandler handler:handlers){
            if(handler instanceof MergerEnergyHandler merger)
                this.handlers.addAll(merger.handlers);
            else
                this.handlers.add(handler);
        }
    }

    @Override
    public long getAmountAsLong() {
        long sum = 0;
        for(EnergyHandler h:handlers)
            sum += h.getAmountAsLong();
        return sum;
    }

    @Override
    public long getCapacityAsLong() {
        long sum = 0;
        for(EnergyHandler h:handlers)
            sum += h.getCapacityAsLong();
        return sum;
    }

    @Override
    public int insert(int amount, TransactionContext transaction) {
        int inserted = 0;
        for(EnergyHandler h:handlers){
            inserted += h.insert(amount-inserted, transaction);
            if(inserted == amount)
                break;
        }
        return inserted;
    }

    @Override
    public int extract(int amount, TransactionContext transaction) {
        int extracted = 0;
        for(EnergyHandler h:handlers){
            extracted += h.extract(amount-extracted, transaction);
            if(extracted == amount)
                break;
        }
        return extracted;
    }
}
