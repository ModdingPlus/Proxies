package moe.qbyte.proxies.api.filtering;

import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

import org.jspecify.annotations.NonNull;

public class ItemHandlerItemFilter implements IConfigurableFilter<ItemResource> {
    private final ResourceHandler<ItemResource> handler;
    private final FilterSettings filterSettings;

    public ItemHandlerItemFilter(@NonNull ResourceHandler<ItemResource> handler) {
        this(handler, new FilterSettings());
    }
    public ItemHandlerItemFilter(@NonNull ResourceHandler<ItemResource> handler, @NonNull FilterSettings filterSettings) {
        this.handler = handler;
        this.filterSettings = filterSettings;
    }

    @Override
    public boolean test(@NonNull ItemResource resource) {
        for(int i = 0; i < this.handler.size(); i++){
            ItemResource filterResource = this.handler.getResource(i);
            if(filterResource.isEmpty())
                continue;
            // ItemResource equality is item + component patch, matching the old
            // isSameItemSameComponents check; "ignore NBT" compares the item only
            boolean hit = this.filterSettings.isIgnoreNBT() ? resource.getItem()==filterResource.getItem() : resource.equals(filterResource);
            if(hit)
                return this.filterSettings.isWhitelist();
        }
        return !this.filterSettings.isWhitelist();
    }

    @Override
    public FilterSettings getFilterSettings(){
        return this.filterSettings;
    }
}
