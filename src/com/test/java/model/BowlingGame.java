package com.test.java.model;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

// 한 경기의 프레임 목록과 점수 계산
public class BowlingGame {

	private Player player;
	private List<Frame> frames;
	private String playDate;

	public BowlingGame(String playerName) {

		this.player = new Player(playerName);
		this.frames = new ArrayList<Frame>();

		// 프레임 10개를 미리 만들어 둔다
		for (int i = 1; i <= 10; i++) {
			frames.add(new Frame(i));
		}

		// 경기 일시. 예) 2026-08-05 14시 14분
		Calendar now = Calendar.getInstance();

		this.playDate = String.format("%tF %02d시 %02d분", now, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE));

	}

	public Player getPlayer() {
		return player;
	}

	// 1 ~ 10 번으로 프레임을 꺼낸다
	public Frame getFrame(int frameNumber) {
		return frames.get(frameNumber - 1);
	}

	// 프레임 점수와 누적 점수를 계산해 확정한다
	public void updateScores() {

		int runningTotal = 0;

		for (int i = 0; i < 10; i++) {

			Frame current = frames.get(i);

			// 이미 확정된 프레임은 누적 점수만 이어받는다
			if (current.isCalculated()) {
				runningTotal = current.getCumulativeScore();
				continue;
			}

			// 아직 안 끝난 프레임은 계산 보류
			if (!current.isFinished()) {
				break;
			}

			if (i < 9) {

				if (current.isStrike()) {

					// 스트라이크는 다음 2구가 나와야 확정된다
					Integer bonus = getNextTwoRollsScore(i);

					if (bonus == null) {
						break;
					}

					current.setFrameScore(10 + bonus);

				} else if (current.isSpare()) {

					// 스페어는 다음 1구가 나와야 확정된다
					Integer bonus = getNextOneRollScore(i);

					if (bonus == null) {
						break;
					}

					current.setFrameScore(10 + bonus);

				} else {

					// 오픈은 즉시 확정
					current.setFrameScore(current.getBasicScore());

				}

			} else {

				// 10프레임은 보너스 투구까지 합산한 값을 쓴다
				current.setFrameScore(current.getBasicScore());

			}

			runningTotal += current.getFrameScore();
			current.setCumulativeScore(runningTotal);
			current.setCalculated(true);

		}

		player.setTotalScore(getTotal());

	}

	// 스페어 보너스로 더할 다음 1구. 아직 안 나왔으면 null
	private Integer getNextOneRollScore(int frameIndex) {

		if (frameIndex + 1 >= 10) {
			return null;
		}

		Frame next = frames.get(frameIndex + 1);

		if (next.getFirstRoll() != -1) {
			return next.getFirstRoll();
		}

		return null;

	}

	// 스트라이크 보너스로 더할 다음 2구. 아직 안 나왔으면 null
	private Integer getNextTwoRollsScore(int frameIndex) {

		if (frameIndex + 1 >= 10) {
			return null;
		}

		Frame next1 = frames.get(frameIndex + 1);

		if (next1.getFirstRoll() == -1) {
			return null;
		}

		// 10프레임이면 그 안에서 2구를 다 가져온다
		if (next1.getFrameNumber() == 10) {

			if (next1.getSecondRoll() != -1) {
				return next1.getFirstRoll() + next1.getSecondRoll();
			}

			return null;

		}

		// 연속 스트라이크면 그다음 프레임의 1구까지 가져온다
		if (next1.isStrike()) {

			if (frameIndex + 2 < 10) {

				Frame next2 = frames.get(frameIndex + 2);

				if (next2.getFirstRoll() != -1) {
					return next1.getFirstRoll() + next2.getFirstRoll();
				}

			}

			return null;

		}

		if (next1.getSecondRoll() != -1) {
			return next1.getFirstRoll() + next1.getSecondRoll();
		}

		return null;

	}

	// 확정된 총점
	public int getTotal() {

		int total = 0;

		for (int i = 0; i < frames.size(); i++) {
			if (frames.get(i).isCalculated()) {
				total = frames.get(i).getCumulativeScore();
			}
		}

		return total;

	}

	// 저장 파일에 넣을 한 줄
	// 경기일시,선수명,1~10프레임 누적점수,최종총점
	public String toFileString() {

		String result = playDate + "," + player.getName();

		for (int i = 0; i < 10; i++) {

			result += ",";

			if (frames.get(i).isCalculated()) {
				result += frames.get(i).getCumulativeScore();
			} else {
				result += 0;
			}

		}

		result += "," + getTotal();

		return result;

	}

}
