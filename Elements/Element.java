package Elements;

import java.lang.Runnable;
import Structure.Words;
import java.util.Random;

public class Element implements Runnable {
    protected Words palavras;
    protected Random random = new Random();

    public Element(Words palavras) {
        this.palavras = palavras;
    }

    @Override
    public void run() {
        // Implement the run method
    }
}

