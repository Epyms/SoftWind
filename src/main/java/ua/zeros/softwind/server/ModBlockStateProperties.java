package ua.zeros.softwind.server;

import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.enums.PotentSulfurState;

public class ModBlockStateProperties {
    public static final BooleanProperty VILLAGER = BooleanProperty.create("villager");
    public static final BooleanProperty SWEET_BERRY_BUSH_GROWN = BooleanProperty.create("grown");
    public static final BooleanProperty DO_VINES_SPREAD = BooleanProperty.create("can_spread");

    public static final BooleanProperty INFINITY_SPAWNER = BooleanProperty.create("infinity_spawner");
    public static final BooleanProperty CAGE_BOX_PACKED = BooleanProperty.create("packed");

    public static final BooleanProperty HAS_SEEDS = BooleanProperty.create("has_seeds");
    public static final BooleanProperty TOP = BooleanProperty.create("top");

    public static final BooleanProperty COLUMN_TOP = BooleanProperty.create("column_top");
    public static final BooleanProperty COLUMN_BOTTOM = BooleanProperty.create("column_bottom");

    public static final EnumProperty<FluidLoggedType> FLUIDLOGGED = EnumProperty.create("fluidlogged", FluidLoggedType.class);
    public static final EnumProperty<PotentSulfurState> POTENT_SULFUR_STATE = EnumProperty.create("potent_sulfur_state", PotentSulfurState.class);
}
