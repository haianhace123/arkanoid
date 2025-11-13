package com.example.arkanoid1;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class SaveManager {
    private static final String SAVE_DIR = "saves";

    static {
        File dir = new File(SAVE_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public static void saveGame(GameState state) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File file = new File(SAVE_DIR + "/save_" + timestamp + ".dat");

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(state);
            System.out.println("✅ Saved: " + file.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<File> listSaves() {
        File dir = new File(SAVE_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));

        if (files == null) {
            return new ArrayList<>();
        }

        Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());
        return new ArrayList<>(Arrays.asList(files));
    }

    public static GameState loadGame(File file) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (GameState) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}