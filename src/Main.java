import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 프로그램 창과 버튼 처리
 *
 * [인터페이스] ActionListener를 구현해서 버튼 클릭을 처리합니다.
 * [다형성] Plant 변수 하나로 선인장 / 몬스테라 / 해바라기를 똑같이 다룹니다.
 */
public class Main extends JFrame implements ActionListener {

    private Plant plant;   // 어떤 식물이든 담을 수 있음
    private PlantView view = new PlantView();
    private JPanel buttons = new JPanel();

    public Main() {
        setTitle("우리집 반려식물");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        buttons.setBackground(new Color(255, 248, 231));
        addButton("물 주기", new Color(66, 165, 245));
        addButton("햇빛 쬐기", new Color(255, 167, 38));
        addButton("영양제", new Color(102, 187, 106));
        addButton("하루 보내기", new Color(141, 110, 99));

        add(view, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        // 저장된 식물이 있으면 이어서 키울지 묻기
        plant = SaveManager.load();
        if (plant == null || JOptionPane.showConfirmDialog(this,
                plant.getName() + "을(를) 이어서 키울까요?") != JOptionPane.YES_OPTION) {
            newPlant();
        }
        view.setPlant(plant);
    }

    private void addButton(String text, Color color) {
        RoundButton button = new RoundButton(text, color);
        button.addActionListener(this);   // 누르면 actionPerformed() 실행
        buttons.add(button);
    }

    // 새 식물 고르고 이름 짓기
    private void newPlant() {
        String[] kinds = {"선인장", "몬스테라", "해바라기"};
        // 버튼 3개짜리 창: 누른 버튼 번호(0, 1, 2)가 돌아옴 (창을 닫으면 -1)
        int choice = JOptionPane.showOptionDialog(this, "어떤 식물을 키울까요?", "식물 고르기",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, kinds, kinds[0]);
        String name = JOptionPane.showInputDialog(this, "이름을 지어 주세요");
        if (name == null || name.isEmpty()) {
            name = "초록이";
        }
        plant = Plant.make(kinds[Math.max(choice, 0)], name);
        view.setPlant(plant);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int oldStage = plant.getStage();
        String command = e.getActionCommand();   // 누른 버튼의 글자

        // 다형성: 어떤 식물이든 똑같이 plant.water()처럼 부름
        if (command.equals("물 주기")) plant.water();
        if (command.equals("햇빛 쬐기")) plant.sunbathe();
        if (command.equals("영양제")) plant.feed();
        if (command.equals("하루 보내기")) plant.nextDay();
        view.repaint();

        if (plant.getHealth() == 0) {
            JOptionPane.showMessageDialog(this, "시들었어요... 처음부터 다시 시작해요.");
            newPlant();
        } else if (plant.getStage() == 3 && oldStage < 3) {
            JOptionPane.showMessageDialog(this, "키우기 성공! 꽃이 피었어요!");
        } else if (plant.getStage() > oldStage) {
            JOptionPane.showMessageDialog(this, "쑥쑥! " + plant.getStageName() + " 단계가 되었어요.");
        }
        SaveManager.save(plant);
    }

    public static void main(String[] args) {
        new Main();
    }
}
