package ua.zeros.softwind.item.capability;

import net.minecraft.util.Mth;
import ua.zeros.softwind.item.BubblesGunItem;

public class BubbleGunCapability {
    private int fuel = BubblesGunItem.MAX_FUEL;

    public int getFuel() {
        return this.fuel;
    }

    public void setFuel(int fuel) {
        this.fuel = fuel;
    }

    public void reduceFuel(int amount) {
        this.fuel = Mth.clamp(this.fuel + amount, 0, BubblesGunItem.MAX_FUEL);
    }

    public boolean isEmpty() {
        return this.fuel <= 0;
    }
}
