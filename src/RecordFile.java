import java.io.*;
import java.util.Scanner;

/**
 * record.txt에 자습 기록을 한 줄씩 쌓고, 모두 읽어 옵니다.
 *
 * [파일 입출력] FileWriter(이어 쓰기)와 Scanner를 씁니다.
 * [예외 처리] 파일이 없어도 멈추지 않게 try-catch로 잡습니다.
 */
public class RecordFile {

    public static void save(String line) {
        try (PrintWriter out = new PrintWriter(new FileWriter("record.txt", true))) {   // true: 뒤에 이어 쓰기
            out.println(line);
        } catch (IOException e) {
            System.out.println("저장 실패");
        }
    }

    public static String loadAll() {
        try (Scanner in = new Scanner(new File("record.txt"))) {
            String all = "";
            while (in.hasNextLine()) {
                all += in.nextLine() + "\n";
            }
            return all;
        } catch (Exception e) {
            return "아직 기록이 없어요.";
        }
    }
}
