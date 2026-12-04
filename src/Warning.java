import java.awt.*;

/** 조금 시끄러울 때: 노란불, 눈치 보는 얼굴 + 땀방울 */
public class Warning extends Mood {

    @Override
    public String getName() { return "조금 시끄러워요"; }

    @Override
    public String getSpeech() { return "조금만 작게 말해요~"; }

    @Override
    public Color getColor() { return new Color(255, 193, 7); }

    @Override
    public int getLight() { return 1; }

    @Override
    protected void drawFace(Graphics2D g, int x, int y) {
        g.fillOval(x - 36, y - 24, 16, 16);   // 옆을 보는 눈
        g.fillOval(x + 24, y - 24, 16, 16);
        g.drawLine(x - 30, y + 35, x + 30, y + 35);   // 일자 입
        g.setColor(new Color(100, 181, 246));
        g.fillOval(x + 55, y - 55, 16, 24);   // 땀방울
    }
}
