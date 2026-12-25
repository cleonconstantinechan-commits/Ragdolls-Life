package com.ragdollslife.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;

public class RagdollsLife extends ApplicationAdapter {

    @Override
    public void create() {
        Gdx.app.log("Ragdolls Life", "Game Started!");
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.5f, 0.7f, 0.9f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
    }

    @Override
    public void dispose() {
    }
}
