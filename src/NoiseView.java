import javax.swing.*;
import java.awt.*;

/**
 * 신호등, 얼굴, 말풍선, 소음 게이지를 그리는 패널
 *
 * [상속] JPanel을 상속하고 paintComponent()를 오버라이딩해서 직접 그립니다.
 * [다형성] mood.draw()를 부르면 상태에 맞는 얼굴이 그려집니다.
 */
public class NoiseView extends JPanel {

    private StudyTime study;
    private NoiseMeter meter;
    private Color[] lightColors = {new Color(239, 83, 80), new Color(255, 193, 7), new Color(102, 187, 106)};
    private Color textColor = new Color(90, 80, 70);

    public NoiseView(StudyTime study, NoiseMeter meter) {
        this.study = study;
        this.meter = meter;
        setBackground(new Color(255, 248, 231));
        setPreferredSize(new Dimension(540, 640));
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Mood mood = study.getMood();
        int level = study.getLevel();
        if (!meter.isRunning()) {   // 멈춰 있을 때는 마지막 화난 얼굴 대신 기본 얼굴, 게이지 0
            mood = Mood.CALM;
            level = 0;
        }

        // 1. 제목 띠: 지금 상태 색으로 바뀜
        g.setPaint(new GradientPaint(0, 0, mood.getColor().darker(), 540, 0, mood.getColor()));
        g.fillRect(0, 0, 540, 76);
        g.setColor(Color.WHITE);
        g.setFont(font(26));
        g.drawString("교실 소음 신호등", 26, 48);
        g.setFont(font(15));
        if (!meter.isRunning()) {
            g.drawString("대기 중", 450, 46);
        } else if (System.currentTimeMillis() / 500 % 2 == 0) {   // 0.5초마다 깜빡임
            g.drawString("● 측정 중", 430, 46);
        }

        // 2. 위쪽 카드
        drawCard(g, 20, 92, 500, 396);

        // 3. 신호등: 지금 상태의 불만 켜고 빛이 번지게
        g.setColor(new Color(55, 55, 60));
        g.fillRoundRect(50, 130, 110, 320, 50, 50);
        for (int i = 0; i < 3; i++) {
            int y = 145 + i * 100;
            if (meter.isRunning() && i == mood.getLight()) {
                Color c = lightColors[i];
                g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 70));   // 반투명 빛
                g.fillOval(55, y - 10, 100, 100);
                g.setColor(c);
            } else {
                g.setColor(new Color(90, 90, 95));
            }
            g.fillOval(65, y, 80, 80);
        }

        // 4. 말풍선 (꼬리가 얼굴을 가리킴)
        String speech = mood.getSpeech();
        if (!meter.isRunning()) {
            speech = "시작 버튼을 눌러 주세요";
        }
        g.setColor(new Color(243, 240, 235));
        g.fillRoundRect(200, 116, 300, 50, 50, 50);
        g.fillPolygon(new int[]{338, 362, 350}, new int[]{164, 164, 184}, 3);
        g.setColor(textColor);
        g.setFont(font(18));
        drawCenter(g, speech, 350, 148);

        // 5. 얼굴 (시끄러우면 부들부들 떨림)
        int x = 350;
        if (mood == Mood.ANGRY) {
            x += (int) (Math.random() * 9) - 4;
        }
        mood.draw(g, x, 300);
        g.setColor(mood.getColor().darker());
        g.setFont(font(22));
        drawCenter(g, mood.getName(), 350, 440);

        // 6. 아래쪽 카드: 소음 게이지
        drawCard(g, 20, 502, 500, 124);
        g.setFont(font(15));
        g.setColor(textColor);
        g.drawString("소음", 44, 532);
        g.drawString("" + level, 470, 532);
        g.setColor(new Color(238, 238, 238));
        g.fillRoundRect(96, 518, 360, 18, 18, 18);
        g.setColor(mood.getColor());
        g.fillRoundRect(96, 518, level * 360 / 100, 18, 18, 18);
        g.setColor(new Color(150, 140, 130));   // 40, 70 기준선
        g.fillRect(96 + 144, 514, 2, 26);
        g.fillRect(96 + 252, 514, 2, 26);

        // 7. 기록 타일 4개
        drawTile(g, 36, "자습 시간", study.getTotalTime());
        drawTile(g, 154, "조용한 시간", study.getQuietTime());
        drawTile(g, 272, "시끄러움", study.getLoudCount() + "번");
        drawTile(g, 390, "민감도", meter.getSensitivity() + " / 20");
    }

    // 흰 카드 + 아래에 살짝 그림자
    private void drawCard(Graphics2D g, int x, int y, int w, int h) {
        g.setColor(new Color(235, 225, 205));
        g.fillRoundRect(x, y + 4, w, h, 28, 28);
        g.setColor(Color.WHITE);
        g.fillRoundRect(x, y, w, h, 28, 28);
    }

    // 작은 타일: 위에 이름, 아래에 값
    private void drawTile(Graphics2D g, int x, String label, String value) {
        g.setColor(new Color(248, 244, 236));
        g.fillRoundRect(x, 552, 110, 60, 16, 16);
        g.setColor(new Color(150, 140, 130));
        g.setFont(font(12));
        drawCenter(g, label, x + 55, 574);
        g.setColor(textColor);
        g.setFont(font(17));
        drawCenter(g, value, x + 55, 600);
    }

    private Font font(int size) {
        return new Font("Apple SD Gothic Neo", Font.BOLD, size);
    }

    // 글자를 x 위치 가운데에 맞춰 쓰기
    private void drawCenter(Graphics2D g, String text, int x, int y) {
        int width = g.getFontMetrics().stringWidth(text);
        g.drawString(text, x - width / 2, y);
    }
}
