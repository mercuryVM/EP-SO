package Structure;

import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.Semaphore;

public class Words {
    public int readerCount = 0;
    public Semaphore readerMutex = new Semaphore(1);
    public Semaphore writerMutex = new Semaphore(1);

    private List<String> palavras;

    public Words(List<String> palavras) {
        this.palavras = palavras;
    }

    public void Write(int index) {
        palavras.set(index, "MODIFICADO");
    }

    public String Read(int index) {
        return palavras.get(index);
    }

    public int size() {
        return palavras.size();
    }
}