package com.test.java.model;

// 선수 이름과 총점 관리
public class Player {

	private String name;
	private int totalScore;

	public Player(String name) {
		this.name = name;
		this.totalScore = 0;
	}

	public String getName() {
		return name;
	}

	// 총점은 BowlingGame.updateScores() 가 계산해서 넣어 준다
	public void setTotalScore(int totalScore) {
		this.totalScore = totalScore;
	}

}
