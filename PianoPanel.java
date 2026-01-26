package piano;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class PianoPanel extends JPanel {
    private NotePanel notePanel;
    private boolean isRecording = false;
    private List<String> recordedMelody = new ArrayList<>();

    public PianoPanel(NotePanel notePanel) {
        this.notePanel = notePanel;
        setPreferredSize(new Dimension(900, 300));
        setBackground(new Color(240, 240, 240));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int key = e.getX() / 40; // грубо 20 клавиш
                String note = SoundManager.getNoteName(key);
                notePanel.addNote(note);
                SoundManager.playNote(key);

                if (isRecording) {
                    recordedMelody.add(note);
                }

                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < 20; i++) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setPaint(new GradientPaint(i*40, 0, Color.WHITE, i*40, 200, Color.LIGHT_GRAY));
            g2d.fillRect(i * 40, 0, 40, 200);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(i * 40, 0, 40, 200);
        }
    }

    public void toggleRecording() {
        isRecording = !isRecording;
        if (!isRecording && !recordedMelody.isEmpty()) {
            notePanel.setMelody(recordedMelody);
        }
    }
}
