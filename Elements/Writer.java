package Elements;

import Structure.Words;

public class Writer extends Element {
    
    public Writer(Words palavras) {
        super(palavras);
    }

    @Override
    public void run() {
        // se conseguir adquirir, significa que ninguém está escrevendo ou lendo
        try{
            palavras.writerMutex.acquire();
            for(int i = 0; i < 100; i++){
                int n = random.nextInt(palavras.size()); // indice aleatorio entre 0 e tam-1
                palavras.Write(n);
            }

            Thread.sleep(1); // dorme por 1ms
        }
        catch(Exception e){
            e.printStackTrace();
        }
        finally{
            // desbloqueia para outra escrita ou leitura
            palavras.writerMutex.release();
        }
    }
}
