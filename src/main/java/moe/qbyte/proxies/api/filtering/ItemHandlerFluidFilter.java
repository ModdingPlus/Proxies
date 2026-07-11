package moe.qbyte.proxies.api.filtering;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import net.neoforged.neoforge.items.IItemHandler;

import javax.annotation.Nonnull;

public class ItemHandlerFluidFilter implements IConfigurableFilter<FluidStack> {
    private IItemHandler handler;
    private FilterSettings filterSettings;

    public ItemHandlerFluidFilter(@Nonnull IItemHandler handler) {
        this.handler = handler;
        this.filterSettings = new FilterSettings();
    }
    public ItemHandlerFluidFilter(@Nonnull IItemHandler handler, @Nonnull FilterSettings filterSettings) {
        this.handler = handler;
        this.filterSettings = filterSettings;
    }

    @Override
    public boolean test(@Nonnull FluidStack stack) {
        NonNullList<FluidStack> filterStacks = getAllFluidStacksFromItemHandler(handler, false);
        for(FluidStack filterStack : filterStacks){
            boolean hit = this.filterSettings.isIgnoreNBT() ? stack.getFluid() == filterStack.getFluid() : FluidStack.isSameFluidSameComponents(stack, filterStack);
            if(hit)
                return this.filterSettings.isWhitelist();
        }
        return !this.filterSettings.isWhitelist();
    }

    private static NonNullList<FluidStack> getAllFluidStacksFromItemHandler(IItemHandler handler, boolean includeEmptyStacks){
        NonNullList<FluidStack> ret = NonNullList.create();
        for(int i=0; i < handler.getSlots(); i++){
            ItemStack stack = handler.getStackInSlot(i);

            if(!stack.isEmpty()) {
                final IFluidHandlerItem fluidHandler = stack.getCapability(Capabilities.FluidHandler.ITEM);
                if(fluidHandler != null) {
                    for(int tank=0; tank<fluidHandler.getTanks(); tank++){
                        FluidStack fluidInTank = fluidHandler.getFluidInTank(tank);
                        if(!fluidInTank.isEmpty()){
                            ret.add(fluidInTank);
                        }else if(includeEmptyStacks) {
                            ret.add(FluidStack.EMPTY);
                        }
                    }
                } else if(stack.getItem() instanceof BucketItem bucket) {
                    Fluid bucketFluid = bucket.content;
                    if (bucketFluid != Fluids.EMPTY) {
                        ret.add(new FluidStack(bucketFluid, 1000));
                    } else if(includeEmptyStacks) {
                        ret.add(FluidStack.EMPTY);
                    }
                }
            }else if(includeEmptyStacks){
                ret.add(FluidStack.EMPTY);
            }
        }
        return ret;
    }

    @Override
    public FilterSettings getFilterSettings(){
        return this.filterSettings;
    }
}
