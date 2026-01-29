
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SynthPanel extends JPanel {
    private NotePanel notePanel;

    public SynthPanel(NotePanel notePanel) {
        this.notePanel = notePanel;
        setBackground(Color.DARK_GRAY);
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();
                String note = SoundManager.getSynthNote(keyCode);
                notePanel.addNote(note);
                SoundManager.playSynth(keyCode);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.drawString("Режим синтезатора — используй клавиши ноутбука для игры!", 50, 100);
    }
}
