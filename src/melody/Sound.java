/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package melody;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JOptionPane;

/**
 *
 * @author LOQ
 */
public class Sound {
    private static Sound onlySound;
    private Clip nowClip;
    
    private Sound() {}
    
    public static Sound getOnlySound() {
        if (onlySound == null) {
            onlySound = new Sound();
        }
        return onlySound;
    }
    
    public void playSound(String filename) {    
        closeSound();
        try {
            File soundFile = new File(filename);
            AudioInputStream audio = AudioSystem.getAudioInputStream(soundFile);
            nowClip = AudioSystem.getClip();
            nowClip.open(audio);
            nowClip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " +  e + " Cannot Open this sound.");
        }
    }
    
    public void closeSound() {
        if (nowClip != null && nowClip.isRunning()) {
            nowClip.stop();
            nowClip.close();
        }
    }
    
    public void endingSound() {
        playSound("src/sound/ending");
    }
    
    public void startSound() {
        playSound("src/sound/Opening");
    }
    
    public void bgSound() {
        playSound("src/sound/background");
    }
    
    public void candy() {
        playSound("src/sound/candy");
    }
    
    public void far() {
        playSound("src/sound/far_is_near");
    }
    
    public void seeyou() {
        playSound("src/sound/see_you_again");
    }
}
