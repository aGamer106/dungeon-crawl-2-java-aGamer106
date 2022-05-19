package com.codecool.dungeoncrawl.logic.items;

import com.codecool.dungeoncrawl.logic.Cell;

public class Medal extends Item {
    public Medal(Cell cell) {
        super(cell);
    }

    public String getTileName() {
        return "medal";
    }
}
