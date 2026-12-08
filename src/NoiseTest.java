/**
 * 마이크 없이 핵심 계산을 확인하는 테스트 (실행: NoiseTest의 main)
 *
 * 여러 가지 입력값(경계값, 0, 최댓값, 범위 밖 값)을 넣고 기대한 값이 나오는지 비교합니다.
 */
public class NoiseTest {

    private static int pass = 0;
    private static int fail = 0;

    public static void main(String[] args) {
        // 1. [경계값 테스트] 소음 크기 → 신호등 상태 (경계값 39/40, 69/70)
        check("0 → 초록", Mood.of(0), Mood.CALM);
        check("39 → 초록", Mood.of(39), Mood.CALM);
        check("40 → 노랑", Mood.of(40), Mood.WARNING);
        check("69 → 노랑", Mood.of(69), Mood.WARNING);
        check("70 → 빨강", Mood.of(70), Mood.ANGRY);
        check("100 → 빨강", Mood.of(100), Mood.ANGRY);

        // 2. 소리 숫자 → 소음 크기
        check("소리 없음", NoiseMeter.calcLevel(new byte[]{0, 0, 0, 0}, 4, 5), 0);
        check("평균 10 × 민감도 5", NoiseMeter.calcLevel(new byte[]{10, -10, 10, -10}, 4, 5), 50);
        check("100 넘으면 100", NoiseMeter.calcLevel(new byte[]{127, -128}, 2, 20), 100);
        check("가장 작은 값 -128", NoiseMeter.calcLevel(new byte[]{-128}, 1, 1), 100);
        check("읽은 개수 0 (0으로 나누기)", NoiseMeter.calcLevel(new byte[10], 0, 5), 0);

        // 3. 민감도는 1~20을 벗어나지 않음
        NoiseMeter meter = new NoiseMeter();
        meter.setSensitivity(0);
        check("민감도 0 → 1", meter.getSensitivity(), 1);
        meter.setSensitivity(25);
        check("민감도 25 → 20", meter.getSensitivity(), 20);
        meter.setSensitivity(-5);
        check("민감도 -5 → 1", meter.getSensitivity(), 1);

        // 4. 시간 글자
        check("0초", StudyTime.toText(0), "0분 0초");
        check("59.9초", StudyTime.toText(599), "0분 59초");
        check("60초", StudyTime.toText(600), "1분 0초");

        // 5. 자습 기록: 조용한 시간, 시끄러움 횟수
        StudyTime study = new StudyTime();
        feed(study, 20, 100);   // 10초 조용
        feed(study, 50, 50);    // 5초 노랑
        check("조용한 시간", study.getQuietTime(), "0분 10초");
        check("전체 시간", study.getTotalTime(), "0분 15초");

        feed(study, 80, 10);    // 빨간불 1번
        check("빨간불 1번", study.getLoudCount(), 1);

        for (int i = 0; i < 10; i++) {   // 69와 70을 왔다 갔다 해도 1번으로
            feed(study, 69, 1);
            feed(study, 70, 1);
        }
        check("경계에서 깜빡여도 1번", study.getLoudCount(), 1);

        feed(study, 20, 50);    // 5초 조용하다가
        feed(study, 90, 5);     // 다시 빨간불
        check("조용해진 뒤 다시 시끄러우면 2번", study.getLoudCount(), 2);

        study.reset();
        check("reset 후 0번", study.getLoudCount(), 0);
        check("reset 후 기록 없음", study.isEmpty(), true);

        System.out.println();
        System.out.println("통과 " + pass + "개 / 실패 " + fail + "개");
    }

    // 같은 소음 크기를 count번(0.1초씩) 넣기
    private static void feed(StudyTime study, int level, int count) {
        for (int i = 0; i < count; i++) {
            study.update(level);
        }
    }

    private static void check(String name, Object actual, Object expected) {   // [Object] 어떤 값이든 비교
        if (actual.equals(expected)) {   // [equals] 값이 같은지
            pass++;
            System.out.println("[통과] " + name);
        } else {
            fail++;
            System.out.println("[실패] " + name + " → 기대 " + expected + ", 실제 " + actual);
        }
    }
}
