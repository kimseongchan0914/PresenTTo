import java.awt.*;

/**
 * 소음 상태의 부모 클래스와 자식 클래스 3개: 조용함 / 조금 시끄러움 / 너무 시끄러움
 * (자식 클래스는 짧아서 이 파일에 같이 둠)
 *
 * [추상 클래스] 이름, 대사, 색은 부모가 갖고, 눈·입(drawFace)은 자식이 꼭 그려야 합니다.
 * [캡슐화] 값은 private이고 getter로만 읽습니다.
 * [다형성] mood.draw()만 부르면 상태에 맞는 얼굴이 그려집니다.
 */
public abstract class Mood {   // [추상 클래스]

    // 상태는 3개뿐이라 미리 하나씩 만들어 두고 같이 씀
    public static final Mood CALM = new Calm();   // [static final] 하나만 만들어 공유
    public static final Mood WARNING = new Warning();
    public static final Mood ANGRY = new Angry();

    // 소음 크기(0~100)로 상태 고르기
    public static Mood of(int level) {   // [static 메서드] 위에서부터 검사
        if (level >= 70) return ANGRY;
        if (level >= 40) return WARNING;
        return CALM;
    }

    private String name;     // 예: "조용해요"
    private String speech;   // 말풍선 대사
    private Color color;     // 얼굴과 신호등 색
    private int light;       // 켜질 신호등 (0 빨강, 1 노랑, 2 초록)

    public Mood(String name, String speech, Color color, int light) {
        this.name = name;
        this.speech = speech;
        this.color = color;
        this.light = light;
    }

    public String getName() { return name; }
    public String getSpeech() { return speech; }
    public Color getColor() { return color; }
    public int getLight() { return light; }

    // 눈과 입: 자식마다 다르게 그림
    protected abstract void drawFace(Graphics2D g, int x, int y);   // [추상 메서드] 자식이 꼭 구현

    // 동그란 얼굴은 같이 그리고, 눈과 입은 자식에게 맡김
    public void draw(Graphics2D g, int x, int y) {
        g.setColor(color);
        g.fillOval(x - 90, y - 90, 180, 180);
        g.setColor(new Color(60, 50, 40));
        g.setStroke(new BasicStroke(6));
        drawFace(g, x, y);   // [다형성] 실제 자식의 drawFace 실행
    }
}

/** 조용할 때: 초록불, 웃는 얼굴 */
class Calm extends Mood {   // [상속]

    public Calm() {
        super("조용해요", "좋아요, 집중 최고!", new Color(102, 187, 106), 2);
    }

    @Override
    protected void drawFace(Graphics2D g, int x, int y) {   // [오버라이딩]
        g.fillOval(x - 40, y - 30, 20, 26);   // 눈
        g.fillOval(x + 20, y - 30, 20, 26);
        g.drawArc(x - 40, y - 15, 80, 60, 200, 140);   // 웃는 입
    }
}

/** 조금 시끄러울 때: 노란불, 일자 입 + 땀방울 */
class Warning extends Mood {   // [상속]

    public Warning() {
        super("조금 시끄러워요", "조금만 작게 말해요~", new Color(255, 193, 7), 1);
    }

    @Override
    protected void drawFace(Graphics2D g, int x, int y) {   // [오버라이딩]
        g.fillOval(x - 36, y - 24, 16, 16);   // 눈
        g.fillOval(x + 24, y - 24, 16, 16);
        g.drawLine(x - 30, y + 35, x + 30, y + 35);   // 일자 입
        g.setColor(new Color(100, 181, 246));
        g.fillOval(x + 55, y - 55, 16, 24);   // 땀방울
    }
}

/** 너무 시끄러울 때: 빨간불, 화난 얼굴 */
class Angry extends Mood {   // [상속]

    public Angry() {
        super("너무 시끄러워요!", "쉿!! 조용히 해 주세요!", new Color(239, 83, 80), 0);
    }

    @Override
    protected void drawFace(Graphics2D g, int x, int y) {   // [오버라이딩]
        g.drawLine(x - 45, y - 45, x - 15, y - 30);   // 찡그린 눈썹
        g.drawLine(x + 45, y - 45, x + 15, y - 30);
        g.fillOval(x - 38, y - 25, 18, 18);   // 눈
        g.fillOval(x + 20, y - 25, 18, 18);
        g.fillOval(x - 25, y + 15, 50, 40);   // 크게 벌린 입
    }
}
