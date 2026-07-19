package moe.qbyte.proxies.api.filtering;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemResource;

import org.jspecify.annotations.NonNull;

public class ItemHandlerFluidFilter implements IConfigurableFilter<FluidResource> {
    private final ResourceHandler<ItemResource> handler;
    private final FilterSettings filterSettings;

    public ItemHandlerFluidFilter(@NonNull ResourceHandler<ItemResource> handler) {
        this(handler, new FilterSettings());
    }
    public ItemHandlerFluidFilter(@NonNull ResourceHandler<ItemResource> handler, @NonNull FilterSettings filterSettings) {
        this.handler = handler;
        this.filterSettings = filterSettings;
    }

    @Override
    public boolean test(@NonNull FluidResource resource) {
        NonNullList<FluidResource> filterFluids = getAllFluidsFromItemHandler(this.handler);
        for(FluidResource filterFluid : filterFluids){
            boolean hit = this.filterSettings.isIgnoreNBT() ? resource.getFluid() == filterFluid.getFluid() : resource.equals(filterFluid);
            if(hit)
                return this.filterSettings.isWhitelist();
        }
        return !this.filterSettings.isWhitelist();
    }

    private static NonNullList<FluidResource> getAllFluidsFromItemHandler(ResourceHandler<ItemResource> handler){
        NonNullList<FluidResource> ret = NonNullList.create();
        for(int i = 0; i < handler.size(); i++){
            ItemResource itemResource = handler.getResource(i);
            if(itemResource.isEmpty())
                continue;

            ItemStack stack = itemResource.toStack();
            final ResourceHandler<FluidResource> fluidHandler = stack.getCapability(Capabilities.Fluid.ITEM, ItemAccess.forStack(stack));
            if(fluidHandler != null) {
                for(int tank = 0; tank < fluidHandler.size(); tank++){
                    FluidResource fluidInTank = fluidHandler.getResource(tank);
                    if(!fluidInTank.isEmpty()){
                        ret.add(fluidInTank);
                    }
                }
            } else if(stack.getItem() instanceof BucketItem bucket && bucket.content != Fluids.EMPTY) {
                ret.add(FluidResource.of(bucket.content));
            }
        }
        return ret;
    }

    @Override
    public FilterSettings getFilterSettings(){
        return this.filterSettings;
    }
}
