package com.ragdollslife.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;

public class RagdollsLife extends ApplicationAdapter {

    private WorldManager world;

    @Override
    public void create() {
        Gdx.app.log("Ragdolls Life", "Game Started!");

        Gdx.gl.glEnable(GL20.GL_DEPTH_TEST);

        world = new WorldManager();
        world.create();
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.5f, 0.7f, 0.9f, 1f);

        Gdx.gl.glClear(
            GL20.GL_COLOR_BUFFER_BIT |
            GL20.GL_DEPTH_BUFFER_BIT
        );

        world.render();
    }

    @Override
    public void dispose() {
        if (world != null) {
            world.dispose();
        }
    }
}
