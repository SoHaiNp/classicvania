package com.vale.libgdxandroid.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import space.earlygrey.shapedrawer.ShapeDrawer;

public class Player {
    Pixmap pixmap;
    Texture texture;
    TextureRegion region;

    private float x;
    private float y;

    public void instantiate () {
        // Vai para RAM
        pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.RED);
        pixmap.drawPixel(0, 0);

        // Vai para GPU (VRAM)
        texture = new Texture(pixmap);
        // Libera a RAM
        pixmap.dispose();


        region = new TextureRegion(texture, 0, 0, 1, 1);
    }

    public void draw (ShapeDrawer drawer) {
        drawer.setColor(Color.RED);
        drawer.rectangle(10, 10, 50, 80);
    }

    public TextureRegion getRegion () {
        return this.region;
    }

    public void dispose() {
        texture.dispose();
    }
}
