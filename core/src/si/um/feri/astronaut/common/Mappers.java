package si.um.feri.astronaut.common;

import com.badlogic.ashley.core.ComponentMapper;

import si.um.feri.astronaut.ecs.component.AutoComponent;
import si.um.feri.astronaut.ecs.component.PiletinaComponent;
import si.um.feri.astronaut.ecs.component.BoundsComponent;
import si.um.feri.astronaut.ecs.component.DimensionComponent;
import si.um.feri.astronaut.ecs.component.MovementComponentXYR;
import si.um.feri.astronaut.ecs.component.ParticleComponent;
import si.um.feri.astronaut.ecs.component.ParticleEffectComponent;
import si.um.feri.astronaut.ecs.component.PositionComponent;
import si.um.feri.astronaut.ecs.component.KokosComponent;
import si.um.feri.astronaut.ecs.component.TextureComponent;
import si.um.feri.astronaut.ecs.component.ZOrderComponent;

//TODO Explain how Mappers work (see ComponentMapper and Entity implementation)
public final class Mappers {

    public static final ComponentMapper<AutoComponent> ASTEROID =
            ComponentMapper.getFor(AutoComponent.class);

    public static final ComponentMapper<PiletinaComponent> ASTRONAUTS =
            ComponentMapper.getFor(PiletinaComponent.class);

    public static final ComponentMapper<BoundsComponent> BOUNDS =
            ComponentMapper.getFor(BoundsComponent.class);

    public static final ComponentMapper<DimensionComponent> DIMENSION =
            ComponentMapper.getFor(DimensionComponent.class);

    public static final ComponentMapper<MovementComponentXYR> MOVEMENT =
            ComponentMapper.getFor(MovementComponentXYR.class);

    public static final ComponentMapper<PositionComponent> POSITION =
            ComponentMapper.getFor(PositionComponent.class);

    public static final ComponentMapper<KokosComponent> ROCKET =
            ComponentMapper.getFor(KokosComponent.class);

    public static final ComponentMapper<TextureComponent> TEXTURE =
            ComponentMapper.getFor(TextureComponent.class);

    public static final ComponentMapper<ZOrderComponent> Z_ORDER =
            ComponentMapper.getFor(ZOrderComponent.class);

    public static final ComponentMapper<ParticleComponent> PARTICLE =
            ComponentMapper.getFor(ParticleComponent.class);
    public static final ComponentMapper<ParticleEffectComponent> PARTICLE_EFFECT =
            ComponentMapper.getFor(ParticleEffectComponent.class);
    private Mappers() {
    }
}
