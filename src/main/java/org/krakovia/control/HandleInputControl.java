package org.krakovia.control;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import org.krakovia.ClanEnum;
import org.krakovia.CollisionCheck;
import org.krakovia.InteractionAction;
import org.krakovia.Interface;
import org.krakovia.entity.player.UserCharacter;
import org.krakovia.map.wordMap;
import org.krakovia.map.tile.Tile;
import org.krakovia.skill.SpellCast;

public class HandleInputControl {
    private final SpellCast SPELL_CAST;
    private final CollisionCheck COLLISION_CHECK;
    private final InteractionAction INTERACTION_ACTION;

    private boolean interfaceSelected;

    public HandleInputControl() {
        this.SPELL_CAST = new SpellCast();
        this.COLLISION_CHECK = new CollisionCheck();
        this.INTERACTION_ACTION = new InteractionAction();
    }

    public void handleKeyMoveInput(wordMap wordMap, UserCharacter player, float delta) {

        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)){
            if(COLLISION_CHECK.checkMapCollision(wordMap, player, 0, delta)) {
                player.setDirection(0);
                player.setTextureStep(0);
                return;
            }
            player.moveUp(delta);
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)){
            if(COLLISION_CHECK.checkMapCollision(wordMap, player, 2, delta)) {
                player.setDirection(2);
                player.setTextureStep(0);
                return;
            }
            player.moveDown(delta);
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)){
            if(COLLISION_CHECK.checkMapCollision(wordMap, player, 3, delta)) {
                player.setDirection(3);
                player.setTextureStep(0);
                return;
            }
            player.moveLeft(delta);
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.D)  || Gdx.input.isKeyPressed(Input.Keys.RIGHT)){
            if(COLLISION_CHECK.checkMapCollision(wordMap, player, 1, delta)) {
                player.setDirection(1);
                player.setTextureStep(0);
                return;
            }
            player.moveRight(delta);
        }

        if (Gdx.input.isKeyPressed(Input.Keys.F)){
            float playerX = player.getCollisionBox().x;
            float playerY = player.getCollisionBox().y;

            switch (player.getDirection()){
                case 0:
                    playerY += 32;
                    break;
                case 1:
                    playerX += 32;
                    break;
                case 2:
                    playerY -= 32;
                    break;
                case 3:
                    playerX -= 32;
                    break;
            }

            Tile tileIterated = wordMap.getMapTile((int) playerX / 32,(int) playerY / 32);

            if(tileIterated == null) return;

            if (tileIterated.getClan() == ClanEnum.GAME_INTERACTIVE) INTERACTION_ACTION.checkType(player, tileIterated);
        }

        //Reset Textures Player
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyUp(int keycode) {
                if (keycode == 51 || keycode == 32 || keycode == 47 || keycode == 29 || keycode == 19 || keycode == 20 || keycode == 21 || keycode == 22) {
                    player.resetTextureStep();
                }
                return true;
            }

            @Override
            public boolean touchUp(int screenX, int screenY, int pointer, int button) {
                if (button == Input.Buttons.LEFT) {
                    interfaceSelected = false;
                }
                return true;
            }
        });
    }

    public void handlerSkillInput(UserCharacter player){
        //Interface Bar
        if (Gdx.input.isKeyPressed(Input.Keys.F1)){
            int skillId = 7;
            SPELL_CAST.playerSpawnSpell(player, skillId);

        }
        if (Gdx.input.isKeyPressed(Input.Keys.F2)){
            int skillId = 8;
            SPELL_CAST.playerSpawnSpell(player, skillId);

        }
    }

    public void handlerMouseInterfaceInput(Viewport viewport, Interface gameInterface) {
        //Mouse
        if(Gdx.input.isButtonPressed(Input.Buttons.LEFT)){
            Vector2 mousePos = new Vector2(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(mousePos);

            Rectangle fakeBox = new Rectangle(mousePos.x, mousePos.y, 1, 1);

            if(gameInterface.getCollisionBox().overlaps(fakeBox) || interfaceSelected){
                interfaceSelected = true;
                gameInterface.moveInterfaceBar(new Vector2(mousePos.x, mousePos.y));
            }
        }
    }

}
