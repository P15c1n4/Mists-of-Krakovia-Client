package org.krakovia;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import org.krakovia.connection.opcode.OpcodeHandlerSend;
import org.krakovia.control.HandleInputControl;
import org.krakovia.entity.enemy.Enemy;
import org.krakovia.entity.enemy.EnemyMapModel;
import org.krakovia.entity.enemy.EnemyTemplateModel;
import org.krakovia.entity.player.UserCharacter;
import org.krakovia.events.GameEvent;
import org.krakovia.map.wordMap;
import org.krakovia.entity.Character;
import org.krakovia.map.LoadMap;
import org.krakovia.map.tile.ItemTile;
import org.krakovia.map.tile.SkillTile;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;


public class GameScreen implements Screen {
    private static final ConcurrentLinkedQueue<GameEvent> EVENT_QUEUE = new ConcurrentLinkedQueue<>();

    private final float WORLD_WIDTH = 800;
    private final float WORLD_HEIGHT = 600;

    private final SpriteBatch batch;
    private final ShapeRenderer sr;
    private OrthographicCamera camera;
    private OrthographicCamera hudCamera;
    private Viewport hudViewport;
    private Viewport viewport;
    private final OpcodeHandlerSend opcodeHandlerSend;
    private final HandleInputControl handleInputControl;
    private final Interface gameInterface;

    private wordMap wordMap;
    private Map<Short, EnemyMapModel> EnemyMapModels;
    private Map<Short, EnemyTemplateModel> EnemyTemplateModels;

    private UserCharacter player;
    private final HashMap<Long, Enemy> enemiesList;
    private final HashMap<Long, ItemTile> itemList;
    private final HashMap<Long, Character> characters;
    private final HashMap<Long, SkillTile> skillsAlive;

    public GameScreen(OpcodeHandlerSend opcodeHandlerSend) {

        this.opcodeHandlerSend =  opcodeHandlerSend;

        this.sr = new ShapeRenderer();
        this.batch = new SpriteBatch();
        this.player = new UserCharacter();
        this.itemList = new HashMap<>();
        this.characters = new HashMap<>();
        this.enemiesList = new HashMap<>();
        this.skillsAlive = new HashMap<>();
        this.handleInputControl = new HandleInputControl();

        this.gameInterface = new Interface(batch);
    }

    @Override
    public void show() {

        //Game cam
        this.camera = new OrthographicCamera();
        this.viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        this.viewport.apply();
        this.camera.position.set(WORLD_WIDTH / 2, WORLD_HEIGHT / 2, 0);

        //HUD Cam
        this.hudCamera = new OrthographicCamera();
        this.hudViewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, hudCamera);
        this.hudViewport.apply();
        this.hudCamera.position.set(WORLD_WIDTH / 2, WORLD_HEIGHT / 2, 0);

        LoadMap loadMap = new LoadMap();
        this.wordMap = loadMap.loadNewMap((byte) 1);
        this.EnemyMapModels = loadMap.loadEnemyMapModel(wordMap.getId());
        this.EnemyTemplateModels = loadMap.loadEnemyTemplateModel();
    }

    @Override
    public void render(float delta) {
        flushQueue();

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        //camera update
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        //Game
        wordMap.render(batch, delta);
        for (Character character : characters.values()){
            character.update(delta);
            character.render(batch);
            gameInterface.renderStatusBar(sr, character);
        }
        for (Enemy enemy : enemiesList.values()){
            enemy.update(delta);
            enemy.render(batch);
            gameInterface.renderStatusBar(sr, enemy);
            //enemy.debugRenderer(sr, camera);
        }
        for(ItemTile item : itemList.values()){
            item.update(delta);
            item.render(batch);
        }

        if(player.isCanSendPos()){
            player.updateLastPosition();
            opcodeHandlerSend.C_MOVE(player);
        }

        gameInterface.skillBarIconsUpdate(player, delta);
        gameInterface.render(sr, delta);
        gameInterface.showPing(sr);

        handleInputControl.handleKeyMoveInput(wordMap, player, delta);
        handleInputControl.handlerSkillInput(player);
        handleInputControl.handlerMouseInterfaceInput(viewport, gameInterface);

        //render SR
        hudCamera.update();
        sr.setProjectionMatrix(hudCamera.combined);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(WORLD_WIDTH / 2, WORLD_HEIGHT / 2, 0);
        camera.update();

        hudViewport.update(width, height, true);
        hudCamera.position.set(WORLD_WIDTH / 2, WORLD_HEIGHT / 2, 0);
        hudCamera.update();
    }

    @Override public void pause() {}
    @Override public void resume() {}

    @Override
    public void hide() {
        dispose();
    }

    //DISPOSES
    @Override
    public void dispose() {
        batch.dispose();
        sr.dispose();
        for (Character character : characters.values()){
            character.dispose();
        }
        characters.clear();
        for (Enemy enemy : enemiesList.values()){
            enemy.dispose();
        }
        enemiesList.clear();
        for(ItemTile item :itemList.values()){
            item.dispose();
        }
        itemList.clear();
    }

    public static void addToEVENT_QUEUE(GameEvent gameEvent) {
        EVENT_QUEUE.add(gameEvent);
    }

    private void flushQueue() {
        GameEvent event;
        while ((event = EVENT_QUEUE.poll()) != null) {
            event.execute(this);
        }
    }

    public void characterDispose(long characterId){
        Character character = characters.get(characterId);
        if(character != null){
            character.dispose();
            characters.remove(characterId);
        }
    }

    //DESPAWN
    public void enemyDispose(long enemyId) {
        Enemy enemy = enemiesList.get(enemyId);
        if(enemy != null){
            enemy.dispose();
            enemiesList.remove(enemyId);
            //return;
        }
//        EnemyBoss enemyBoss = bossList.get(enemyId);
//        if (enemyBoss != null) {
//            enemyBoss.dispose();
//            bossList.remove(enemyId);
//        }
    }

    public void itemDispose(long itemId) {
        ItemTile item = itemList.get(itemId);
        if(item != null){
            item.dispose();
            itemList.remove(itemId);
        }
    }

    public void playerDispose() {
        player.dispose();
        player = null;
    }

    public void skillDispose(long skillId) {
        SkillTile skill = skillsAlive.get(skillId);
        if(skill != null){
            skill.dispose();
            skillsAlive.remove(skillId);
        }
    }

    //SPAWN
    public void spawnPlayer(UserCharacter player){
        this.player = player;
    }

    public void spawnCharacter(Character character) {
        characters.put(character.getGlobalId(), character);
    }

    public void spawnEnemy(Enemy enemy){
        enemiesList.put(enemy.getGlobalId(), enemy);
    }

    public void spawnItem(ItemTile item){
        itemList.put(item.getID(), item);
    }

    public void spawnSkill(SkillTile skill){
        skillsAlive.put(skill.getId(), skill);
    }

    //Sets

    public void setPlayer(UserCharacter player) {
        this.player = player;
    }

    //GETS
    public Character getPlayer(){
        return player;
    }

    public Character getCharacter(long characterId){
        return characters.get(characterId);
    }

    public Enemy getEnemy(long itemId){
        return enemiesList.get(itemId);
    }

    public ItemTile getItem(long itemId){
        return itemList.get(itemId);
    }

    public SkillTile getSkill(long skillId){
        return skillsAlive.get(skillId);
    }

    public Map<Short, EnemyMapModel> getEnemyMapModels() {
        return EnemyMapModels;
    }

    public Map<Short, EnemyTemplateModel> getEnemyTemplateModels() {
        return EnemyTemplateModels;
    }
}
