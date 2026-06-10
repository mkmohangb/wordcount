import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class WordCount {

  public static void main(String[] args) throws Exception {
    ArrayBlockingQueue<Page> queue = new ArrayBlockingQueue<Page>(100);
    HashMap<String, Integer> counts = new HashMap<String, Integer>();

    ExecutorService executor = Executors.newCachedThreadPool();
    for (int i = 0; i < 5; ++i)
      executor.execute(new Counter(queue, counts));


    Thread parser = new Thread(new Parser(queue, "C:\\demos\\wordcount\\wordcount\\sample.txt")); // For testing, use a hardcoded file path
    long start = System.currentTimeMillis();
	
    parser.start();
    parser.join();
    queue.put(new EndPage());

    executor.shutdown();
    executor.awaitTermination(10L, TimeUnit.MINUTES);
    long end = System.currentTimeMillis();
    System.out.println("Elapsed time: " + (end - start) + "ms");

    
    for (Map.Entry<String, Integer> e: counts.entrySet()) {
      System.out.println(e);
    }
  }
}
