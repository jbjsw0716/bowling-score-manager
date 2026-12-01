package com.test.java.view;

// 모든 화면 출력 담당 (메뉴, 전광판, 결과, 기록)
// 점수 계산은 BowlingGame, 입력은 BowlingService 담당
public class ScoreBoard {

	// --- 메뉴 및 안내 화면 ---

	public static void mainTitle() {

		System.out.println();
		System.out.println("=================================");
		System.out.println("     🎳 볼링 스코어 프로그램 🎳");
		System.out.println("=================================");
		System.out.println();

	}

	public static void mainMenu() {

		System.out.println();
		System.out.println("=================================");
		System.out.println("             메인 메뉴");
		System.out.println("=================================");
		System.out.println(" 1. 새 경기 시작");
		System.out.println(" 2. 경기 기록 조회");
		System.out.println(" 3. 종료");
		System.out.println("---------------------------------");
		System.out.print(" 선택: ");

	}

	// 조회 방식을 고르는 메뉴
	public static void historyMenu() {

		System.out.println();
		System.out.println("=================================");
		System.out.println("           경기 기록 조회");
		System.out.println("=================================");
		System.out.println(" 1. 전체 기록");
		System.out.println(" 2. 선수별 기록");
		System.out.println(" 3. 뒤로 가기");
		System.out.println("---------------------------------");
		System.out.print(" 선택: ");

	}

	public static void subTitle(String msg) {

		System.out.println();
		System.out.println("=================================");
		System.out.println("       " + msg);
		System.out.println("=================================");
		System.out.println();

	}

	public static void message(String msg) {

		System.out.println();
		System.out.println(" 📢 " + msg);

	}

	public static void error(String msg) {

		System.out.println();
		System.out.println(" ❌ " + msg);

	}

	public static void pauseMessage() {

		System.out.println();
		System.out.println(" ⌨️  계속하려면 엔터를 누르세요.");

	}

	public static void prompt(String label, int min, int max) {
		System.out.printf(" %s (%d ~ %d): ", label, min, max);
	}

	// 범위가 없는 입력용
	public static void prompt(String label) {
		System.out.printf(" %s: ", label);
	}

	// 종료 문구
	public static void exitMessage() {

		System.out.println();
		System.out.println(" 프로그램을 종료합니다.");

	}

	// 현재 프레임 안내
	public static void frameTitle(int frame) {

		System.out.println(" ---- " + frame + "프레임 ----");

	}

	// --- 전광판 출력 ---

	// 프레임 칸 너비. 10프레임만 3구가 들어가서 5칸
	private static final int[] WIDTH = { 3, 3, 3, 3, 3, 3, 3, 3, 3, 5 };

	// 전광판. model 을 모르고 표시용 String 배열만 받는다
	public static void printPlayerBoard(String name, String[] marks, String[] scores) {

		System.out.println();
		System.out.println(" [" + name + "]");

		// 한글 1자가 2칸이라 칸 수를 직접 세어 맞췄다. 공백 하나만 달라져도 줄이 밀린다.
		System.out.print(" 프레임 |");
		for (int i = 0; i < 10; i++) {
			System.out.print(cell(String.valueOf(i + 1), WIDTH[i]));
		}
		System.out.println("  합계 |");

		// 구분선
		System.out.print(" -------|");
		for (int i = 0; i < 10; i++) {
			System.out.print(line(WIDTH[i]));
		}
		System.out.println("-------|");

		// 투구 기호
		System.out.print(" 투구   |");
		for (int i = 0; i < 10; i++) {
			System.out.print(cell(safe(marks, i), WIDTH[i]));
		}

		System.out.println("       |");

		// 누적 점수
		System.out.print(" 점수   |");
		for (int i = 0; i < 10; i++) {
			System.out.print(cell(safe(scores, i), WIDTH[i]));
		}

		System.out.printf(" %5s |%n", total(scores));
		System.out.println();

	}

	// 칸 하나를 " 값 |" 형태로 만든다
	private static String cell(String value, int width) {
		return String.format(" %-" + width + "s |", value);
	}

