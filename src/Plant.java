import java.awt.*;

/**
 * 모든 식물의 부모 클래스
 *
 * [추상 클래스] new Plant()는 못 하고, 자식 클래스로만 만듭니다.
 * [캡슐화] 변수는 모두 private이고 getter / setter로만 바꿉니다. (값은 0~100)
 */
public abstract class Plant {

    private String name;
    private int water = 50;     // 수분
    private int sun = 50;       // 햇빛
    private int health = 60;    // 건강
    private int day = 1;        // 며칠째
    private int goodDays = 0;   // 건강하게 보낸 날 수

    public Plant(String name) {
        this.name = name;
    }

    // 종류 이름으로 식물 만들기 (새로 시작할 때, 불러올 때 같이 씀)
    public static Plant make(String kind, String name) {
        if (kind.equals("몬스테라")) {
            return new Monstera(name);
        } else if (kind.equals("해바라기")) {
            return new Sunflower(name);
        }
        return new Cactus(name);
    }

    // 자식 클래스가 꼭 만들어야 하는 메소드
    public abstract String getKind();
    public abstract String getSpeech();
    public abstract void draw(Graphics2D g, int x, int y, Color leaf);

    public void water() { setWater(water + 20); }
    public void sunbathe() { setSun(sun + 20); }
    public void feed() { setHealth(health + 10); }

    // 하루 보내기: 자식이 수분/햇빛/건강을 바꾼 뒤 super.nextDay()로 부름
    public void nextDay() {
        day++;
        if (health >= 60) {
            goodDays++;
        }
    }

    // 건강한 날 3일마다 한 단계 (0 씨앗, 1 새싹, 2 줄기, 3 꽃)
    public int getStage() { return Math.min(goodDays / 3, 3); }
    public String getStageName() { return new String[]{"씨앗", "새싹", "줄기", "꽃"}[getStage()]; }

    public String getName() { return name; }
    public int getWater() { return water; }
    public int getSun() { return sun; }
    public int getHealth() { return health; }
    public int getDay() { return day; }
    public int getGoodDays() { return goodDays; }

    // Math.max / Math.min으로 0~100 안에 가두기
    public void setWater(int water) { this.water = Math.max(0, Math.min(100, water)); }
    public void setSun(int sun) { this.sun = Math.max(0, Math.min(100, sun)); }
    public void setHealth(int health) { this.health = Math.max(0, Math.min(100, health)); }
    public void setDay(int day) { this.day = day; }
    public void setGoodDays(int goodDays) { this.goodDays = goodDays; }
}
