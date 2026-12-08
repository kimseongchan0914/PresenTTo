import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 자습 시간 기록: 전체 시간, 조용했던 시간, 시끄러웠던 횟수
 *
 * [캡슐화] 값은 private이고 update()로만 바뀝니다.
 * [인터페이스] Recordable을 구현해서 RecordFile에 저장될 수 있습니다.
 */
public class StudyTime implements Recordable {   // [인터페이스 구현]

    private int level = 0;          // 지금 소음 크기
    private Mood mood = Mood.CALM;  // 지금 상태
    private int ticks = 0;          // 전체 시간 (0.1초 단위)
    private int quietTicks = 0;     // 조용했던 시간 (0.1초 단위)
    private int loudCount = 0;      // 시끄러웠던 횟수
    private int lastLoudTick = -100; // 마지막으로 빨간불이었던 때 (-100: 첫 빨간불은 바로 셈)

    // 0.1초마다 불림
    public void update(int level) {
        this.level = level;
        this.mood = Mood.of(level);
        if (mood == Mood.ANGRY) {   // [==] 같은 static 객체라 == 비교
            if (ticks - lastLoudTick > 30) {   // [버그 수정] 30 = 3초
                loudCount++;   // 3초 넘게 빨간불이 아니다가 다시 켜질 때만 1번으로 셈
            }
            lastLoudTick = ticks;
        }
        ticks++;
        if (mood == Mood.CALM) {
            quietTicks++;
        }
    }

    public void reset() {
        level = 0;
        mood = Mood.CALM;
        ticks = 0;
        quietTicks = 0;
        loudCount = 0;
        lastLoudTick = -100;
    }

    public int getLevel() { return level; }
    public Mood getMood() { return mood; }
    public int getLoudCount() { return loudCount; }
    public String getTotalTime() { return toText(ticks); }
    public String getQuietTime() { return toText(quietTicks); }
    public boolean isEmpty() { return ticks < 10; }   // 1초도 안 됨

    // 0.1초 단위 숫자를 "3분 20초"로
    public static String toText(int ticks) {   // [static]
        int seconds = ticks / 10;
        return seconds / 60 + "분 " + seconds % 60 + "초";
    }

    // 기록 파일에 쓸 한 줄
    @Override
    public String toRecord() {   // [오버라이딩] Recordable의 메서드
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        return now + "  자습 " + getTotalTime() + " / 조용 " + getQuietTime() + " / 시끄러움 " + loudCount + "번";
    }
}
