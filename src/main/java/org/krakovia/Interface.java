package org.krakovia;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.krakovia.connection.Session;
import org.krakovia.entity.Entity;
import org.krakovia.entity.EntityType;
import org.krakovia.entity.player.UserCharacter;
import org.krakovia.map.tile.Tile;
import org.krakovia.map.tile.TileFactory;

import java.util.List;

public class Interface {
    private final TileFactory TILE_FACTORY;
    private final SpriteBatch BATCH;
    private Vector2 position;
    private final Rectangle collisionBox;
    private final Tile[] slots;

    private final BitmapFont font;

    public Interface(SpriteBatch batch) {
        float interfaceStarX = 32 * 8;
        float interfaceStarY = 32;

        this.BATCH = batch;
        this.TILE_FACTORY = new TileFactory();
        this.position =  new Vector2(interfaceStarX, interfaceStarY);
        this.collisionBox =  new Rectangle(interfaceStarX, interfaceStarY, 32 * 9, 32);

        this.slots = new Tile[5];

        //Font start====================================
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/8-bit-hud.ttf"));
        FreeTypeFontParameter parameter = new FreeTypeFontParameter();
        parameter.size = 5;
        parameter.shadowOffsetX = 1;
        parameter.shadowOffsetY = 1;
        parameter.shadowColor = new Color(0, 0, 0, 0.75f);

        parameter.borderStraight = true;
        parameter.borderWidth = 0.1f;
        parameter.borderColor = new Color(1, 1, 1, 1f);




        this.font = generator.generateFont(parameter);
        this.font.setColor(Color.WHITE);

        generator.dispose();
        //==============================================
    }

    public void skillBarIconsUpdate(UserCharacter player, float delta){
        List<Integer> skillsLearned = player.getSKILLS_LEARNED();
        int totalSkills = skillsLearned.size();

        for (int i = 0; i < slots.length && i < totalSkills; i++) {

            if(slots[i] == null) {
                slots[i] = TILE_FACTORY.makeIconTale(skillsLearned.get(i));
            }

            float x = position.x + (i * 64);
            float y = position.y;
            slots[i].setPosition(new Vector2(x, y));
        }
    }

    public void render(ShapeRenderer sr, float delta){
        sr.begin(ShapeRenderer.ShapeType.Filled);
        Gdx.gl.glLineWidth(2);

        sr.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < 10; i = i + 2) {
            sr.rect(position.x + (32 * i), position.y, 32, 32);
        }
        sr.end();

        sr.begin(ShapeRenderer.ShapeType.Line);
        Gdx.gl.glLineWidth(2);
        sr.setColor(Color.BLACK);

        for (int i = 0; i < 10; i = i + 2) {
            sr.rect(position.x + (32 * i), position.y, 32, 32);
        }
        sr.end();
    }

    public void msgUp(String text, Color color, float pixelX, float pixelY){
        BATCH.begin();

        font.setColor(color);
        font.draw(BATCH, text, pixelX, pixelY);
        BATCH.end();
    }

    public void moveInterfaceBar(Vector2 position){
        this.position = position;
        this.collisionBox .setPosition(position.x, position.y);

        for(int i = 0; i < slots.length; i++){
            if(slots[i] == null) continue;
            Tile tile = slots[i];

            float newX = position.x;

            if(i % 2 == 0) newX = position.x + (32 * i);

            tile.setPosition(new Vector2(newX, position.y));
        }
    }

    public Rectangle getCollisionBox() {
        return collisionBox;
    }

    public Vector2 getPosition() {
        return position;
    }

    public void renderStatusBar(ShapeRenderer sr, Entity entity) {
        if(!entity.isVisible()) return;

        sr.begin(ShapeRenderer.ShapeType.Filled);
        sr.setColor(Color.GRAY);

        sr.rect(entity.getPosition().x, entity.getPosition().y + 50, 32, 5);
        sr.end();

        //HP bar
        sr.begin(ShapeRenderer.ShapeType.Filled);
        sr.setColor(Color.GREEN);

        float hpPercent = (((float) entity.getHp() / entity.getMaxHp()) * 32);
        sr.rect(entity.getPosition().x, entity.getPosition().y + 50, hpPercent, 5);
        sr.end();

        sr.begin(ShapeRenderer.ShapeType.Line);
        Gdx.gl.glLineWidth(2);

        if (entity.getEntityType() == EntityType.PLAYER) {
            sr.setColor(Color.BLACK);

        }else{
            sr.setColor(Color.RED);
        }

        sr.rect(entity.getPosition().x, entity.getPosition().y + 50, 32, 5);
        sr.end();

        msgUp(String.valueOf(entity.getHp()) + "%", Color.WHITE, entity.getPosition().x + 3, entity.getPosition().y + 65);
        msgUp(entity.getName() + "",  Color.WHITE, entity.getPosition().x + 3, entity.getPosition().y + 47);
    }

    public void showPing(ShapeRenderer sr){
        int width = 90;
        int ping = Session.getPing();
        Color color = Color.GREEN;

        if(ping > 70){
            color = Color.RED;
        }
        else if(ping > 25){
            color = Color.YELLOW;
        }

        if(ping > 9) width += 5;
        if(ping > 100) width += 10;
        if(ping > 1000) width += 15;

        sr.begin(ShapeRenderer.ShapeType.Filled);
        Gdx.gl.glLineWidth(2);

        sr.setColor(Color.BLACK);
        sr.rect(5, 5, width, 20);
        sr.end();

        msgUp("PING: " + String.valueOf(ping) + " MS", color, 10, 20);

    }
}
