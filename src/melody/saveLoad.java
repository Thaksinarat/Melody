/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package melody;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author LOQ
 */
public class saveLoad {
        private static final String FILE_NAME = "src/Accountplayers/DataUser.txt";
        private static final String UPDATE_FILE_NAME = "src/Accountplayers/temp.txt";
    
    public gameData loadGame(String InputUsername, String InputPass) {
         File file = new File(FILE_NAME);
         if (!file.exists()) {
                JOptionPane.showMessageDialog(null,"File not found","Project-Melody",JOptionPane.ERROR_MESSAGE);
                return null;
         }
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))){ // try with resources เปิดแล้วปิดเองอัตโนมัติ
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] dataList = line.split(";");
                    if (dataList.length < 4) {
                        continue;
                    }
                    if (dataList[0].equals(InputUsername) && dataList[1].equals(InputPass)) {
                        return new gameData(dataList[0], dataList[1], dataList[2], Integer.parseInt(dataList[3]));
                    }
                }
            }catch (FileNotFoundException e){
                    JOptionPane.showMessageDialog(null, "File not found","Project-Melody",JOptionPane.ERROR_MESSAGE);
            }catch (NumberFormatException e){
                    JOptionPane.showMessageDialog(null, "Invalid number format in save file","Project-Melody",JOptionPane.ERROR_MESSAGE);
            }catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Unexpected error: " ,"Project-Melody",JOptionPane.ERROR_MESSAGE);
            }
                JOptionPane.showMessageDialog(null, "User Not Found","Project-Melody",JOptionPane.ERROR_MESSAGE);
                return null;
    }

        public void saveGame(gameData data) {
           File file = new File(FILE_NAME);
           File updateFile = new File(UPDATE_FILE_NAME);
           
            try (BufferedReader reader = new BufferedReader(new FileReader(file));
                    BufferedWriter writer = new BufferedWriter(new FileWriter(updateFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] dataUser = line.split(";");
                    if (dataUser[0].equals(data.getUsername())) {
                        String updateData = String.join(";", new String[] {
                        data.getUsername(), data.getPassword(), data.getName(), String.valueOf(data.getPoint())
                    });
                        writer.write(updateData);
                    }else {
                        writer.write(line);
                    }
                    writer.newLine();
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error: " + e);
            }
            if (file.delete()) {
                updateFile.renameTo(file);
            }
        }
        
}
