package moe.qbyte.proxies.api.filtering;

import net.neoforged.neoforge.transfer.DelegatingResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.resource.Resource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

/**
 * Wraps a target {@link ResourceHandler} and lets a {@link IFilter} veto
 * inserts and extracts; replaces the pre-transfer-API item and fluid
 * wrapper pair, which this class covers with one generic implementation.
 */
public class FilteredResourceHandlerWrapper<T extends Resource> extends DelegatingResourceHandler<T> {
    private final IFilter<T> filter;

    public FilteredResourceHandlerWrapper(IFilter<T> filter, ResourceHandler<T> target) {
        super(target);
        this.filter = filter;
    }

    @Override
    public boolean isValid(int index, T resource) {
        if (resource.isEmpty())
            return true;
        return this.filter.test(resource) && super.isValid(index, resource);
    }

    @Override
    public long getCapacityAsLong(int index, T resource) {
        // contract: capacity is 0 for resources that are not valid here
        if (!resource.isEmpty() && !this.filter.test(resource))
            return 0;
        return super.getCapacityAsLong(index, resource);
    }

    @Override
    public int insert(int index, T resource, int amount, TransactionContext transaction) {
        return this.filter.test(resource) ? super.insert(index, resource, amount, transaction) : 0;
    }

    @Override
    public int insert(T resource, int amount, TransactionContext transaction) {
        return this.filter.test(resource) ? super.insert(resource, amount, transaction) : 0;
    }

    @Override
    public int extract(int index, T resource, int amount, TransactionContext transaction) {
        return this.filter.test(resource) ? super.extract(index, resource, amount, transaction) : 0;
    }

    @Override
    public int extract(T resource, int amount, TransactionContext transaction) {
        return this.filter.test(resource) ? super.extract(resource, amount, transaction) : 0;
    }
}
