package com.vale.libgdxandroid.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.vale.libgdxandroid.entities.Player;

import space.earlygrey.shapedrawer.ShapeDrawer;

public class GameScreen {
    ShapeRenderer shapeRenderer;

    public void start() {
        // TODO mudar para shape drawer
        shapeRenderer = new ShapeRenderer();
    }

    public void render(Viewport viewport, SpriteBatch spriteBatch, ShapeDrawer shapeDrawer, Player player) {
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        // DEBUG DA METADE SUPERIOR
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLUE);
        shapeRenderer.rect(0, 0, 480, 320);
        shapeRenderer.end();

        spriteBatch.begin();
        // TODO desenhar personagem, inimigo, mapa
        player.draw(shapeDrawer);
        spriteBatch.end();

        // DEBUG DE BORDAS
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.rect(0, 0, 480, 320);
        shapeRenderer.end();
    }

    public void displayControls(Viewport viewport, SpriteBatch spriteBatch) {
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        float width = viewport.getWorldWidth();
        float height = viewport.getWorldHeight();

        // DEBUG DA METADE INFERIOR
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.GRAY);
        shapeRenderer.rect(0, 0, width, height);
        shapeRenderer.end();

        // TODO desenhar controles

        // DEBUG DE BORDAS
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.rect(0, 0, width, height);
        shapeRenderer.end();
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}
