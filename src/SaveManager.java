import java.io.*;
import java.util.Scanner;

/**
 * plant.txt에 한 줄에 값 하나씩 저장하고 불러옵니다.
 *
 * [파일 입출력] PrintWriter로 쓰고 Scanner로 읽습니다.
 * [예외 처리] 파일이 없거나 깨져도 멈추지 않게 try-catch로 잡습니다.
 */
public class SaveManager {

    public static void save(Plant p) {
        try (PrintWriter out = new PrintWriter("plant.txt")) {
            out.println(p.getKind());
            out.println(p.getName());
            out.println(p.getWater());
            out.println(p.getSun());
            out.println(p.getHealth());
            out.println(p.getDay());
            out.println(p.getGoodDays());
        } catch (IOException e) {
            System.out.println("저장 실패");
        }
    }

    // 저장한 순서대로 읽기 (파일이 없거나 깨졌으면 null)
    public static Plant load() {
        try (Scanner in = new Scanner(new File("plant.txt"))) {
            Plant p = Plant.make(in.nextLine(), in.nextLine());
            p.setWater(in.nextInt());
            p.setSun(in.nextInt());
            p.setHealth(in.nextInt());
            p.setDay(in.nextInt());
            p.setGoodDays(in.nextInt());
            return p;
        } catch (Exception e) {
            return null;
        }
    }
}
