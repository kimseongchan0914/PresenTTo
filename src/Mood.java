import java.awt.*;

/**
 * 소음 상태(기분)의 부모 클래스와 자식 클래스 3개: 조용함 / 주의 / 시끄러움
 * (자식 클래스는 짧아서 이 파일에 같이 둠)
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

/** 조용할 때: 초록불, 웃는 얼굴 */
class Calm extends Mood {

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

/** 조금 시끄러울 때: 노란불, 눈치 보는 얼굴 + 땀방울 */
class Warning extends Mood {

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

/** 너무 시끄러울 때: 빨간불, 화난 얼굴 */
class Angry extends Mood {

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
