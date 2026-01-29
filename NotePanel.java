
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class NotePanel extends JPanel {
    private List<String> notes = new ArrayList<>();

    public NotePanel() {
        setPreferredSize(new Dimension(900, 100));
        setBackground(new Color(220, 220, 220));
    }

    public void addNote(String note) {
        notes.add(note);
        repaint();
    }

    public void setMelody(List<String> melody) {
        notes = new ArrayList<>(melody);
        repaint();
    }

    public void playMelody() {
        new Thread(() -> {
            for (String note : notes) {
                int key = SoundManager.noteToKey(note);
                SoundManager.playNote(key);
                try { Thread.sleep(400); } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        for (int i = 20; i <= 80; i += 15) {
            g.drawLine(0, i, getWidth(), i);
        }

        for (int i = 0; i < notes.size(); i++) {
            g.drawString(notes.get(i), 20 + i * 30, 50);
        }
    }
}
