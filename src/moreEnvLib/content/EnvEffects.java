package moreEnvLib.content;

import arc.graphics.g2d.Draw;
import arc.math.Rand;
import arc.math.geom.Vec2;
import mindustry.entities.Effect;
import mindustry.graphics.Layer;
// import minedusty.graphics.EnvPalette;

import static arc.Core.atlas;
import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.lineAngle;
import static arc.graphics.g2d.Lines.stroke;
import static arc.math.Angles.randLenVectors;

public class EnvEffects {

    public static final Rand rand = new Rand();
    public static final Vec2 v = new Vec2();

    public static final Effect

        fallingLeaves = new Effect(450f, 150f, e ->{
        color(e.color, e.color, e.fslope());
        alpha(e.fslope() * 3f);

        float drift = -20f * e.fin() * 4f;
        randLenVectors(e.id, 1, 30f + e.finpow() * 40f, (x, y) -> {
            Draw.rect(atlas.find("more-env-lib-tree-prop3"), e.x + x + drift, e.y + y + drift, 16f, 16f, e.fin() * 360f);
        });
    }).layer(Layer.darkness + 1);
}