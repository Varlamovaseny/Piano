package piano;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PianoApp {
    private JFrame frame;
    private PianoPanel pianoPanel;
    private NotePanel notePanel;
    private SynthPanel synthPanel;

    public PianoApp() {
        frame = new JFrame("Электронное фортепиано");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLayout(new BorderLayout());

        notePanel = new NotePanel();
        frame.add(notePanel, BorderLayout.NORTH);

        pianoPanel = new PianoPanel(notePanel);
        frame.add(pianoPanel, BorderLayout.CENTER);

        synthPanel = new SynthPanel(notePanel);
        synthPanel.setVisible(false);
        frame.add(synthPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout());

        JButton switchButton = new JButton("Переключить режим");
        switchButton.addActionListener((ActionEvent e) -> switchMode());
        bottomPanel.add(switchButton);

        JButton playButton = new JButton("Воспроизвести мелодию");
        playButton.addActionListener((ActionEvent e) -> notePanel.playMelody());
        bottomPanel.add(playButton);

        JButton recordButton = new JButton("Запись: Вкл/Выкл");
        recordButton.addActionListener((ActionEvent e) -> pianoPanel.toggleRecording());
        bottomPanel.add(recordButton);

        frame.add(bottomPanel, BorderLayout.SOUTH);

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
