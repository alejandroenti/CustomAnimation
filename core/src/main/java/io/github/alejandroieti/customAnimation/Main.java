package io.github.alejandroieti.customAnimation;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {

    private final int FRAME_COLS = 8;

    private SpriteBatch batch;
    private FitViewport viewport;

    private Texture backgroundTexture;
    private Texture walkingAnimationTexture;
    private TextureRegion currentFrame;

    private Animation<TextureRegion> walkingAnimation;

    private float stateTime;

    private float speed;
    private float posX;
    private int dir;
    private int spriteSize;

    @Override
    public void create() {
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 5);

        backgroundTexture = new Texture(Gdx.files.internal("images/background.png"));
        walkingAnimationTexture = new Texture(Gdx.files.internal("images/walking.png"));

        TextureRegion[][] walkingFrames = TextureRegion.split(walkingAnimationTexture,
            walkingAnimationTexture.getWidth() / FRAME_COLS,
            walkingAnimationTexture.getHeight()
            );

        walkingAnimation = new Animation<TextureRegion>(0.1f, walkingFrames[0]);
        stateTime = 0f;

        posX = 0f;
        dir = 1;
        speed = 1.2f;
        spriteSize = 2;
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        input();
        logic();
        draw();
    }

    @Override
    public void dispose() {
        batch.dispose();
        backgroundTexture.dispose();
        walkingAnimationTexture.dispose();
    }

    private void input() {
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            posX += speed * Gdx.graphics.getDeltaTime();
            dir = 1;
        }
        else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            posX -= speed * Gdx.graphics.getDeltaTime();
            dir = -1;
        }
    }

    private void logic() {
        stateTime += Gdx.graphics.getDeltaTime();
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        currentFrame = walkingAnimation.getKeyFrame(stateTime, true);

        batch.begin();

        batch.draw(backgroundTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.draw(frame, posX, 0.2f, spriteSize, spriteSize);

        batch.end();
    }
}
