package starforge.core;

import arc.graphics.*;
import mindustry.type.*;

public class StarforgeItems{
    public static Item ferrite, ionite;

    public static void load(){
        ferrite = new Item("ferrite", Color.valueOf("8a9bb0")){{
            hardness = 1;
            cost = 0.6f;
        }};

        ionite = new Item("ionite", Color.valueOf("4fd6e8")){{
            hardness = 2;
            cost = 1f;
        }};
    }
}