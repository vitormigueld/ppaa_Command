public class RemoverUltimaTarefaCommand implements Command {
    private GerenciadorTarefas gerenciador;
    private Tarefa tarefaRemovida;

    public RemoverUltimaTarefaCommand(GerenciadorTarefas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public void execute() {
        tarefaRemovida = gerenciador.removerUltimaTarefa();
    }

    @Override
    public void undo() {
        if (tarefaRemovida != null) {
            gerenciador.restaurarTarefa(tarefaRemovida);
        } else {
            System.out.println("Nenhuma tarefa para restaurar.");
        }
    }
}