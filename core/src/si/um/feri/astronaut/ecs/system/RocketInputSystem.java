package si.um.feri.astronaut.ecs.system;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import si.um.feri.astronaut.common.Mappers;
import si.um.feri.astronaut.config.GameConfig;
import si.um.feri.astronaut.ecs.component.MovementComponentXYR;
import si.um.feri.astronaut.ecs.component.PositionComponent;
import si.um.feri.astronaut.ecs.component.KokosComponent;
import si.um.feri.astronaut.ecs.system.passive.EntityFactorySystem;

public class RocketInputSystem extends IteratingSystem {

    private static final Family FAMILY = Family.all(
            KokosComponent.class,
            MovementComponentXYR.class,
            PositionComponent.class
    ).get();

    private EntityFactorySystem entityFactory;

    public RocketInputSystem() {
        super(FAMILY);
    }

    @Override
    public void addedToEngine(Engine engine) {
        super.addedToEngine(engine);
        // dohvatimo factory koji stvara entitete (raketa, asteroid, astronaut, metak...)
        entityFactory = engine.getSystem(EntityFactorySystem.class);
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime) {
        MovementComponentXYR movement = Mappers.MOVEMENT.get(entity);
        PositionComponent position = Mappers.POSITION.get(entity);

        // reset x brzine, pa je postavimo ovisno o inputu
        movement.xSpeed = 0f;

        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            movement.xSpeed = GameConfig.MAX_ROCKET_X_SPEED * deltaTime;
        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            movement.xSpeed = -GameConfig.MAX_ROCKET_X_SPEED * deltaTime;
        }

        // pucanje na SPACE – stvori novi metak iz rakete
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            // pozicioniramo metak da izlazi iz "vrha" rakete, centriran po x osi
            float bulletX = position.x
                    + GameConfig.ROCKET_WIDTH / 2f
                    - GameConfig.BULLET_WIDTH / 2f;

            float bulletY = position.y + GameConfig.ROCKET_HEIGHT;

            entityFactory.createBullet(bulletX, bulletY);
        }
    }
}