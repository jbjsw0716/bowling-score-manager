package com.test.java;

import java.util.Scanner;

import com.test.java.service.BowlingService;
import com.test.java.view.ScoreBoard;

// 진입점. 메인 메뉴를 띄우고 어느 기능을 부를지 정한다.
public class App {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		BowlingService service = new BowlingService(scan);

		boolean loop = true;

		ScoreBoard.mainTitle();

		while (loop) {

			ScoreBoard.mainMenu();

			String input = scan.nextLine().trim();

			if (input.equals("1")) {
				service.newGame();
			} else if (input.equals("2")) {
				service.history();
			} else if (input.equals("3")) {
				loop = false;
			} else {
				ScoreBoard.error("1 ~ 3 사이의 번호를 입력하세요.");
				service.pause();
			}

		}

		ScoreBoard.exitMessage();

	}// main

}
