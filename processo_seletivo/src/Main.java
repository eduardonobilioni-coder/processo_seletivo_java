import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main (String[] args) {
        selecaoCandidatos();
    }
        //1. Analisando Candidatos
        //Objetivo: Criar um metodo para validar se a pretensão salarial de um candidato está dentro da realidade orçamentária da empresa.
        //Regra de Negócio:
        //Se o salário base for maior que o salário pretendido, exiba a mensagem: "LIGAR PARA O CANDIDATO".
        //Se o salário base igualar o salário pretendido, exiba: "LIGAR PARA O CANDIDATO, COM CONTRA PROPOSTA".
        //Caso contrário, exiba: "AGUARDANDO O RESULTADO DOS DEMAIS CANDIDATOS".
        //2. Selecionando Candidatos
        //Objetivo: Simular uma listagem de candidatos e selecionar automaticamente aqueles que possuem pretensão salarial menor ou igual ao valor base oferecido (ex: 2000.0).
        //Regra de Negócio:
        //Iterar sobre uma lista de candidatos pré-definidos com seus respectivos salários pretendidos.
        //Selecionar apenas até 5 candidatos que atendam ao critério financeiro para a próxima etapa do processo.
        //Imprimir no console a relação dos selecionados.
        //3. Imprimindo Candidatos Selecionados
        //Objetivo: Exibir de forma organizada a lista de candidatos que foram aprovados na etapa de seleção.
        //Regra de Negócio:
        //Utilizar estruturas de repetição (como o for tradicional ou o for-each) para percorrer o array ou a lista dos candidatos selecionados.
        //Exibir o índice e o nome de cada um deles (ex: "O candidato de número X é [Nome]").
        //Como alternativa, pode-se demonstrar o uso de índice com o for clássico para rastrear a posição.
        //4. Fazendo Ligações para os Candidatos
        //Objetivo: Simular o fluxo de contato telefônico com os candidatos selecionados, lidando com tentativas repetidas.
        //Regra de Negócio:
        //Para cada candidato selecionado, o sistema deve tentar realizar uma ligação telefônica.
        //Simular cenários de atendimento usando lógica aleatória (por exemplo, usando new Random().nextInt(3) == 1 para definir se atendeu ou não).
        //Tentativas: O sistema deve insistir em ligar até 3 vezes.
        //Se o candidato atender, exibir uma mensagem de sucesso ("CONSEGUIMOS CONTATO COM [CANDIDATO] NA [TENTATIVA]ª TENTATIVA") e interromper as ligações para ele.
        //Se esgotarem as 3 tentativas sem sucesso, exibir uma mensagem informando que não foi possível o contato.
        //5. Encerrando o Processo de Seleção
        //Objetivo: Finalizar o processo de seleção e exibir uma mensagem de encerramento.
        //Regra de Negócio:
        //Após todas as tentativas de contato, exibir uma mensagem final indicando que o processo de seleção foi concluído, agradecendo a participação de todos os candidatos.
        //Exibir a mensagem: "PROCESSO DE SELEÇÃO ENCERRADO. AGRADECEMOS A PARTICIPAÇÃO DE TODOS OS CANDIDATOS."

    static void selecaoCandidatos(){
        String [] candidatos = {"Felipe", "Marcia", "Julia", "Paulo", "Augusto", "Monica", "Fabricio", "Mirela", "Daniela", "Rafael", "Bruna", "Gustavo", "Camila", "Rodrigo", "Fernanda"};

        List<String> selecionados = new ArrayList<>();
        int candidatoAtual = 0;
        double salarioBase = 2000.00;

        while(selecionados.size() < 5 && candidatoAtual < candidatos.length) {
            String candidato = candidatos[candidatoAtual];
            double salarioPretendido = salarioPretendido();

            System.out.println(" O candidato " + candidato + " possui pretensão salarial de R$ " + String.format("%.2f", salarioPretendido));

            // Analisa e informa a ação a ser tomada conforme regra de negócio
            analiseCandidato(salarioPretendido);

            // Seleciona candidatos com pretensão menor ou igual ao salário base (<=)
            if (salarioPretendido <= salarioBase) {
                System.out.println("O candidato " + candidato + " está apto para a próxima etapa.");
                selecionados.add(candidato);
            }

            candidatoAtual++;
        }

        System.out.println();
        // imprimirSelecionados(selecionados);

        // 4. Fazendo ligações com até 3 tentativas
        Random random = new Random();
        for (String cand : selecionados) {
            boolean contato = false;
            for (int tentativa = 1; tentativa <= 3; tentativa++) {
                boolean atendeu = random.nextInt(3) == 1; // 1 em 3 chances de atender
                if (atendeu) {
                    System.out.println("CONSEGUIMOS CONTATO COM " + cand.toUpperCase() + " NA " + tentativa + "ª TENTATIVA");
                    contato = true;
                    break;
                } else {
                    System.out.println("Tentativa " + tentativa + " para " + cand + " falhou.");
                }
            }
            if (!contato) {
                System.out.println("NÃO FOI POSSÍVEL CONTATAR " + cand.toUpperCase() + " APÓS 3 TENTATIVAS.");
            }
        }

        System.out.println();
        System.out.println("PROCESSO DE SELEÇÃO ENCERRADO. AGRADECEMOS A PARTICIPAÇÃO DE TODOS OS CANDIDATOS.");
    }

    static double salarioPretendido(){
        return ThreadLocalRandom.current().nextDouble(1800.00, 2200.00);
    }

    static void analiseCandidato(double salarioPretendido){
        double salarioBase = 2000.00;
        if (salarioPretendido < salarioBase) {
            System.out.println("LIGAR PARA O CANDIDATO");
        } else if (salarioPretendido == salarioBase) {
            System.out.println("LIGAR PARA O CANDIDATO, COM CONTRA PROPOSTA");
        } else {
            System.out.println("AGUARDANDO O RESULTADO DOS DEMAIS CANDIDATOS");
        }
    }
}
