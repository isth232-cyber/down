import java.io.*;
import java.net.URL;
import java.nio.file.*;

public class DownloadFile {
    public static void main(String[] args) {
        String fileURL = "https://example.com/task1.pdf";
        String savePath = "task1.pdf";

        try (InputStream in = new URL(fileURL).openStream()) {
            Files.copy(in, Paths.get(savePath), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File downloaded successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
