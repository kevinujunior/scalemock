public class MemorySink implements Sink {
    
    final Queue<String> lines = new ConcurrentLinkedQueue<>();

    public void write(String line) { 
        lines.add(line); 
    }
}