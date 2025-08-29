

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaBoard {

    // Classe interna para representar um recado
    static class Recado {
        private int id;
        private String descricao;
        private String detalhamento;
        private LocalDateTime dataCriacao;
        private LocalDateTime dataAlteracao;

        public Recado(int id, String descricao, String detalhamento) {
            this.id = id;
            this.descricao = descricao;
            this.detalhamento = detalhamento;
            this.dataCriacao = LocalDateTime.now();
            this.dataAlteracao = LocalDateTime.now();
        }

        // Getters e Setters
        public int getId() { return id; }
        public String getDescricao() { return descricao; }
        public void setDescricao(String descricao) {
            this.descricao = descricao;
            this.dataAlteracao = LocalDateTime.now();
        }
        public String getDetalhamento() { return detalhamento; }
        public void setDetalhamento(String detalhamento) {
            this.detalhamento = detalhamento;
            this.dataAlteracao = LocalDateTime.now();
        }
        public LocalDateTime getDataCriacao() { return dataCriacao; }
        public LocalDateTime getDataAlteracao() { return dataAlteracao; }

        @Override
        public String toString() {
            return "Recado #" + id +
                    "\nDescrição: " + descricao +
                    "\nDetalhes: " + detalhamento +
                    "\nCriado em: " + dataCriacao +
                    "\nModificado em: " + dataAlteracao + "\n";
        }
    }

    // Gerenciador de recados
    static class GerenciadorRecados {
        private List<Recado> recados;
        private int proximoId;

        public GerenciadorRecados() {
            this.recados = new ArrayList<>();
            this.proximoId = 1;
        }

        public void adicionarRecado(String descricao, String detalhamento) {
            Recado novoRecado = new Recado(proximoId++, descricao, detalhamento);
            recados.add(novoRecado);
            System.out.println("Recado adicionado com sucesso!");
        }

        public void listarRecados() {
            if (recados.isEmpty()) {
                System.out.println("Nenhum recado cadastrado.");
                return;
            }

            System.out.println("\n=== LISTA DE RECADOS ===");
            for (Recado recado : recados) {
                System.out.println(recado);
            }
        }

        public void editarRecado(int id, String novaDescricao, String novoDetalhamento) {
            for (Recado recado : recados) {
                if (recado.getId() == id) {
                    recado.setDescricao(novaDescricao);
                    recado.setDetalhamento(novoDetalhamento);
                    System.out.println("Recado editado com sucesso!");
                    return;
                }
            }
            System.out.println("Recado não encontrado com o ID: " + id);
        }

        public void removerRecado(int id) {
            for (int i = 0; i < recados.size(); i++) {
                if (recados.get(i).getId() == id) {
                    recados.remove(i);
                    System.out.println("Recado removido com sucesso!");
                    return;
                }
            }
            System.out.println("Recado não encontrado com o ID: " + id);
        }

        public void buscarRecados(String termo) {
            List<Recado> resultados = new ArrayList<>();

            for (Recado recado : recados) {
                if (recado.getDescricao().toLowerCase().contains(termo.toLowerCase()) ||
                        recado.getDetalhamento().toLowerCase().contains(termo.toLowerCase())) {
                    resultados.add(recado);
                }
            }

            if (resultados.isEmpty()) {
                System.out.println("Nenhum recado encontrado com o termo: " + termo);
            } else {
                System.out.println("\n=== RESULTADOS DA BUSCA ===");
                for (Recado recado : resultados) {
                    System.out.println(recado);
                }
            }
        }
    }

    // Método principal
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorRecados gerenciador = new GerenciadorRecados();

        int opcao;
        do {
            System.out.println("\n=== SISTEMA BOARD - GERENCIADOR DE RECADOS ===");
            System.out.println("1. Adicionar recado");
            System.out.println("2. Listar recados");
            System.out.println("3. Editar recado");
            System.out.println("4. Remover recado");
            System.out.println("5. Buscar recados");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite a descrição do recado: ");
                    String descricao = scanner.nextLine();
                    System.out.print("Digite os detalhes do recado: ");
                    String detalhes = scanner.nextLine();
                    gerenciador.adicionarRecado(descricao, detalhes);
                    break;

                case 2:
                    gerenciador.listarRecados();
                    break;

                case 3:
                    System.out.print("Digite o ID do recado a ser editado: ");
                    int idEditar = scanner.nextInt();
                    scanner.nextLine(); // Limpar o buffer
                    System.out.print("Nova descrição: ");
                    String novaDescricao = scanner.nextLine();
                    System.out.print("Novos detalhes: ");
                    String novosDetalhes = scanner.nextLine();
                    gerenciador.editarRecado(idEditar, novaDescricao, novosDetalhes);
                    break;

                case 4:
                    System.out.print("Digite o ID do recado a ser removido: ");
                    int idRemover = scanner.nextInt();
                    scanner.nextLine(); // Limpar o buffer
                    gerenciador.removerRecado(idRemover);
                    break;

                case 5:
                    System.out.print("Digite o termo de busca: ");
                    String termo = scanner.nextLine();
                    gerenciador.buscarRecados(termo);
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}