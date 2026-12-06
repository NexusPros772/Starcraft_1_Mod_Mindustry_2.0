package starforge;

import arc.util.*;
import mindustry.mod.*;
import starforge.concord.*;
import starforge.core.*;

public class StarforgeMod extends Mod{

    public StarforgeMod(){
        Log.info("Starforge: constructor loaded.");
    }

    @Override
    public void loadContent(){
        Log.info("Starforge: loading content.");
        StarforgeItems.load();
        StarforgeBlocks.load();
        ConcordContent.load();
    }
}