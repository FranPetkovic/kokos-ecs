package si.um.feri.astronaut.ecs.system;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.astronaut.common.Mappers;
import si.um.feri.astronaut.ecs.component.BackgroundComponent;

public class BackgroundRenderSystem extends EntitySystem {

    private final SpriteBatch batch;
    private final Viewport viewport;

    private Entity background;

    public BackgroundRenderSystem(SpriteBatch batch, Viewport viewport) {
        this.batch = batch;
        this.viewport = viewport;
    }

    @Override
    public void addedToEngine(Engine engine) {
        // Uvijek postoji samo jedan background entity
        background = engine.getEntitiesFor(com.badlogic.ashley.core.Family.all(
                BackgroundComponent.class
        ).get()).first();
    }

    @Override
    public void update(float deltaTime) {
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();
        batch.draw(
                Mappers.TEXTURE.get(background).region,
                0, 0,
                viewport.getWorldWidth(),
                viewport.getWorldHeight()
        );
        batch.end();
    }
}