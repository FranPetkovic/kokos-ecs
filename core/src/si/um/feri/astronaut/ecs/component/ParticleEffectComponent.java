package si.um.feri.astronaut.ecs.component;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;

public class ParticleEffectComponent implements Component {

    public ParticleEffect effect;
    public float offsetX;
    public float offsetY;
}