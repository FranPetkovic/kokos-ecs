package si.um.feri.astronaut.ecs.system;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.math.Intersector;

import si.um.feri.astronaut.common.GameManager;
import si.um.feri.astronaut.common.Mappers;
import si.um.feri.astronaut.ecs.component.AutoComponent;
import si.um.feri.astronaut.ecs.component.PiletinaComponent;
import si.um.feri.astronaut.ecs.component.BoundsComponent;
import si.um.feri.astronaut.ecs.component.KokosComponent;
import si.um.feri.astronaut.ecs.system.passive.SoundSystem;
import si.um.feri.astronaut.ecs.component.BulletComponent;

public class CollisionSystem extends EntitySystem {

    private static final Family ROCKET_FAMILY = Family.all(KokosComponent.class, BoundsComponent.class).get();
    private static final Family ASTEROID_FAMILY = Family.all(AutoComponent.class, BoundsComponent.class).get();
    private static final Family ASTRONAUT_FAMILY = Family.all(PiletinaComponent.class, BoundsComponent.class).get();

    private SoundSystem soundSystem;

    public CollisionSystem() {
    }

    @Override
    public void addedToEngine(Engine engine) {
        soundSystem = engine.getSystem(SoundSystem.class);
    }

    @Override
    public void update(float deltaTime) {
        if (GameManager.INSTANCE.isGameOver()) return;

        ImmutableArray<Entity> rockets = getEngine().getEntitiesFor(ROCKET_FAMILY);
        ImmutableArray<Entity> asteroids = getEngine().getEntitiesFor(ASTEROID_FAMILY);
        ImmutableArray<Entity> astronauts = getEngine().getEntitiesFor(ASTRONAUT_FAMILY);

        for (Entity rocketEntity : rockets) {
            BoundsComponent rocketBounds = Mappers.BOUNDS.get(rocketEntity);

            // check collision with asteroids
            for (Entity asteroidEntity : asteroids) {
                AutoComponent asteroid = Mappers.ASTEROID.get(asteroidEntity);

                if (asteroid.hit) {
                    continue;
                }

                BoundsComponent asteroidBounds = Mappers.BOUNDS.get(asteroidEntity);

                if (Intersector.overlaps(rocketBounds.rectangle, asteroidBounds.rectangle)) {
//                    asteroid.hit = true;
                    GameManager.INSTANCE.damage();
                    soundSystem.pick();
                }
            }

            // check collision with astronauts
            for (Entity astronautEntity : astronauts) {
                PiletinaComponent astronaut = Mappers.ASTRONAUTS.get(astronautEntity);

                if (astronaut.hit) {
                    continue;
                }

                BoundsComponent astronautBounds = Mappers.BOUNDS.get(astronautEntity);

                if (Intersector.overlaps(rocketBounds.rectangle, astronautBounds.rectangle)) {
                    astronaut.hit = true;
                    GameManager.INSTANCE.incResult();
                    soundSystem.pick();
                    getEngine().removeEntity(astronautEntity);
                }
            }
        }
        ImmutableArray<Entity> bullets = getEngine().getEntitiesFor(
                Family.all(BulletComponent.class, BoundsComponent.class).get()
        );

        ImmutableArray<Entity> cars = getEngine().getEntitiesFor(
                Family.all(AutoComponent.class, BoundsComponent.class).get()
        );

        for (int i = 0; i < bullets.size(); i++) {
            Entity bullet = bullets.get(i);
            BoundsComponent bulletBounds = Mappers.BOUNDS.get(bullet);

            for (int j = 0; j < cars.size(); j++) {
                Entity car = cars.get(j);
                BoundsComponent carBounds = Mappers.BOUNDS.get(car);

                if (bulletBounds.rectangle.overlaps(carBounds.rectangle)) {
                    // ako ti ekspložija više ne treba, makni je potpuno
                    getEngine().removeEntity(bullet);
                    getEngine().removeEntity(car);

                    break;
                }            }
        }
    }
}
