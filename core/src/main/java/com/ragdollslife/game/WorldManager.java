package com.ragdollslife.game;

import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;

public class WorldManager {

    public PerspectiveCamera camera;
    public ModelBatch modelBatch;
    public Model groundModel;
    public ModelInstance ground;

    public void create() {
        camera = new PerspectiveCamera(67,
                1280, 720);

        camera.position.set(0, 5, 10);
        camera.lookAt(0, 0, 0);
        camera.near = 0.1f;
        camera.far = 300f;
        camera.update();

        modelBatch = new ModelBatch();

        ModelBuilder builder = new ModelBuilder();

        groundModel = builder.createBox(
                20f, 0.5f, 20f,
                new Material(ColorAttribute.createDiffuse(Color.GREEN)),
                VertexAttributes.Usage.Position |
                VertexAttributes.Usage.Normal
        );

        ground = new ModelInstance(groundModel);
        ground.transform.setToTranslation(0, -0.5f, 0);
    }

    public void render() {
        camera.update();
        modelBatch.begin(camera);
        modelBatch.render(ground);
        modelBatch.end();
    }

    public void dispose() {
        modelBatch.dispose();
        groundModel.dispose();
    }
}
