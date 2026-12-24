import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class FileCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("введи путь к файлу: ");
        try (FileInputStream in = new FileInputStream(sc.nextLine())) {
            byte[] bytes = in.readNBytes(8);
            // проверяем начало файла, а не расширение
            String result = "неизвестный тип";
            if (starts(bytes, 0xFF, 0xD8, 0xFF)) result = "JPG";
            else if (starts(bytes, 0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A)) result = "PNG";
            else if (starts(bytes, 0x47, 0x49, 0x46)) result = "GIF";
            else if (starts(bytes, 0x49, 0x44, 0x33)) result = "MP3";
            System.out.println(result);
        } catch (IOException e) {
            System.out.println("не удалось открыть файл");
        }
    }

    static boolean starts(byte[] bytes, int... magic) {
        if (bytes.length < magic.length) return false;
        for (int i = 0; i < magic.length; i++) {
            if ((bytes[i] & 255) != magic[i]) return false;
        }
        return true;
    }
}
