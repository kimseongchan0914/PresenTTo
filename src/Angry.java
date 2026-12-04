import java.awt.*;

/** 너무 시끄러울 때: 빨간불, 화난 얼굴 */
public class Angry extends Mood {

    @Override
    public String getName() { return "너무 시끄러워요!"; }

    @Override
    public String getSpeech() { return "쉿!! 조용히 해 주세요!"; }

    @Override
    public Color getColor() { return new Color(239, 83, 80); }

    @Override
    public int getLight() { return 0; }

    @Override
    protected void drawFace(Graphics2D g, int x, int y) {
        g.drawLine(x - 45, y - 45, x - 15, y - 30);   // 찡그린 눈썹
        g.drawLine(x + 45, y - 45, x + 15, y - 30);
        g.fillOval(x - 38, y - 25, 18, 18);   // 눈
        g.fillOval(x + 20, y - 25, 18, 18);
        g.fillOval(x - 25, y + 15, 50, 40);   // 크게 벌린 입
    }
}
