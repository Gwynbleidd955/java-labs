package Lab9;

import java.io.FileInputStream;
import java.io.IOException;

public class Task9 {

    static long longestZeroSequenceLength(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("ім'я файлу = null");
        }
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("ім'я файлу пусте");
        }

        long current = 0;
        long max = 0;
        try (FileInputStream inputStream = new FileInputStream(filename)) {
            byte[] buffer = new byte[8192];
            int n;
            while ((n = inputStream.read(buffer)) != -1) {
                for (int i = 0; i < n; i++) {
                    if (buffer[i] == 0) {
                        current++;
                        if (current > max) {
                            max = current;
                        }
                    } else {
                        current = 0;
                    }
                }
            }
        }
        return max;
    }

    public static void main(String[] args) throws IOException{
        try (java.io.FileOutputStream out = new java.io.FileOutputStream("D:\\textFile\\binary.bin")) {
            out.write(new byte[]{1, 0, 0, 0, 0, 0, 2, 0, 0});
            String[] paths2 = {"D:\\textFile\\binary.bin", "D:\\textFile\\Eichhörnchen_Düsseldorf_Hofgarten_edit.jpg", null, ""};

            for (String path2 : paths2) {
                try {
                    long result = Task9.longestZeroSequenceLength(path2);
                    System.out.println(path2 + " Найдовша послідовність нулів: " + result);
                } catch (IOException e) {
                    System.out.println("Помилка вводу-виводу: " + e.getMessage());
                } catch (IllegalArgumentException | NullPointerException e) {
                    System.out.println("Некоректний аргумент: " + e.getMessage());
                }
            }
        }
    }
}



