import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Queue;

public class Parser implements Runnable {

    private final Queue<Page> queue;
    private final String filePath;

    public Parser(Queue<Page> queue, String filePath) {
        this.queue = queue;
        this.filePath = filePath;
    }

    @Override
    public void run() {
        File file = new File(filePath);
        try {
            String content = new String(Files.readAllBytes(file.toPath()));
            String title = file.getName(); // Use file name as title
            String[] lines = content.split("\r?\n");
            StringBuilder pageText = new StringBuilder();
            int emptyCount = 0;
            int pageNum = 1;
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    emptyCount++;
                } else {
                    emptyCount = 0;
                }
                pageText.append(line).append(System.lineSeparator());
                if (emptyCount == 2) {
                    // Remove trailing empty lines
                    String pageContent = pageText.toString().replaceAll("(\r?\n)*$", "");
                    queue.add(new TextPage(title + " - Page " + pageNum, pageContent));
                    pageNum++;
                    pageText.setLength(0);
                    emptyCount = 0;
                }
            }
            // Add last page if any content remains
            if (pageText.length() > 0) {
                String pageContent = pageText.toString().replaceAll("(\r?\n)*$", "");
                if (!pageContent.trim().isEmpty()) {
                    queue.add(new TextPage(title + " - Page " + pageNum, pageContent));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
