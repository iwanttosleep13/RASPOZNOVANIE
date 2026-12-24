import java.io.*;
import java.util.Scanner;

public class FileCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("введи путь к файлу: ");
        try (FileInputStream in = new FileInputStream(sc.nextLine())) {
            int a = in.read();
            int b = in.read();
            int c = in.read();
            int d = in.read();
            // проверяем первые байты файла
            if (a == 0xFF && b == 0xD8 && c == 0xFF) {
                System.out.println("JPG");
            } else if (a == 0x89 && b == 0x50 && c == 0x4E && d == 0x47
                    && in.read() == 0x0D && in.read() == 0x0A && in.read() == 0x1A && in.read() == 0x0A) {
                System.out.println("PNG");
            } else if (a == 0x47 && b == 0x49 && c == 0x46) {
                System.out.println("GIF");
            } else if (a == 0x49 && b == 0x44 && c == 0x33) {
                System.out.println("MP3");
            } else {
                System.out.println("неизвестный тип");
            }
        } catch (IOException e) {
            System.out.println("не удалось открыть файл");
        }
        sc.close();
    }
}
