package starforge;

import arc.util.*;
import mindustry.mod.*;

public class StarforgeMod extends Mod{

    public StarforgeMod(){
        Log.info("Starforge: constructor loaded.");
    }

    @Override
    public void loadContent(){
        Log.info("Starforge: loading content.");
        // Faction loaders (Concord, Swarm, Auralis) will be called from here later.
    }
}