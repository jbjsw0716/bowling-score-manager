package com.test.java.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

// 경기 기록 파일 저장과 조회 (화면 출력은 하지 않는다)
public class GameFileRepository {

	private static final String FILE_NAME = "data/bowling.txt";

	// 저장 파일의 필드 위치
	public static final int DATE = 0; // 경기 일시
	public static final int NAME = 1; // 선수명
	public static final int FRAME_START = 2; // 1프레임 누적 점수 (10개)
	public static final int TOTAL = 12; // 최종 총점

	/*
	 *
	 * 1번: 특정 플레이어 정보 가져오기
	 *
	 */
	// 이름이 정확히 같은 기록만 돌려준다.
	// contains 로 찾으면 "홍길" 로 "홍길동" 이 걸린다.
	public List<String[]> playerRecord(String playerName) {

		List<String[]> result = new ArrayList<String[]>();
		List<String[]> all = list();

		for (int i = 0; i < all.size(); i++) {
			if (all.get(i)[NAME].trim().equals(playerName)) {
				result.add(all.get(i));
			}
		}

		return result;

	}

	// 기록 전체에서 가장 높은 점수 한 건. 없으면 null.
	public String[] findBest() {
		return findBest(list());
	}

	// 넘겨받은 목록 안에서 최고 점수 (선수별 조회용)
	public String[] findBest(List<String[]> records) {

		String[] best = null;
		int maxTotal = -1;

		for (int i = 0; i < records.size(); i++) {

			try {

				int total = Integer.parseInt(records.get(i)[TOTAL].trim());

				if (total > maxTotal) {
					maxTotal = total;
					best = records.get(i);
				}

			} catch (NumberFormatException e) {
				// 숫자가 아니면 건너뛴다
			}

		}

		return best;

	}

	// 기록 한 건에서 값 꺼내기 (필드 위치를 밖에서 몰라도 되게)
	public String getDate(String[] record) {
		return record[DATE].trim();
	}

	public String getName(String[] record) {
		return record[NAME].trim();
	}

	public String getTotal(String[] record) {
		return record[TOTAL].trim();
	}

	// 1 ~ 10프레임 누적 점수
	public String[] getFrameScores(String[] record) {

		String[] result = new String[10];

		for (int i = 0; i < 10; i++) {
			result[i] = record[FRAME_START + i].trim();
		}

		return result;

	}

	/*
	 *
	 * 2번 : 경기 기록 저장하기
	 *
	 */
	// 성공하면 1, 실패하면 0 을 돌려준다.
	// 안내 문구는 부르는 쪽이 ScoreBoard 로 출력한다.
	public int savePlay(String record) {

		File file = new File(FILE_NAME);

		BufferedWriter writer = null;

		try {

			// data 폴더가 없으면 먼저 만든다
			File parentDir = file.getParentFile();
			if (parentDir != null && !parentDir.exists()) {
				parentDir.mkdirs();
			}

			// 두 번째 인자 true 가 이어쓰기. 빠뜨리면 기존 기록이 지워진다.
			writer = new BufferedWriter(new FileWriter(file, true));
			writer.write(record);
			writer.newLine();

			return 1;

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (writer != null) {
					writer.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return 0;

	}

	/*
	 * 3번 : 경기 기록 읽어서 돌려주기 (화면 출력은 하지 않는다)
	 */
	public List<String[]> list() {

		List<String[]> list = new ArrayList<String[]>();

		File file = new File(FILE_NAME);

		// 파일이 없거나 비어 있으면 빈 목록을 돌려준다
		if (!file.exists() || file.length() == 0) {
			return list;
		}

		BufferedReader reader = null;

		try {

			reader = new BufferedReader(new FileReader(file));

			String line = null;

			while ((line = reader.readLine()) != null) {

				String[] temp = line.split(",");

				// 필드가 13개가 아니면 손상된 줄로 보고 건너뛴다
				if (temp.length < 13) {
					continue;
				}

				list.add(temp);

			}

			return list;

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (reader != null) {
					reader.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return list;

	}

}
