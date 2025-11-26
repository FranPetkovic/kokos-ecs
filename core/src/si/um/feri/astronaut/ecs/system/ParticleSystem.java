package si.um.feri.astronaut.ecs.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.astronaut.common.Mappers;
import si.um.feri.astronaut.ecs.component.DimensionComponent;
import si.um.feri.astronaut.ecs.component.MovementComponentXYR;
import si.um.feri.astronaut.ecs.component.ParticleComponent;
import si.um.feri.astronaut.ecs.component.PositionComponent;

public class ParticleSystem extends EntitySystem {

    private static final Family FAMILY = Family.all(
            ParticleComponent.class,
            PositionComponent.class,
            DimensionComponent.class,
            MovementComponentXYR.class
    ).get();

    private final ShapeRenderer renderer;
    private final Viewport viewport;

    public ParticleSystem(ShapeRenderer renderer, Viewport viewport) {
        this.renderer = renderer;
        this.viewport = viewport;
    }

    @Override
    public void update(float deltaTime) {
        ImmutableArray<Entity> particles = getEngine().getEntitiesFor(FAMILY);

        viewport.apply();
        renderer.setProjectionMatrix(viewport.getCamera().combined);

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(Color.ORANGE);

        for (Entity e : particles) {

            ParticleComponent p = Mappers.PARTICLE.get(e);
            PositionComponent pos = Mappers.POSITION.get(e);
            DimensionComponent dim = Mappers.DIMENSION.get(e);
            MovementComponentXYR mov = Mappers.MOVEMENT.get(e);

            // update life
            p.life -= deltaTime;
            if (p.life <= 0) {
                getEngine().removeEntity(e);
                continue;
            }

            // movement
            pos.x += mov.xSpeed * deltaTime;
            pos.y += mov.ySpeed * deltaTime;

            // shrink over time
            float progress = p.life / p.maxLife;
            float radius = (dim.width / 2f) * progress;

            renderer.circle(
                    pos.x + dim.width / 2f,
                    pos.y + dim.height / 2f,
                    radius
            );
        }

        renderer.end();
    }
}