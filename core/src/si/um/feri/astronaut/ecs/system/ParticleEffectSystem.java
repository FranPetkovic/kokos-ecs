package si.um.feri.astronaut.ecs.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.astronaut.common.Mappers;
import si.um.feri.astronaut.ecs.component.ParticleEffectComponent;
import si.um.feri.astronaut.ecs.component.PositionComponent;

public class ParticleEffectSystem extends EntitySystem {

    private static final Family FAMILY = Family.all(
            ParticleEffectComponent.class,
            PositionComponent.class
    ).get();

    private final SpriteBatch batch;
    private final Viewport viewport;

    public ParticleEffectSystem(SpriteBatch batch, Viewport viewport) {
        this.batch = batch;
        this.viewport = viewport;
    }

    @Override
    public void update(float deltaTime) {
        Gdx.app.log("PFX", "update() called");

        ImmutableArray<Entity> entities = getEngine().getEntitiesFor(FAMILY);

        Gdx.app.log("PFX", "Active particle entities: " + entities.size());

        if (entities.size() == 0) return;

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();

        for (int i = 0; i < entities.size(); i++) {
            Entity e = entities.get(i);

            ParticleEffectComponent pe = Mappers.PARTICLE_EFFECT.get(e);
            PositionComponent pos = Mappers.POSITION.get(e);

            if (pe.effect == null) {
                Gdx.app.log("PFX", "Entity " + i + " has NULL effect!");
                continue;
            }

            pe.effect.setPosition(
                    pos.x + pe.offsetX,
                    pos.y + pe.offsetY
            );

            pe.effect.update(deltaTime);
            pe.effect.draw(batch);
        }

        batch.end();
    }
}