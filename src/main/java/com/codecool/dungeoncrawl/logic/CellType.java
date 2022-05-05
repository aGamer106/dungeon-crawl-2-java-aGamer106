package com.codecool.dungeoncrawl.logic;

public enum CellType {
    EMPTY("empty"),
    FLOOR("floor"),
<<<<<<< HEAD
    WALL("wall");
=======
    PLAYER("player"),
    BAT("bat"),
    SKELETON("skeleton"),
    KNIGHT("knight"),
    BEAR("bear"),
    SWORD("sword"),
    WATER("water"),
    BRIDGE("bridge"),
    TAVERN("tavern"),
    DOOR("door"),
    KEY("key"),
    AXE("axe"),
    TREE("tree"),
    FENCE("fence"),
    BUSH("bush"),
    TELEPORT("beacon"),
    PEASANT("peasant"),
    PEAK("peak"),
    HIGHLAND("highland"),
    END("end"),
    WALL("wall"),
    TOMBSTONE("tombstone"),
    UNLOCKEDDOOR("unlockeddoor");

>>>>>>> repo-sprint1/development

    private final String tileName;

    CellType(String tileName) {
        this.tileName = tileName;
    }

    public String getTileName() {
        return tileName;
    }
}
