package com.vale.libgdxandroid;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.vale.libgdxandroid.entities.Player;
import com.vale.libgdxandroid.ui.GameScreen;

import space.earlygrey.shapedrawer.ShapeDrawer;

public class Main extends ApplicationAdapter {
    SpriteBatch batch;
    OrthographicCamera camera;
    ShapeDrawer drawer;

    FitViewport gameViewport;
    ScreenViewport controlsViewport;

    GameScreen gameScreen;
    Player player;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();

        gameViewport = new FitViewport(480, 320, camera);
        camera.position.set(240, 160, 0);
        controlsViewport = new ScreenViewport();

        player = new Player();
        player.instantiate();

        gameScreen = new GameScreen();
        gameScreen.start();

        drawer = new ShapeDrawer(batch, player.getRegion());
    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0, 1);

        // 1- Renderizar jogo
        gameScreen.render(gameViewport, batch, drawer, player);

        // 2- Renderizar controles
        gameScreen.displayControls(controlsViewport, batch);
    }

    @Override
    public void resize(int width, int height) {
        // Dividir tela: 60% jogo, 40% controles
        int gameHeight = (int)(height * 0.6f);
        int controlsHeight = height - gameHeight;

        // Viewport do jogo
        gameViewport.update(width, gameHeight, false);
        gameViewport.setScreenBounds(0, controlsHeight, width, gameHeight);

        // Viewport dos controle
        controlsViewport.update(width, controlsHeight, true);
        controlsViewport.setScreenBounds(0, 0, width, controlsHeight);
    }

    @Override
    public void dispose() {
        batch.dispose();
        gameScreen.dispose();
        player.dispose();
    }
}
