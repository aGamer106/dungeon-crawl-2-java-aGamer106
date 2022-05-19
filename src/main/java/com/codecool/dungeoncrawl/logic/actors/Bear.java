package com.codecool.dungeoncrawl.logic.actors;

import com.codecool.dungeoncrawl.logic.Cell;

public class Bear extends Actor {

    public Bear(Cell cell) {
        super(cell);
        health = 9;
        attack = 3;
        defense = 100;
    }

    @Override
    public String getTileName() {
        return "Bear";
    }
    public void reduceAttack() {
        attack = 0;
    }
}
