package com.codecool.dungeoncrawl.logic.actors;

import com.codecool.dungeoncrawl.logic.Cell;

public class Player extends Actor {
<<<<<<< HEAD
    private String name;

=======
>>>>>>> repo-sprint1/development
    public Player(Cell cell) {
        super(cell);
    }

<<<<<<< HEAD
    public Player(Cell cell, String name) {
        super(cell);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
=======

>>>>>>> repo-sprint1/development

    public String getTileName() {
        return "player";
    }
}
