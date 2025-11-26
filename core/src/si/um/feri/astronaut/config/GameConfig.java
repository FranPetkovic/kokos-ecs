package si.um.feri.astronaut.config;

public class GameConfig {

    public static final float ROCKET_WIDTH = 48f;
    public static final float ROCKET_HEIGHT = 64f;
    public static final float MAX_ROCKET_X_SPEED = 64f * 4;

    public static final float ASTEROID_WIDTH = 100f;
    public static final float ASTEROID_HEIGHT = 100f;
    public static final float ASTEROID_SPAWN_TIME = 1;
    public static final float ASTEROID_SPEED_X_MIN = 3f;

    public static final float ASTRONAUT_SIZE = 48f;
    public static final float ASTRONAUT_SPAWN_TIME = 0.6f;

    public static float WIDTH = 500f;
    public static float HEIGHT = 800f;

    public static final float BULLET_WIDTH = 16f;
    public static final float BULLET_HEIGHT = 32f;
    public static final float BULLET_SPEED_Y = 3f * 6;

    private GameConfig() {
    }
}
