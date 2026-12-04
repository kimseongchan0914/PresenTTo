import java.awt.*;

/** 조용할 때: 초록불, 웃는 얼굴 */
public class Calm extends Mood {

    @Override
    public String getName() { return "조용해요"; }

    @Override
    public String getSpeech() { return "좋아요, 집중 최고!"; }

    @Override
    public Color getColor() { return new Color(102, 187, 106); }

    @Override
    public int getLight() { return 2; }

    @Override
    protected void drawFace(Graphics2D g, int x, int y) {
        g.fillOval(x - 40, y - 30, 20, 26);   // 눈
        g.fillOval(x + 20, y - 30, 20, 26);
        g.drawArc(x - 40, y - 15, 80, 60, 200, 140);   // 웃는 입
    }
}
