
import javax.sound.midi.*;

public class SoundManager {
    private static Synthesizer synth;
    private static MidiChannel channel;

    static {
        try {
            synth = MidiSystem.getSynthesizer();
            synth.open();
            channel = synth.getChannels()[0];
        } catch (MidiUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void playNote(int key) {
        channel.noteOn(60 + key, 600);
        try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        channel.noteOff(60 + key);
    }

    public static String getNoteName(int key) {
        String[] names = {"C", "D", "E", "F", "G", "A", "B"};
        return names[key % 7];
    }

    public static int noteToKey(String note) {
        switch (note) {
            case "C": return 0;
            case "D": return 1;
            case "E": return 2;
            case "F": return 3;
            case "G": return 4;
            case "A": return 5;
            case "B": return 6;
            default: return 0;
        }
    }
    public static String getSynthNote(int keyCode) {
    return "K" + keyCode;
}
public static void playSynth(int keyCode) {
    try {
        int key = (keyCode % 12) + 60; 
        channel.programChange(keyCode % 128); 
        channel.noteOn(key, 600);
        Thread.sleep(200); 
        channel.noteOff(key); 
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}
}
