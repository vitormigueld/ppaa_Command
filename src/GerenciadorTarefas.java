import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas;

    public GerenciadorTarefas() {
        this.tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada: " + tarefa.getDescricao());
    }

    public Tarefa removerUltimaTarefa() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa para remover.");
            return null;
        }
        Tarefa removida = tarefas.remove(tarefas.size() - 1);
        System.out.println("Tarefa removida: " + removida.getDescricao());
        return removida;
    }

    public void restaurarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa restaurada: " + tarefa.getDescricao());
    }

    public void removerTarefa(Tarefa tarefa) {
        tarefas.remove(tarefa);
        System.out.println("Tarefa removida: " + tarefa.getDescricao());
    }

    public Tarefa buscarPorDescricao(String descricao) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equalsIgnoreCase(descricao)) {
                return t;
            }
        }
        return null;
    }

    public Tarefa buscarPorPosicao(int posicao) {
        if (posicao < 0 || posicao >= tarefas.size()) {
            return null;
        }
        return tarefas.get(posicao);
    }

    public void concluirTarefa(Tarefa tarefa) {
        tarefa.setConcluida(true);
        System.out.println("Tarefa concluída: " + tarefa.getDescricao());
    }

    public void desmarcarConclusao(Tarefa tarefa) {
        tarefa.setConcluida(false);
        System.out.println("Tarefa voltou para pendente: " + tarefa.getDescricao());
    }

    public void exibirTarefas() {
        System.out.println("\n========== Lista de Tarefas ==========");
        if (tarefas.isEmpty()) {
            System.out.println("  (nenhuma tarefa cadastrada)");
        } else {
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + tarefas.get(i));
            }
        }
        System.out.println("======================================\n");
    }

    public List<Tarefa> getTarefas() {
        return tarefas;
    }
}
