import java.util.Scanner;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GrafoContagio sistema = new GrafoContagio();

        // Carga inicial: Cadastrando os Vértices (Pacientes) e as Arestas (Contatos Físicos)
        sistema.cadastrarPaciente("Alice");
        sistema.cadastrarPaciente("Bruno");
        sistema.cadastrarPaciente("Carlos");
        sistema.cadastrarPaciente("Diana");
        sistema.cadastrarPaciente("Eduardo");
        
        sistema.registrarContato("Alice", "Bruno");
        sistema.registrarContato("Bruno", "Carlos");
        sistema.registrarContato("Carlos", "Diana");
        sistema.registrarContato("Alice", "Eduardo");

        String opcao = "";
        
        // Loop principal do sistema de controle epidemiológico
        while (!opcao.equals("0")) {
            System.out.println("\n=== SISTEMA DE RASTREAMENTO DE CONTÁGIO ===");
            System.out.println("1 - Cadastrar Paciente");
            System.out.println("2 - Registrar Contato Físico");
            System.out.println("3 - Rastrear Paciente (Risco de Infecção)");
            System.out.println("4 - Exibir Mapa Completo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    // Adiciona um novo Vértice isolado no Grafo
                    System.out.print("Nome do novo paciente: ");
                    String nome = scanner.nextLine();
                    sistema.cadastrarPaciente(nome);
                    System.out.println(">>> Paciente cadastrado!");
                    break;
                    
                case "2":
                    // Cria uma conexão (Aresta não-direcionada) entre dois pacientes existentes
                    System.out.print("Nome da Pessoa 1: ");
                    String p1 = scanner.nextLine();
                    System.out.print("Nome da Pessoa 2: ");
                    String p2 = scanner.nextLine();
                    sistema.registrarContato(p1, p2);
                    System.out.println(">>> Contato registrado!");
                    break;
                    
                case "3":
                    // Varre a Lista de Adjacência buscando vizinhos de 1º e 2º grau
                    System.out.print("Qual paciente você quer rastrear? ");
                    String pacienteAlvo = scanner.nextLine();
                    
                    List<String> diretos = sistema.obterContatosDiretos(pacienteAlvo);
                    Set<String> indiretos = sistema.obterContatosIndiretos(pacienteAlvo);
                    
                    System.out.println("\n>>> RESULTADO DO RASTREAMENTO PARA: " + pacienteAlvo);
                    System.out.println("[ALTO RISCO] Contatos Diretos (1º Grau): " + diretos);
                    System.out.println("[MÉDIO RISCO] Contatos Indiretos (2º Grau): " + indiretos);
                    break;
                    
                case "4":
                    // Imprime todos os Vértices e suas respectivas Arestas
                    sistema.exibirRedeCompleta();
                    break;
                    
                case "0":
                    System.out.println("Encerrando o sistema de saúde...");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}