package moreEnvLib;

import mindustry.mod.ClassMap;
import mindustry.mod.Mod;
import moreEnvLib.world.blocks.environment.*;

public class MoreEnvLib extends Mod{
    public MoreEnvLib() {
        ClassMap.classes.put("LivingTreeBlock", LivingTreeBlock.class);
    }
}
