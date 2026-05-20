public class Main {
    public static void main(String[] args) {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        PaineldeControle painel = new PaineldeControle();

        System.out.println("===== Etapa 1: Execução imediata =====");

        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Estudar Command"));
        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Implementar exercício"));
        painel.executarComando(new ConcluirTarefaCommand(gerenciador, "Estudar Command"));

        System.out.println("\n===== Etapa 2: Desfazer =====");

        painel.desfazerUltimoComando();

        System.out.println("\n===== Etapa 3: Fila de comandos =====");

        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Revisar Observer"));
        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Estudar Chain of Responsibility"));
        painel.adicionarNaFila(new ConcluirTarefaCommand(gerenciador, "Implementar exercício"));

        System.out.println();
        painel.processarFila();

        System.out.println("===== Etapa 4: Estado final =====");
        gerenciador.exibirTarefas();
    }
}