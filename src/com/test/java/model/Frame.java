package com.test.java.model;

// 한 프레임의 투구 값과 상태 판정
public class Frame {

	private int frameNumber;

	// 아직 안 던진 투구는 -1 (거터 0 과 구분하기 위해)
	private int firstRoll = -1;
	private int secondRoll = -1;
	private int bonusRoll = -1; // 10프레임 전용

	private int frameScore; // 확정된 프레임 점수
	private int cumulativeScore; // 누적 점수
	private boolean calculated = false; // 점수 확정 여부

	public Frame(int frameNumber) {
		this.frameNumber = frameNumber;
	}

	// --- 투구 값 --- //

	public void setFirstRoll(int pins) {
		this.firstRoll = pins;
	}

	public void setSecondRoll(int pins) {
		this.secondRoll = pins;
	}

	public void setBonusRoll(int pins) {
		this.bonusRoll = pins;
	}

	public int getFirstRoll() {
		return firstRoll;
	}

	public int getSecondRoll() {
		return secondRoll;
	}

	public int getFrameNumber() {
		return frameNumber;
	}

	// --- 상태 판정 --- //

	public boolean isStrike() {
		return firstRoll == 10;
	}

	public boolean isSpare() {
		return !isStrike() && firstRoll >= 0 && secondRoll >= 0 && (firstRoll + secondRoll == 10);
	}

	// 10프레임에서 스트라이크나 스페어면 3구를 받는다
	public boolean canHaveBonusRoll() {

		if (frameNumber != 10)
			return false;

		return isStrike() || isSpare();

	}

	// 다음 투구에서 쓰러뜨릴 수 있는 최대 핀 수 (입력 상한)
	public int getRemainingPins() {

		// 1구
		if (firstRoll == -1) {
			return 10;
		}

		// 2구
		if (secondRoll == -1) {

			// 10프레임 스트라이크 뒤에는 핀이 새로 세워진다
			if (isStrike()) {
				return 10;
			}

			return 10 - firstRoll;

		}

		// 3구 (10프레임 보너스)
		if (bonusRoll == -1) {

			// 1구만 스트라이크면 남은 핀만
			if (isStrike() && secondRoll != 10) {
				return 10 - secondRoll;
			}

			return 10;

		}

		return 0;

	}

	// 프레임 종료 판정
	public boolean isFinished() {

		// 1~9프레임은 스트라이크면 1구로 끝난다
		if (frameNumber < 10) {

			if (isStrike())
				return true;

			return firstRoll != -1 && secondRoll != -1;

		}

		// 10프레임
		if (canHaveBonusRoll()) {
			return bonusRoll != -1;
		}

		return firstRoll != -1 && secondRoll != -1;

	}

	// --- 투구 기호 --- //

	// 10핀 = X, 0핀 = -, 그 외는 숫자
	private String convertSymbol(int pins) {

		if (pins == 10)
			return "X";

		if (pins == 0)
			return "-";

		return String.valueOf(pins);

	}

	// 전광판에 표시할 기호 (X / 7 / / 4 2 / 9 / 9)
	public String getScoreSymbol() {

		// 아직 안 던진 프레임
		if (firstRoll == -1)
			return " ";

		// 1~9프레임
		if (frameNumber < 10) {

			if (isStrike())
				return "X  ";

			if (secondRoll == -1)
				return convertSymbol(firstRoll);

			if (isSpare())
				return convertSymbol(firstRoll) + " /";

			return convertSymbol(firstRoll) + " " + convertSymbol(secondRoll);

		}

		// 10프레임
		String sb = convertSymbol(firstRoll);

		if (secondRoll != -1) {

			sb += " ";

			if (!isStrike() && (firstRoll + secondRoll == 10)) {
				sb += "/";
			} else {
				sb += convertSymbol(secondRoll);
			}

		}

		if (bonusRoll != -1) {
			sb += " " + convertSymbol(bonusRoll);
		}

		return sb;

	}

	// --- 점수 --- //

	public int getFrameScore() {
		return frameScore;
	}

	public void setFrameScore(int frameScore) {
		this.frameScore = frameScore;
	}

	public int getCumulativeScore() {
		return cumulativeScore;
	}

	public void setCumulativeScore(int cumulativeScore) {
		this.cumulativeScore = cumulativeScore;
	}

	public boolean isCalculated() {
		return calculated;
	}

	public void setCalculated(boolean calculated) {
		this.calculated = calculated;
	}

	// 보너스를 뺀 기본 점수
	public int getBasicScore() {

		// 10프레임은 3구까지 모두 더한다
		if (frameNumber == 10) {

			int score = 0;

			if (firstRoll != -1)
				score += firstRoll;

			if (secondRoll != -1)
				score += secondRoll;

			if (bonusRoll != -1)
				score += bonusRoll;

			return score;

		}

		// 1~9프레임
		if (isStrike() || isSpare())
			return 10;

		if (firstRoll == -1) {
			return 0;
		}

		if (secondRoll == -1) {
			return firstRoll;
		}

		return firstRoll + secondRoll;

	}

}
