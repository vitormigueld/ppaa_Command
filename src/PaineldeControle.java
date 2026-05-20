import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class PaineldeControle {
    private Deque<Command> historico;
    private Queue<Command> filaDePendentes;

    public PaineldeControle() {
        this.historico = new ArrayDeque<>();
        this.filaDePendentes = new LinkedList<>();
    }

    public void executarComando(Command command) {
        command.execute();
        historico.push(command);
    }

    public void desfazerUltimoComando() {
        if (historico.isEmpty()) {
            System.out.println("Nenhum comando para desfazer.");
            return;
        }
        System.out.println("Desfazendo último comando...");
        Command ultimo = historico.pop();
        ultimo.undo();
    }

    public void adicionarNaFila(Command command) {
        filaDePendentes.offer(command);
        System.out.println("Comando adicionado na fila.");
    }

    public void processarFila() {
        if (filaDePendentes.isEmpty()) {
            System.out.println("Fila de comandos está vazia.");
            return;
        }
        System.out.println("Processando fila...");
        while (!filaDePendentes.isEmpty()) {
            Command command = filaDePendentes.poll();
            command.execute();
            historico.push(command);
        }
    }
}
