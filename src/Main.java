import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 프로그램 창과 버튼 처리
 *
 * [상속] JFrame을 상속해서 창이 됩니다.
 * [인터페이스] ActionListener를 구현해서 버튼 클릭과 타이머를 처리합니다.
 */
public class Main extends JFrame implements ActionListener {   // [상속] [인터페이스 구현]

    private NoiseMeter meter = new NoiseMeter();
    private StudyTime study = new StudyTime();
    private NoiseView view = new NoiseView(study, meter);
    private Timer timer = new Timer(100, this);   // [타이머] 0.1초마다 actionPerformed() 실행
    private JPanel buttons = new JPanel();
    private RoundButton startButton;

    public Main() {
        setTitle("교실 소음 신호등");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        addWindowListener(new WindowAdapter() {   // [익명 클래스] 측정 중에 창을 닫아도 기록은 남기기
            @Override
            public void windowClosing(WindowEvent e) {
                if (timer.isRunning()) stop();
            }
        });

        buttons.setBackground(new Color(255, 248, 231));
        startButton = addButton("시작", new Color(102, 187, 106));
        addButton("더 예민하게", new Color(66, 165, 245));
        addButton("덜 예민하게", new Color(255, 167, 38));
        addButton("기록 보기", new Color(141, 110, 99));

        add(view, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private RoundButton addButton(String text, Color color) {
        RoundButton button = new RoundButton(text, color);
        button.addActionListener(this);
        buttons.add(button);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {   // [이벤트 처리] 버튼, 타이머 모두 여기로
        if (e.getSource() == timer) {   // 0.1초마다: 소리 재서 기록
            int before = study.getLoudCount();
            study.update(meter.getLevel());
            if (study.getLoudCount() > before) shout();   // 빨간불이 새로 켜지면 소리 지르기
            view.repaint();
            return;
        }

        String command = e.getActionCommand();   // 누른 버튼의 글자
        if (command.equals("시작")) start();
        if (command.equals("멈춤")) stop();
        if (command.equals("더 예민하게")) meter.setSensitivity(meter.getSensitivity() + 1);
        if (command.equals("덜 예민하게")) meter.setSensitivity(meter.getSensitivity() - 1);
        if (command.equals("기록 보기")) showRecords();
        view.repaint();
    }

    private void start() {
        if (!meter.start()) {   // 마이크 실패 → 안내창
            JOptionPane.showMessageDialog(this, "마이크를 켤 수 없어요.\n시스템 설정 → 개인정보 보호 → 마이크에서 허용해 주세요.");
            return;
        }
        study.reset();
        timer.start();
        startButton.setText("멈춤");
    }

    private void stop() {
        timer.stop();
        meter.stop();
        startButton.setText("시작");
        if (study.isEmpty()) return;   // 1초도 안 됐으면 기록하지 않음
        String message = "자습 끝!\n" + study.toRecord();
        if (!RecordFile.save(study)) {
            message += "\n(기록 파일에 저장하지 못했어요)";
        }
        JOptionPane.showMessageDialog(this, message);
    }

    // "조용히 해!"라고 말하기 (macOS의 say 명령을 [외부 프로그램 실행])
    private void shout() {
        try {
            new ProcessBuilder("/usr/bin/say", "-v", "Grandpa", "-r", "120", "조용히 해!")   // 낮은 목소리, 천천히(-r 120)
                    .inheritIO().start();   // 출력 통로를 이 프로그램과 같이 써서, 중간에 끊기지 않게
        } catch (Exception e) {   // [예외 처리] say가 없는 컴퓨터(윈도우 등)면 안내만 하고 넘어감
            System.out.println("소리 실패: " + e.getMessage());
        }
    }

    // 기록이 많아져도 창이 커지지 않게 스크롤로 보여 주기
    private void showRecords() {
        JTextArea area = new JTextArea(RecordFile.loadAll(), 12, 40);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "지난 기록", JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {   // [시작점]
        new Main();
    }
}

/** 모서리가 둥근 버튼 (마우스를 올리면 색이 진해짐) */
class RoundButton extends JButton {   // [상속]

    private Color color;

    public RoundButton(String text, Color color) {
        super(text);   // [super] 부모 생성자
        this.color = color;
        setFont(new Font("Apple SD Gothic Neo", Font.BOLD, 16));
        setForeground(Color.WHITE);
        setPreferredSize(new Dimension(118, 48));
        setContentAreaFilled(false);   // 원래 배경, 테두리는 안 그림
        setBorderPainted(false);
        setFocusPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g) {   // [오버라이딩]
        if (getModel().isRollover()) {   // 마우스를 올리면 진하게
            g.setColor(color.darker());
        } else {
            g.setColor(color);
        }
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
        super.paintComponent(g);   // 글자는 원래 버튼이 그려 줌
    }
}
