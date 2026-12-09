package org.krakovia.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.google.gson.Gson;
import org.krakovia.entity.enemy.EnemyMapWrapper;
import org.krakovia.entity.enemy.EnemyTemplateWrapper;
import org.krakovia.skill.SkillData;

public class UTILS {

    private static ShapeRenderer debugRenderer = new ShapeRenderer();
    private static Gson gson = new Gson();

    //CUT TEXTURE
    public static Texture cutTexture(Texture texture, int xStart, int yStart, int xEnd, int yEnd) {
        int width = xEnd - xStart;
        int height = yEnd - yStart;

        texture.getTextureData().prepare();
        Pixmap fullPixmap = texture.getTextureData().consumePixmap();

        Pixmap cutPixmap = new Pixmap(width, height, fullPixmap.getFormat());
        cutPixmap.drawPixmap(fullPixmap, 0, 0, xStart, yStart, width, height);

        Texture newTexture = new Texture(cutPixmap);

        fullPixmap.dispose();
        cutPixmap.dispose();

        return newTexture;
    }

    //MOUNT TEXTURE
    public static Texture[][] montTexture(String texturePath){
        if(texturePath.isEmpty()) return null;

        Texture textureTmp = new Texture(texturePath);
        Texture[][] texture = new Texture[4][4];

        for (int i = 0; i < 4; i++) {
            texture[2][i] = UTILS.cutTexture(textureTmp, 32 * i, 0, 32 * (i + 1), 32);
            texture[0][i] = UTILS.cutTexture(textureTmp, 32 * i, 32, 32 * (i + 1), 64);
            texture[3][i] = UTILS.cutTexture(textureTmp, 32 * i, 64, 32 * (i + 1), 96);
            texture[1][i] = UTILS.cutTexture(textureTmp, 32 * i, 96, 32 * (i + 1), 128);
        }

        textureTmp.dispose();

        return texture;
    }

    public static void DrawDebugLine(Vector2 start, Vector2 end, int lineWidth, Color color, Matrix4 projectionMatrix)
    {
        Gdx.gl.glLineWidth(lineWidth);
        debugRenderer.setProjectionMatrix(projectionMatrix);
        debugRenderer.begin(ShapeRenderer.ShapeType.Line);
        debugRenderer.setColor(color);
        debugRenderer.line(start, end);
        debugRenderer.end();
        Gdx.gl.glLineWidth(1);
    }

    public static void DrawDebugLine(Vector2 start, Vector2 end, Matrix4 projectionMatrix)
    {
        Gdx.gl.glLineWidth(2);
        debugRenderer.setProjectionMatrix(projectionMatrix);
        debugRenderer.begin(ShapeRenderer.ShapeType.Line);
        debugRenderer.setColor(Color.WHITE);
        debugRenderer.line(start, end);
        debugRenderer.end();
        Gdx.gl.glLineWidth(1);
    }

    public static EnemyTemplateWrapper loadEnemyTemplateWrapper(String path) {
        FileHandle file = Gdx.files.internal(path);
        return gson.fromJson(file.readString(), EnemyTemplateWrapper.class);
    }
    public static EnemyMapWrapper loadEnemyMapWrapper(String path){
        FileHandle file = Gdx.files.internal(path);
        return gson.fromJson(file.readString(), EnemyMapWrapper.class);
    }
}
