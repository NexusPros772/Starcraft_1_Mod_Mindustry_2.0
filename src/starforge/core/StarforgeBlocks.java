package starforge.core;

import mindustry.world.*;
import mindustry.world.blocks.environment.*;

public class StarforgeBlocks{
    public static Block oreFerrite;

    public static void load(){
        oreFerrite = new OreBlock("ore-ferrite", StarforgeItems.ferrite){{
            oreDefault = true;
            oreThreshold = 0.81f;
            oreScale = 23.47619f;
        }};
    }
}