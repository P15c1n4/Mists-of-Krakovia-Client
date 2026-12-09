package org.krakovia.map.tile;

import com.badlogic.gdx.graphics.Texture;
import org.krakovia.ClanEnum;
import org.krakovia.skill.SkillModel;
import org.krakovia.utils.UTILS;

public class TileFactory {

    public TileFactory() {
    }

    //Estrutura do jogo (mapa)
    public Tile makeTale(int id){
        TileType type = TileType.getByCode(id);

        switch (type){
            case TELEPORT:
                return new Tile(TileType.TELEPORT, ClanEnum.GAME, textureToArray("assets/teleport.png", false), false, false);

            case ROCK:
                return new Tile(TileType.ROCK, ClanEnum.GAME, textureToArray("assets/rock.png", false), true, false);

            case WOOD:
                return new Tile(TileType.WOOD, ClanEnum.GAME, textureToArray("assets/wood.png", false), true, false);

            case GRASS:
                return new Tile(TileType.GRASS, ClanEnum.GAME, textureToArray("assets/grass.png", false), false, false);

            case EARTH:
                return new Tile(TileType.EARTH, ClanEnum.GAME, textureToArray("assets/earth.png", false), false, false);

            case WATER:
                return new Tile(TileType.WATER, ClanEnum.GAME, textureToArray("assets/water.png", false), true, false);

            case TREE:
                return new Tile(TileType.TREE, ClanEnum.GAME, textureToArray("assets/tree.png", false), true, false);

            case GRASS_HEAL:
                return new Tile(TileType.GRASS_HEAL, ClanEnum.GAME_INTERACTIVE, textureToArray("assets/grass_heal.png", false), true, false);

            default:
                throw new IllegalArgumentException("Error to try load map: Invalid tile type");
        }
    }

    public Tile makeIconTale(int id){
        TileType type = TileType.getByCode(id);

        switch (type){
            case FIREBALL1:
                return new Tile(TileType.FIREBALL1, ClanEnum.GAME, textureToArray("assets/fireball_1_32.png", false), false, false);

            case FIREBALL2:
                return new Tile(TileType.FIREBALL2, ClanEnum.GAME, textureToArray("assets/fireball_2_32.png", false), false, false);

            case FIREBALL3:
                return new Tile(TileType.FIREBALL3, ClanEnum.GAME, textureToArray("assets/fireball_3_32.png", false), false, false);

            case SLIME_SHOT1:
                return new Tile(TileType.SLIME_SHOT1, ClanEnum.GAME, textureToArray("assets/slime_shot_1_32.png", false), false, false);

            default:
                throw new IllegalArgumentException("Error to try load Icon: Invalid tile type");
        }
    }

    //Skill do jogo
    public SkillTile makeSkillTale(SkillModel skillModel){
        TileType type = TileType.getByCode(skillModel.getId());

        switch (type){
            case FIREBALL1:
                return new SkillTile(TileType.FIREBALL1, skillModel.getClan(), textureToArray("assets/fireball_1_32.png", true), false, true,
                       skillModel.getSkillType(), skillModel.getSpeed());

             case FIREBALL2:
                return new SkillTile(TileType.FIREBALL2, skillModel.getClan(), textureToArray("assets/fireball_2_32.png", true), false, true,
                        skillModel.getSkillType(), skillModel.getSpeed());

             case FIREBALL3:
                return new SkillTile(TileType.FIREBALL3, skillModel.getClan(), textureToArray("assets/fireball_3_32.png", true), false, true,
                        skillModel.getSkillType(),skillModel.getSpeed());

            case SLIME_SHOT1:
                return new SkillTile(TileType.SLIME_SHOT1, skillModel.getClan(), textureToArray("assets/slime_shot_1_32.png", true), false, true,
                        skillModel.getSkillType(), skillModel.getSpeed());

            case ELECTRIC_ORB1:
                return new SkillTile(TileType.ELECTRIC_ORB1, skillModel.getClan(), textureToArray("assets/electric_ball_1_32.png", true), false, true,
                        skillModel.getSkillType(), skillModel.getSpeed());

            case ELECTRIC_ORB2:
                return new SkillTile(TileType.ELECTRIC_ORB2, skillModel.getClan(), textureToArray("assets/electric_ball_1_32.png", true), false, true,
                        skillModel.getSkillType(), skillModel.getSpeed());

            case ALIEN_CAGE:
                return new SkillTile(TileType.ALIEN_CAGE, skillModel.getClan(), textureToArray("assets/cage_1_.png", false), true, false,
                        skillModel.getSkillType(), skillModel.getSpeed());

            default:
                throw new IllegalArgumentException("Error to try load Skill: Invalid tile type");
        }
    }

    //Itens do jogo
    public ItemTile makeItemTale(long itemId, TileType itemType){

        switch (itemType){
            case RED_BOOK1:
                return new ItemTile(itemId, TileType.RED_BOOK1, ClanEnum.GET_ITEM, textureToArray("assets/item_book.png", false), false, false, 8);

            case RED_BOOK2:
                return new ItemTile(itemId, TileType.RED_BOOK2, ClanEnum.GET_ITEM, textureToArray("assets/item_book_2_.png", false), false, false, 9);

            default:
                throw new IllegalArgumentException("Error to try load Item: Invalid tile type");
        }
    }

    private Texture[] textureToArray(String path, boolean animate){
        Texture texture = new Texture(path);

        if(!animate){
            return new Texture[]{UTILS.cutTexture(texture, 0, 0, 32, 32)};
        }

        Texture[] textureArray = new Texture[4];
        for(int i = 0; i < 4; i++){
            textureArray[i] = UTILS.cutTexture(texture, 0, i * 32, 32, (i + 1) * 32);
        }
        texture.dispose();

        return textureArray;
    }
}
