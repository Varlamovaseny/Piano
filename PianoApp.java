package piano;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PianoApp {
    private JFrame frame;
    private JPanel mainPanel;
    private PianoPanel pianoPanel;
    private NotePanel notePanel;
    private SynthPanel synthPanel;

    public PianoApp() {
        frame = new JFrame("Электронное фортепиано");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        // Нотный стан сверху
        notePanel = new NotePanel();
        frame.add(notePanel, BorderLayout.NORTH);

        // Основная панель с фортепиано
        pianoPanel = new PianoPanel(notePanel);
        frame.add(pianoPanel, BorderLayout.CENTER);

        // Панель синтезатора (скрыта по умолчанию)
        synthPanel = new SynthPanel(notePanel);
        synthPanel.setVisible(false);
        frame.add(synthPanel, BorderLayout.CENTER);

        // Переключатель режимов
        JButton switchButton = new JButton("Переключить режим");
        switchButton.addActionListener((ActionEvent e) -> switchMode());
        frame.add(switchButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void switchMode() {
        boolean pianoVisible = pianoPanel.isVisible();
        pianoPanel.setVisible(!pianoVisible);
        synthPanel.setVisible(pianoVisible);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PianoApp::new);
    }
}
