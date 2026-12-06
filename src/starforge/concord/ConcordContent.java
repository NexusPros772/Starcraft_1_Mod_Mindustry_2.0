package starforge.concord;

public class ConcordContent{
    public static void load(){
        ConcordUnits.load();   // units first, the Garrison needs them
        ConcordBlocks.load();
    }
}