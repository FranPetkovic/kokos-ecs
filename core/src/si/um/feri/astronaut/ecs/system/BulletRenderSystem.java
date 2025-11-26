package si.um.feri.astronaut.ecs.system;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.astronaut.common.Mappers;
import si.um.feri.astronaut.ecs.component.BulletComponent;
import si.um.feri.astronaut.ecs.component.PositionComponent;
import si.um.feri.astronaut.ecs.component.DimensionComponent;

public class BulletRenderSystem extends EntitySystem {

    private final ShapeRenderer renderer;
    private final Viewport viewport;

    private final Family FAMILY = Family.all(
            BulletComponent.class,
            PositionComponent.class,
            DimensionComponent.class
    ).get();

    public BulletRenderSystem(ShapeRenderer renderer, Viewport viewport) {
        this.renderer = renderer;
        this.viewport = viewport;
    }

    @Override
    public void update(float deltaTime) {
        ImmutableArray<Entity> bullets = getEngine().getEntitiesFor(FAMILY);

        viewport.apply();
        renderer.setProjectionMatrix(viewport.getCamera().combined);

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(Color.WHITE);

        for (Entity bullet : bullets) {
            PositionComponent pos = Mappers.POSITION.get(bullet);
            DimensionComponent dim = Mappers.DIMENSION.get(bullet);

            float radius = Math.min(dim.width, dim.height) / 2f;

            renderer.circle(
                    pos.x + dim.width / 2f,
                    pos.y + dim.height / 2f,
                    radius
            );
        }

        renderer.end();
    }
}