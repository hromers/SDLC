import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class MainView extends JFrame implements PropertyChangeListener {
    private final FatLossModel model;
    private final FatLossController controller;
    private final JLabel input = new JLabel("Данные еще не введены");
    private final JLabel result = new JLabel("Введите данные для расчета", SwingConstants.CENTER);
    private final PulseRangeScale pulseRangeScale = new PulseRangeScale();
    private final JButton copy = new JButton("Копировать результат");

    public MainView(FatLossModel model, FatLossController controller) {
        super("Идеальное похудение");
        this.model = model;
        this.controller = controller;
        model.addPropertyChangeListener(this);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));
        JPanel header = new JPanel(new GridLayout(3, 1, 0, 8));
        JLabel title = new JLabel("Расчет тренировочного пульса");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        header.add(title);
        header.add(new JLabel("Формула Карвонена · 50–70% резерва пульса с поправкой по тренажеру"));
        header.add(input);
        content.add(header, BorderLayout.NORTH);

        result.setFont(result.getFont().deriveFont(Font.BOLD, 18f));
        JPanel resultPanel = new JPanel(new GridBagLayout());
        resultPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEtchedBorder(),
            BorderFactory.createEmptyBorder(20, 12, 20, 12)
        ));
        JPanel resultContent = new JPanel(new BorderLayout(0, 8));
        resultContent.setOpaque(false);
        resultContent.add(result, BorderLayout.NORTH);
        resultContent.add(pulseRangeScale, BorderLayout.CENTER);
        resultPanel.add(resultContent);
        content.add(resultPanel, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout(0, 12));
        footer.add(new JLabel("Учебный расчет. Не является медицинской рекомендацией."), BorderLayout.NORTH);
        JButton button = new JButton("Ввод данных");
        button.addActionListener(event -> new InputDialog(this, model, controller).setVisible(true));
        JPanel actions = new JPanel(new GridLayout(1, 2, 8, 0));
        actions.add(button);
        copy.setEnabled(false);
        copy.addActionListener(event -> copyResult());
        actions.add(copy);
        footer.add(actions, BorderLayout.SOUTH);
        content.add(footer, BorderLayout.SOUTH);
        setContentPane(content);
        setMinimumSize(new Dimension(680, 350));
        pack();
        setLocationRelativeTo(null);
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if ("calculationResult".equals(event.getPropertyName())) {
            input.setText(String.format("%d лет · пульс покоя %d уд/мин · %s",
                model.getLastAge(), model.getLastRestingPulse(), model.getLastEquipment()));
            int startPulse = model.getStartPulse();
            int targetPulse = model.getTargetPulse();
            result.setText(String.format("Начальный: %d уд/мин     Целевой: %d уд/мин",
                startPulse, targetPulse));
            pulseRangeScale.setRange(startPulse, targetPulse);
            copy.setEnabled(true);
        }
    }

    private void copyResult() {
        String text = String.format("Возраст: %d лет%nПульс покоя: %d уд/мин%nТренажер: %s%n"
                + "Начальный пульс: %d уд/мин%nЦелевой пульс: %d уд/мин%nУчебный расчет. Не является медицинской рекомендацией.",
            model.getLastAge(), model.getLastRestingPulse(), model.getLastEquipment(),
            model.getStartPulse(), model.getTargetPulse());
        try {
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(text), null);
        } catch (IllegalStateException | SecurityException | HeadlessException exception) {
            JOptionPane.showMessageDialog(this, "Буфер обмена недоступен. Результат сохранен в окне.",
                "Ошибка копирования", JOptionPane.WARNING_MESSAGE);
        }
    }
}
