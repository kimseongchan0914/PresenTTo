import javax.swing.*;
import java.awt.*;

/** 모서리가 둥근 버튼 (마우스를 올리면 색이 진해짐) */
public class RoundButton extends JButton {

    private Color color;

    public RoundButton(String text, Color color) {
        super(text);
        this.color = color;
        setFont(new Font("Apple SD Gothic Neo", Font.BOLD, 16));
        setForeground(Color.WHITE);
        setPreferredSize(new Dimension(118, 48));
        setContentAreaFilled(false);   // 원래 배경, 테두리는 안 그림
        setBorderPainted(false);
        setFocusPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(getModel().isRollover() ? color.darker() : color);
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
        super.paintComponent(g);   // 글자는 원래 버튼이 그려 줌
    }
}
