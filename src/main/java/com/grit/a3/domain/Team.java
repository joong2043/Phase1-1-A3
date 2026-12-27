package com.grit.a3.domain;

public class Team {

	private int score;

	public void addScore(int points) {
		if (points <= 0) {
			throw new IllegalArgumentException("득점은 0점보다 커야 합니다.");
		}
		score += points;
	}

	public int getScore() {
		return score;
	}
}
