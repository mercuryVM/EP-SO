package Elements;

import Structure.Words;
import java.util.Random;

public class Reader extends Element {

    private String palavraLida;

    private boolean runSimultaneo;

    public Reader(Words palavras, boolean runSimultaneo) {
        super(palavras);
        this.runSimultaneo = runSimultaneo;
    }

    @Override
    public void run() {
        if (runSimultaneo)
            runSimultaneo();
        else    
            runExclusivo();
    }
    
    private void runExclusivo() {
        try {
            palavras.writerMutex.acquire();

            //100 acessos
            for(int i=0; i<100; i++){
                //número aleatório dentro do tamanho da lista de palavras
                int num = random.nextInt(palavras.size()); // indice aleatorio entre 0 e tam-1
                //set palavra aletória lida
                palavraLida = palavras.Read(num);
            }

            //colocar para dormir 1ms
            Thread.sleep(1);

            palavras.writerMutex.release(); 
        } catch(InterruptedException e){
            //print erro
            e.printStackTrace();
        }
    }

    private void runSimultaneo() {
        try {
            // controla acesso ao readercount
            palavras.readerMutex.acquire();
            palavras.readerCount++;
            // se formos o primeiro leitor, bloqueia escritores
            if (palavras.readerCount == 1) {
                palavras.writerMutex.acquire();
            }
            palavras.readerMutex.release();

            //100 acessos
            for(int i=0; i<100; i++){
                //número aleatório dentro do tamanho da lista de palavras
                int num = random.nextInt(palavras.size()); // indice aleatorio entre 0 e tam-1
                //set palavra aletória lida
                palavraLida = palavras.Read(num);
            }

            //colocar para dormir 1ms
            Thread.sleep(1);

            // controla acesso ao readercount
            palavras.readerMutex.acquire();
            palavras.readerCount--;
            // se for o último leitor, desbloqueia escritores
            if (palavras.readerCount == 0) {
                palavras.writerMutex.release();
            }
            palavras.readerMutex.release();
        } catch(InterruptedException e){
            //print erro
            e.printStackTrace();
        }
    }
}