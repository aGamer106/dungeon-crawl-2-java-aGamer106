package com.codecool.dungeoncrawl.logic.actors;

import com.codecool.dungeoncrawl.logic.Cell;
<<<<<<< HEAD
import com.codecool.dungeoncrawl.logic.Drawable;
=======
import com.codecool.dungeoncrawl.logic.CellType;
import com.codecool.dungeoncrawl.logic.Drawable;
import com.codecool.dungeoncrawl.logic.enemies.Enemy;
import com.codecool.dungeoncrawl.logic.landscapes.UnlockedDoor;
import com.codecool.dungeoncrawl.logic.landscapes.Tombstone;

import java.util.ArrayList;
>>>>>>> repo-sprint1/development

public abstract class Actor implements Drawable {
    private Cell cell;
    private int health = 10;
<<<<<<< HEAD
=======
    private int attack = 5;
    private int money = 0;
    private boolean picked = false;

    private boolean hasKey = false;
    private final ArrayList<String> items = new ArrayList<>();
>>>>>>> repo-sprint1/development

    public Actor(Cell cell) {
        this.cell = cell;
        this.cell.setActor(this);
    }

<<<<<<< HEAD
    public void move(int dx, int dy) {
        Cell nextCell = cell.getNeighbor(dx, dy);
        cell.setActor(null);
        nextCell.setActor(this);
        cell = nextCell;
    }

    public int getHealth() {
        return health;
    }

=======
    public boolean restrictMovement(Cell nextCell) {
        return nextCell.getObstacle() == null &&
                nextCell.getEnemy() == null;
    }



    public void move(int dx, int dy) {
        Cell nextCell = cell.getNeighbor(dx, dy);
        if (restrictMovement(nextCell)) {
            cell.setActor(null);
            if (nextCell.getType() == CellType.SWORD || nextCell.getType() == CellType.AXE) {
                this.attack += nextCell.getWeapon().getAttack();
                items.add(nextCell.getWeapon().getTileName());
                this.picked = true;
            }
            nextCell.setActor(this);
            cell = nextCell;
        }
        if (nextCell.getEnemy() != null) {
            fight(this, nextCell.getEnemy());
            if (nextCell.getEnemy().getHealth() <= 0) {
                this.money += nextCell.getEnemy().getMoney();
                nextCell.setEnemy(null);
                nextCell.setLandscape(new Tombstone(nextCell));
                nextCell.setType(CellType.TOMBSTONE);
            }
        }
        if (nextCell.getKey() != null) {
            hasKey = true;
            items.add(nextCell.getKey().getTileName());
            nextCell.setKey(null);
            nextCell.setType(CellType.FLOOR);
        }
        if (nextCell.getType() == CellType.DOOR) {
            if (hasKey) {
                nextCell.setObstacle(null);
                nextCell.setLandscape(new UnlockedDoor(nextCell));
                nextCell.setType(CellType.UNLOCKEDDOOR);
            }
        }
        if (nextCell.getType() == CellType.TAVERN) {
            if (money >= 3) {
                health += 12;
                money -= 3;
            }
        }

    }

    public boolean pickUpWeapon() {
        return picked;
    }

    public void setPicked() {
        this.picked = false;
    }

    public int getHealth() { return health; }

>>>>>>> repo-sprint1/development
    public Cell getCell() {
        return cell;
    }

<<<<<<< HEAD
    public int getX() {
        return cell.getX();
    }

    public int getY() {
        return cell.getY();
=======
    public int getAttack(){
        return attack;
    }

    public int getMoney() {
        return money;
    }

    public void setHealth(int health){
        this.health = health;
    }

    public ArrayList<String> getItems() {
        return items;
    }

    private boolean isDoorClosed(Cell nextCell){
        return nextCell.getType().equals(CellType.DOOR);
    }

    public void fight(Actor player, Enemy enemy){
        enemy.setHealth(enemy.getHealth() - player.getAttack());
        player.setHealth(player.getHealth() - enemy.getAttack());
>>>>>>> repo-sprint1/development
    }
}
