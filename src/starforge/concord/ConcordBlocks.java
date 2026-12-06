package starforge.concord;

import arc.struct.*;
import mindustry.content.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.units.*;
import starforge.core.*;

import static mindustry.type.ItemStack.with;

public class ConcordBlocks{
    public static Block garrison;

    public static void load(){
        garrison = new UnitFactory("garrison"){{
            requirements(Category.units, with(StarforgeItems.ferrite, 60, Items.lead, 30));
            size = 3;
            plans = Seq.with(
                new UnitPlan(ConcordUnits.rifler, 60f * 10f, with(StarforgeItems.ferrite, 30))
            );
        }};
    }
}