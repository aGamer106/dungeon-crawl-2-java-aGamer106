package com.codecool.dungeoncrawl.logic.actors;

import com.codecool.dungeoncrawl.logic.Cell;

public class Bat extends Actor{
	public Bat(Cell cell) {
		super(cell);
		attack = 100;
		defense = 100;
	}

	@Override
	public String getTileName() {
		return "Knight";
	}
}
