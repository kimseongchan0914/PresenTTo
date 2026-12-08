import javax.sound.sampled.*;

/**
 * 마이크로 소리 크기를 재는 클래스
 *
 * [캡슐화] 마이크는 private으로 숨기고, 밖에서는 getLevel()로 숫자만 받습니다.
 *
 * 원리: 소리는 -128 ~ 127 사이 숫자들로 들어옵니다.
 *       조용하면 0 근처, 시끄러우면 큰 숫자라서 "절댓값의 평균"이 곧 소리 크기입니다.
 */
public class NoiseMeter {

    private TargetDataLine mic;   // [캡슐화] 밖에서 직접 못 만짐
    private byte[] buffer = new byte[16000];
    private int level = 0;         // 소리 크기 (0~100)
    private int sensitivity = 5;   // 민감도 (1~20): 클수록 작은 소리에도 반응

    // 마이크 켜기 (실패하면 false)
    public boolean start() {
        try {
            AudioFormat format = new AudioFormat(16000, 8, 1, true, false);   // 1초에 16000번, 8비트, 모노
            mic = AudioSystem.getTargetDataLine(format);
            mic.open(format);
            mic.start();
            return true;
        } catch (Exception e) {   // [예외 처리] 마이크가 없거나, 권한이 없거나, 이미 다른 곳에서 쓰는 중
            stop();   // 반쯤 열린 마이크를 닫고 null로 (안 그러면 isRunning()이 true로 남음)
            return false;
        }
    }

    public void stop() {
        if (mic != null) {
            mic.close();
            mic = null;
        }
        level = 0;
    }

    public boolean isRunning() { return mic != null; }

    // 지난번 이후로 들어온 소리를 읽어서 크기 계산
    public int getLevel() {
        if (mic == null) return 0;
        int count = mic.read(buffer, 0, Math.min(mic.available(), buffer.length));
        if (count > 0) {
            int now = calcLevel(buffer, count, sensitivity);
            level = (level * 2 + now) / 3;   // 갑자기 튀지 않게 부드럽게
        }
        return level;
    }

    // 소리 숫자들 → 소음 크기(0~100). 마이크 없이도 테스트할 수 있게 따로 뺌
    public static int calcLevel(byte[] data, int count, int sensitivity) {   // [static] 객체 없이 호출
        if (count <= 0) return 0;   // [방어 코드] 0으로 나누기 방지
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += Math.abs(data[i]);
        }
        return Math.min(100, sum * sensitivity / count);   // 평균 × 민감도
    }

    public int getSensitivity() { return sensitivity; }

    public void setSensitivity(int sensitivity) {
        this.sensitivity = Math.max(1, Math.min(20, sensitivity));   // [캡슐화] 1~20 제한
    }
}
