public class ConcluirTarefaCommand implements Command {
    private GerenciadorTarefas gerenciador;
    private String descricao;
    private Tarefa tarefa;

    public ConcluirTarefaCommand(GerenciadorTarefas gerenciador, String descricao) {
        this.gerenciador = gerenciador;
        this.descricao = descricao;
    }

    @Override
    public void execute() {
        tarefa = gerenciador.buscarPorDescricao(descricao);
        if (tarefa != null) {
            gerenciador.concluirTarefa(tarefa);
        } else {
            System.out.println("Tarefa não encontrada: " + descricao);
        }
    }

    @Override
    public void undo() {
        if (tarefa != null) {
            gerenciador.desmarcarConclusao(tarefa);
        } else {
            System.out.println("Nenhuma tarefa para desfazer conclusão.");
        }
    }
}
