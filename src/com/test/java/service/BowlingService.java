package com.test.java.service;

import java.util.List;
import java.util.Scanner;

import com.test.java.model.BowlingGame;
import com.test.java.model.Frame;
import com.test.java.repository.GameFileRepository;
import com.test.java.view.ScoreBoard;

// 메뉴별 진행 흐름과 입력 검증
public class BowlingService {

	private Scanner scan;

	public BowlingService(Scanner scan) {
		this.scan = scan;
	}

	// 1. 새 경기 시작
	public void newGame() {

		ScoreBoard.subTitle("새 경기 시작");
		String name = inputName("선수 이름");

		// 전광판에 그릴 표시용 배열
		String[] marks = new String[10];
		String[] scores = new String[10];

		for (int i = 0; i < 10; i++) {
			marks[i] = "";
			scores[i] = "";
		}

		BowlingGame game = new BowlingGame(name);

		for (int frameNum = 1; frameNum <= 10; frameNum++) {

			// 입력 직전에 전광판을 다시 그린다
			ScoreBoard.printPlayerBoard(name, marks, scores);
			ScoreBoard.frameTitle(frameNum);

			Frame currentFrame = game.getFrame(frameNum);
			inputFrameData(currentFrame);

			game.updateScores();

			// 계산 결과를 전광판 배열로 옮긴다
			for (int i = 0; i < 10; i++) {

				Frame f = game.getFrame(i + 1);
				marks[i] = f.getScoreSymbol();

				if (f.isCalculated()) {
					scores[i] = String.valueOf(f.getCumulativeScore());
				} else {
					scores[i] = "";
				}

			}

		}

		ScoreBoard.printPlayerBoard(name, marks, scores);
		ScoreBoard.printResult(game.getPlayer().getName(), game.getTotal());

		// 경기 결과를 파일에 저장
		if (new GameFileRepository().savePlay(game.toFileString()) == 1) {
			ScoreBoard.message("경기 결과를 저장했습니다.");
		} else {
			ScoreBoard.error("경기 결과 저장에 실패했습니다.");
		}

		pause();

	}

	// 한 프레임의 투구 값을 채운다
	private void inputFrameData(Frame frame) {

		frame.setFirstRoll(inputNumber("1구", 0, frame.getRemainingPins()));

		// 1~9프레임 스트라이크는 1구로 끝난다
		if (frame.isFinished()) {
			return;
		}

		frame.setSecondRoll(inputNumber("2구", 0, frame.getRemainingPins()));

		// 10프레임 오픈이면 2구로 끝난다
		if (frame.isFinished()) {
			return;
		}

		// 10프레임 보너스 투구
		frame.setBonusRoll(inputNumber("3구", 0, frame.getRemainingPins()));

	}

	// 2. 경기 기록 조회
	public void history() {

		boolean loop = true;

		while (loop) {

			ScoreBoard.historyMenu();
			String input = scan.nextLine().trim();

			if (input.equals("1")) {
				summaryHistory();
			} else if (input.equals("2")) {
				playerHistory();
			} else if (input.equals("3")) {
				loop = false;
			} else {
				ScoreBoard.error("1 ~ 3 사이의 번호를 입력하세요.");
				pause();
			}

		}

	}

	// 2-1. 전체 기록 (경기 일시 / 선수명 / 최종 점수)
	private void summaryHistory() {

		ScoreBoard.listBanner("전체 경기기록");

		GameFileRepository repository = new GameFileRepository();

		List<String[]> records = repository.list();

		String[] dates = new String[records.size()];
		String[] names = new String[records.size()];
		String[] totals = new String[records.size()];

		for (int i = 0; i < records.size(); i++) {
			String[] record = records.get(i);
			dates[i] = repository.getDate(record);
			names[i] = repository.getName(record);
			totals[i] = repository.getTotal(record);
		}

		ScoreBoard.printHistory(dates, names, totals);

		printBest(repository, repository.findBest());

		pause();

	}

	// 2-2. 선수별 기록 (프레임별 점수까지)
	private void playerHistory() {

		ScoreBoard.subTitle("선수별 기록");

		String name = inputName("조회할 선수 이름");

		ScoreBoard.listBanner(name + " 선수 경기기록");

		GameFileRepository repository = new GameFileRepository();

		List<String[]> records = repository.playerRecord(name);

		if (records.size() == 0) {
			ScoreBoard.message(name + " 선수의 기록이 없습니다.");
			pause();
			return;
		}

		for (int i = 0; i < records.size(); i++) {

			String[] record = records.get(i);

			ScoreBoard.printDetailRecord(repository.getDate(record), repository.getName(record),
					repository.getFrameScores(record), repository.getTotal(record));

		}

		// 이 선수 안에서의 최고 점수
		printBest(repository, repository.findBest(records));

		pause();

	}

	private void printBest(GameFileRepository repository, String[] best) {

		if (best == null) {
			return;
		}

		ScoreBoard.printBestRecord(repository.getName(best), repository.getTotal(best));

	}

	// 3. 입력 검증
	// min ~ max 범위의 숫자를 받는다. 문자나 범위 밖 값이면 다시 묻는다.
	private int inputNumber(String label, int min, int max) {

		while (true) {

			ScoreBoard.prompt(label, min, max);

			String input = scan.nextLine().trim();

			try {

				int value = Integer.parseInt(input);

				if (value < min || value > max) {
					ScoreBoard.error(min + " ~ " + max + " 사이의 숫자를 입력하세요.");
					continue;
				}

				return value;

			} catch (NumberFormatException e) {
				ScoreBoard.error("숫자만 입력할 수 있습니다.");
			}

		}

	}

	// 빈 값과 쉼표를 막는다 (쉼표는 저장 파일의 구분자)
	private String inputName(String label) {

		while (true) {

			ScoreBoard.prompt(label);
			String input = scan.nextLine().trim();

			if (input.equals("")) {
				ScoreBoard.error("이름을 입력하세요.");
				continue;
			}

			if (input.indexOf(",") >= 0) {
				ScoreBoard.error("이름에 쉼표(,)는 쓸 수 없습니다.");
				continue;
			}

			return input;

		}

	}

	// 엔터 대기
	public void pause() {

		ScoreBoard.pauseMessage();
		scan.nextLine();

	}

}
