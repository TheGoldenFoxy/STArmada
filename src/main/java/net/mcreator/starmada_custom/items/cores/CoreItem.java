package net.mcreator.starmada_custom.items.cores;

import net.minecraft.world.item.Item;

public class CoreItem extends Item {
    protected final int coreGeneration;
    protected final int coreMaxEnergy;
    protected final int coreColour;

    public CoreItem(Properties properties, int coreGeneration, int coreMaxEnergy, int coreColour) {
        super(properties);

        this.coreGeneration = coreGeneration;
        this.coreMaxEnergy = coreMaxEnergy;
        this.coreColour = coreColour;
    }

    public int getCoreGeneration() {
        return coreGeneration;
    }

    public int getCoreMaxEnergy() {
        return coreMaxEnergy;
    }

    public int getCoreColour() {
        return coreColour;
    }
}