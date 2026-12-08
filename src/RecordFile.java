import java.io.*;
import java.util.Scanner;

/**
 * record.txt에 자습 기록을 한 줄씩 쌓고, 모두 읽어 옵니다.
 *
 * [파일 입출력] FileWriter(이어 쓰기)와 Scanner를 씁니다.
 * [예외 처리] 파일이 없거나 쓸 수 없어도 멈추지 않게 try-catch로 잡습니다.
 * [인터페이스] Recordable이면 무엇이든 저장합니다.
 */
public class RecordFile {

    private static final String FILE_NAME = "record.txt";   // [상수]

    // 저장에 성공하면 true
    public static boolean save(Recordable item) {   // [인터페이스 타입] Recordable이면 다 받음
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {   // [try-with-resources] 자동으로 닫힘, true: 이어 쓰기
            out.println(item.toRecord());
            return true;
        } catch (IOException e) {   // [예외 처리] 저장 실패
            System.out.println("저장 실패: " + e.getMessage());
            return false;
        }
    }

    public static String loadAll() {
        try (Scanner in = new Scanner(new File(FILE_NAME))) {
            String all = "";
            while (in.hasNextLine()) {   // [파일 읽기] 한 줄씩
                all += in.nextLine() + "\n";
            }
            if (all.isEmpty()) {
                return "아직 기록이 없어요.";
            }
            return all;
        } catch (FileNotFoundException e) {   // [예외 처리] 한 번도 저장 안 해서 파일이 없을 때
            return "아직 기록이 없어요.";
        }
    }
}

/**
 * 기록 파일에 한 줄로 저장할 수 있는 것
 *
 * [인터페이스] RecordFile은 StudyTime을 몰라도 되고, toRecord()만 있으면 저장합니다.
 *             나중에 다른 기록(예: 반별 통계)이 생겨도 이 인터페이스만 구현하면 됩니다.
 */
interface Recordable {   // [인터페이스]
    String toRecord();   // 파일에 쓸 한 줄
}
