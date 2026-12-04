import java.awt.*;

/**
 * 소음 상태(기분)의 부모 클래스: 조용함 / 주의 / 시끄러움
 *
 * [추상 클래스] 자식 클래스가 이름, 대사, 색, 얼굴을 꼭 만들어야 합니다.
 * [다형성] mood.draw()만 부르면 상태에 맞는 얼굴이 그려집니다.
 */
public abstract class Mood {

    // 상태는 3개뿐이라 미리 하나씩 만들어 두고 같이 씀
    public static final Mood CALM = new Calm();
    public static final Mood WARNING = new Warning();
    public static final Mood ANGRY = new Angry();

    // 소음 크기(0~100)로 상태 고르기
    public static Mood of(int level) {
        if (level >= 70) return ANGRY;
        if (level >= 40) return WARNING;
        return CALM;
    }

    public abstract String getName();     // 예: "조용해요"
    public abstract String getSpeech();   // 말풍선 대사
    public abstract Color getColor();     // 얼굴과 신호등 색
    public abstract int getLight();       // 켜질 신호등 (0 빨강, 1 노랑, 2 초록)
    protected abstract void drawFace(Graphics2D g, int x, int y);   // 눈, 입

    // 동그란 얼굴을 그리고, 눈과 입은 자식이 그림
    public void draw(Graphics2D g, int x, int y) {
        g.setColor(getColor());
        g.fillOval(x - 90, y - 90, 180, 180);
        g.setColor(new Color(60, 50, 40));
        g.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        drawFace(g, x, y);
    }
}
