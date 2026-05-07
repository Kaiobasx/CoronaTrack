import java.util.*;

public class GrafoContagio {
    // Mapa: Paciente -> Lista de Contatos (Arestas)
    private Map<String, List<String>> redeDeContatos = new HashMap<>();

    // Adiciona um Vértice (Novo paciente no sistema)
    public void cadastrarPaciente(String nome) {
        redeDeContatos.putIfAbsent(nome, new ArrayList<>());
    }

    // Adiciona uma Aresta (Registra que duas pessoas se encontraram)
    public void registrarContato(String paciente1, String paciente2) {
        // Verifica se ambos estão cadastrados
        if (redeDeContatos.containsKey(paciente1) && redeDeContatos.containsKey(paciente2)) {
            // O contato é recíproco (Grafo não-direcionado)
            if (!redeDeContatos.get(paciente1).contains(paciente2)) {
                redeDeContatos.get(paciente1).add(paciente2);
            }
            if (!redeDeContatos.get(paciente2).contains(paciente1)) {
                redeDeContatos.get(paciente2).add(paciente1);
            }
        } else {
            System.out.println("Erro: Ambos os pacientes precisam estar cadastrados primeiro!");
        }
    }

    // Retorna os contatos de 1º Grau (Arestas diretas)
    public List<String> obterContatosDiretos(String nome) {
        return redeDeContatos.getOrDefault(nome, new ArrayList<>());
    }

    // O "PULO DO GATO": Retorna os contatos de 2º Grau (Amigos dos contatos)
    public Set<String> obterContatosIndiretos(String nome) {
        Set<String> contatosIndiretos = new HashSet<>(); // Set evita nomes repetidos
        List<String> contatosDiretos = obterContatosDiretos(nome);

        // Para cada pessoa que o paciente tocou...
        for (String contatoDireto : contatosDiretos) {
            // Vamos ver com quem essa pessoa tocou...
            List<String> contatosDoContato = obterContatosDiretos(contatoDireto);
            for (String indireto : contatosDoContato) {
                // Não adiciona o próprio paciente original e nem quem já é contato direto
                if (!indireto.equals(nome) && !contatosDiretos.contains(indireto)) {
                    contatosIndiretos.add(indireto);
                }
            }
        }
        return contatosIndiretos;
    }

    // Imprime todo o banco de dados do Grafo
    public void exibirRedeCompleta() {
        System.out.println("\n--- MAPA DE CONTÁGIO ---");
        for (String paciente : redeDeContatos.keySet()) {
            System.out.println("Paciente [" + paciente + "] teve contato com: " + redeDeContatos.get(paciente));
        }
        System.out.println("------------------------");
    }
}