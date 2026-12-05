package Lab9;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task5 {
    static long numberOfWords(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("ім'я = null");
        }
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("пустий файл");
        }
        long count = 0;
        try (FileReader fr = new FileReader(filename);
             BufferedReader br = new BufferedReader(fr)) {

            String line;
            while ((line = br.readLine()) != null) {
                boolean inWord = false;
                for (int i = 0; i < line.length(); i++) {
                    if (!Character.isWhitespace(line.charAt(i))) {
                        if (!inWord) {
                            count++;
                            inWord = true;
                        }
                    } else {
                        inWord = false;
                    }
                }
            }
        }
        return count;
    }


        public static void main(String[] args) throws IOException {
            String[] paths = {"D:\\textFile\\File.txt", "D:\\textFile\\HelloWorld.txt", "D:\\textFile\\doesn'tExist.txt", null};

            for (String path : paths) {
                try {
                    long result = Task5.numberOfWords(path);
                    System.out.println(path + " Кількість слів: " + result);
                } catch (IOException e) {
                    System.out.println("Помилка вводу-виводу: " + e.getMessage());
                } catch (IllegalArgumentException | NullPointerException e) {
                    System.out.println("Некоректний аргумент: " + e.getMessage());
                }
            }
        }
    }

