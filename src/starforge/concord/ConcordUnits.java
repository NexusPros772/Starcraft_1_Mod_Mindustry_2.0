package starforge.concord;

import mindustry.content.*;
import mindustry.entities.bullet.*;
import mindustry.gen.*;
import mindustry.type.*;

public class ConcordUnits{
    public static UnitType rifler;

    public static void load(){
        rifler = new UnitType("rifler"){{
            constructor = MechUnit::create;
            speed = 0.5f;
            hitSize = 8f;
            health = 130f;

            weapons.add(new Weapon("rifler-gun"){{
                reload = 12f;
                x = 4f;
                y = 1f;
                top = false;
                ejectEffect = Fx.casing1;
                bullet = new BasicBulletType(2.5f, 9f){{
                    width = 7f;
                    height = 9f;
                    lifetime = 60f;
                }};
            }});
        }};
    }
}