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

        // 1. 제목 띠
        g.setPaint(new GradientPaint(0, 0, new Color(56, 142, 60), 540, 0, new Color(156, 204, 101)));
        g.fillRect(0, 0, 540, 76);
        g.setColor(Color.WHITE);
        g.setFont(font(26));
        g.drawString("교실 소음 신호등", 26, 48);

        // 2. 흰 카드
        g.setColor(Color.WHITE);
        g.fillRoundRect(20, 92, 500, 396, 28, 28);

        // 3. 신호등: 지금 상태의 불만 켜고 나머지는 어둡게
        g.setColor(new Color(55, 55, 60));
        g.fillRoundRect(50, 130, 110, 320, 50, 50);
        for (int i = 0; i < 3; i++) {
            if (meter.isRunning() && i == mood.getLight()) {
                g.setColor(lightColors[i]);
            } else {
                g.setColor(new Color(90, 90, 95));
            }
            g.fillOval(65, 145 + i * 100, 80, 80);
        }

        // 4. 말풍선
        String speech = mood.getSpeech();
        if (!meter.isRunning()) {
            speech = "시작 버튼을 눌러 주세요";
        }
        g.setColor(new Color(240, 240, 240));
        g.fillRoundRect(200, 116, 300, 50, 50, 50);
        g.fillOval(343, 172, 14, 10);
        g.setColor(new Color(70, 60, 50));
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

        // 6. 소음 게이지와 기록
        g.setColor(Color.WHITE);
        g.fillRoundRect(20, 502, 500, 124, 28, 28);
        g.setFont(font(15));
        g.setColor(new Color(90, 80, 70));
        g.drawString("소음", 44, 540);
        g.drawString("" + study.getLevel(), 464, 540);
        g.setColor(new Color(238, 238, 238));
        g.fillRoundRect(96, 526, 350, 18, 18, 18);
        g.setColor(mood.getColor());
        g.fillRoundRect(96, 526, study.getLevel() * 350 / 100, 18, 18, 18);
        g.setColor(new Color(150, 140, 130));   // 40, 70 기준선
        g.fillRect(96 + 140, 522, 2, 26);
        g.fillRect(96 + 245, 522, 2, 26);

        g.setColor(new Color(90, 80, 70));
        g.drawString("자습 " + study.getTotalTime() + "     조용 " + study.getQuietTime()
                + "     시끄러움 " + study.getLoudCount() + "번", 44, 578);
        g.drawString("민감도 " + meter.getSensitivity() + "  (높을수록 작은 소리에도 반응)", 44, 608);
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
