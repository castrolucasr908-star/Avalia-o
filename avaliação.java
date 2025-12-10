import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];

        // Coletar 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i+1) + "º bimestre: ");
            notas[i] = sc.nextDouble();
        }

        // Médias bimestrais (cada nota é um bimestre)
        double b1 = notas[0];
        double b2 = notas[1];
        double semestre1 = (b1 + b2) / 2;

        double b3 = notas[2];
        double b4 = notas[3];
        double semestre2 = (b3 + b4) / 2;

        double b5 = notas[4];
        double b6 = notas[5];
        double semestre3 = (b5 + b6) / 2;

        double b7 = notas[6];
        double b8 = notas[7];
        double semestre4 = (b7 + b8) / 2;

        // Média final (média das 8 notas)
        double mediaFinal = (b1 + b2 + b3 + b4 + b5 + b6 + b7 + b8) / 8;

        // Exibir resultados
        System.out.println("\n=== RESULTADOS ===");
        
        System.out.println("\n1º Bimestre: " + b1);
        System.out.println("2º Bimestre: " + b2);
        System.out.println("1º Semestre: " + semestre1);
        System.out.println("---------------------------");

        System.out.println("3º Bimestre: " + b3);
        System.out.println("4º Bimestre: " + b4);
        System.out.println("2º Semestre: " + semestre2);
        System.out.println("---------------------------");

        System.out.println("5º Bimestre: " + b5);
        System.out.println("6º Bimestre: " + b6);
        System.out.println("3º Semestre: " + semestre3);
        System.out.println("---------------------------");

        System.out.println("7º Bimestre: " + b7);
        System.out.println("8º Bimestre: " + b8);
        System.out.println("4º Semestre: " + semestre4);
        System.out.println("---------------------------");

        System.out.println("Média Final: " + mediaFinal);

        sc.close();
    }
}