	// 구분선 한 칸
	private static String line(int width) {

		String result = "";

		for (int i = 0; i < width + 2; i++) {
			result += "-";
		}

		return result + "|";

	}

	// 값이 없으면 빈칸
	private static String safe(String[] arr, int index) {

		if (arr == null || index >= arr.length || arr[index] == null) {
			return "";
		}

		return arr[index];

	}

	// 합계 = 확정된 누적 점수 중 마지막 값
	private static String total(String[] scores) {

		String result = "";

		for (int i = 0; i < 10; i++) {
			String s = safe(scores, i);
			if (!s.equals("")) {
				result = s;
			}
		}

		return result;

	}

	// --- 최종 결과 출력 ---

	// 경기 결과
	public static void printResult(String name, int total) {

		subTitle("경기 결과");

		System.out.printf(" %s 선수 최종 점수: %d점%n", name, total);

		if (total == 300) {
			System.out.println();
			System.out.println(" 🎉 퍼펙트 게임!");
		}

	}

	// --- 경기 기록 목록 출력 ---

	// 목록 제목 띠
	public static void listBanner(String msg) {

		System.out.println();
		System.out.println("------------ 🎳 " + msg + " 🎳 -------------");

	}

	// 전체 기록. 경기 일시 / 선수명 / 최종 점수만 보여준다
	public static void printHistory(String[] dates, String[] names, String[] totals) {

		if (dates == null || dates.length == 0) {
			message("저장된 경기 기록이 없습니다.");
			return;
		}

		// 머리글
		System.out.println(" " + padRight("경기 일시", 22) + padRight("선수명", 14) + padLeft("최종 점수", 9));

		// 구분선 (22 + 14 + 9 = 45칸)
		System.out.print(" ");
		for (int i = 0; i < 45; i++) {
			System.out.print("-");
		}
		System.out.println();

		// 이름이 칸보다 길면 잘라낸다
		for (int i = 0; i < dates.length; i++) {
			System.out.println(" " + padRight(safe(dates, i), 22) + padRight(cut(safe(names, i), 14), 14)
					+ padLeft(safe(totals, i), 9));
		}

		System.out.println();
		System.out.println(" 총 " + dates.length + "건");

	}

	// 선수별 기록 한 줄
	// 2026-08-05 11시 16분 | 선수명: 홍길동 | 점수목록: 20, 34, ... | 총점: 164점
	public static void printDetailRecord(String date, String name, String[] frames, String total) {

		String scoreList = "";

		for (int i = 0; i < 10; i++) {
			if (i > 0) {
				scoreList += ", ";
			}
			scoreList += safe(frames, i);
		}

		System.out.printf("%s | 선수명: %s | 점수목록: %s | 총점: %s점%n", date, name, scoreList, total);

	}

	// 최고 기록
	public static void printBestRecord(String name, String total) {

		System.out.println();
		System.out.printf(" 🏆 최고 기록: %s (%s점)%n", name, total);

	}

	// 콘솔에서 차지하는 칸 수 (한글 1자 = 2칸)
	private static int width(String value) {

		int result = 0;

		for (int i = 0; i < value.length(); i++) {
			if (value.charAt(i) >= 0x1100) {
				result += 2;
			} else {
				result += 1;
			}
		}

		return result;

	}

	// 뒤에 공백을 채워 폭을 맞춘다 (왼쪽 정렬)
	private static String padRight(String value, int size) {

		String result = value;

		for (int i = width(value); i < size; i++) {
			result += " ";
		}

		return result;

	}

	// 폭을 넘으면 글자 단위로 잘라낸다
	private static String cut(String value, int size) {

		if (width(value) <= size) {
			return value;
		}

		String result = "";

		for (int i = 0; i < value.length(); i++) {

			if (width(result + value.charAt(i)) > size) {
				break;
			}

			result += value.charAt(i);

		}

		return result;

	}

	// 앞에 공백을 채워 폭을 맞춘다 (오른쪽 정렬)
	private static String padLeft(String value, int size) {

		String result = "";

		for (int i = width(value); i < size; i++) {
			result += " ";
		}

		return result + value;

	}

}
