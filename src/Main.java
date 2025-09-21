import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void questao01(){
        Scanner scanner = new Scanner(System.in);

        double Qminimo, Qmaximo, Qmedio;

        System.out.println("Diga a quantidade minima:" );
        Qminimo = scanner.nextDouble();

        System.out.println(("Diga a quantidade máxima: "));
        Qmaximo = scanner.nextDouble();

        Qmedio = (Qminimo+Qmaximo)/2;

        System.out.println("Quantidade media é: " + Qmedio);

        scanner.close();
    }

    public static void questao02(){
        Scanner scanner = new Scanner(System.in);

        float cota, valor, conv;

        System.out.println("Qual é a cotação do dolar hoje: ");
        cota = scanner.nextFloat();

        System.out.println("Qual o valor a ser converrtido: ");
        valor = scanner.nextFloat();

        conv = valor*cota;

        System.out.printf("Valor convertido: %f.2", conv);

        scanner.close();
    }

        public static void questao3() {
          Scanner scanner = new Scanner(System.in);

          int codigoVen, codigoPec, quantidadeVen;
          double preco, comissao;

          System.out.println("Digite o codigo do vendedor: ");
          codigoVen = scanner.nextInt();

          System.out.println("Digite o codigo da peça: ");
          codigoPec = scanner.nextInt();

          System.out.println("Digite a quantidade: ");
          quantidadeVen = scanner.nextInt();

          System.out.println("Digite o preço");
          preco = scanner.nextDouble();

          comissao = quantidadeVen*preco*0.05;

          System.out.printf("Vendedor: %d \nComissao: %.2f",codigoVen, comissao);

          scanner.close();
      }

        public static void questao4(){
            Scanner scanner = new Scanner(System.in);

            int[] n = new int[4];

            for (int i = 0;  i <= 3 ; i++){
                int x = i + 1;
                System.out.printf("Digite %dº valor: ", x);
                n[i] = scanner.nextInt();
            }

            System.out.println("Soma\n");
            System.out.printf("%d + %d = %d\n", n[0], n[1], (n[0]+n[1]));
            System.out.printf("%d + %d = %d\n", n[0], n[2], (n[0]+n[2]));
            System.out.printf("%d + %d = %d\n", n[0], n[3], (n[0]+n[3]));
            System.out.printf("%d + %d = %d\n", n[1], n[2], (n[1]+n[2]));
            System.out.printf("%d + %d = %d\n", n[1], n[3], (n[1]+n[3]));
            System.out.printf("%d + %d = %d\n", n[2], n[3], (n[2]+n[3]));

            System.out.println("Multiplicação\n");

            System.out.printf("%d * %d = %d\n", n[0], n[1], (n[0]*n[1]));
            System.out.printf("%d * %d = %d\n", n[0], n[2], (n[0]*n[2]));
            System.out.printf("%d * %d = %d\n", n[0], n[3], (n[0]*n[3]));
            System.out.printf("%d * %d = %d\n", n[1], n[2], (n[1]*n[2]));
            System.out.printf("%d * %d = %d\n", n[1], n[3], (n[1]*n[3]));
            System.out.printf("%d * %d = %d\n", n[2], n[3], (n[2]*n[3]));

            scanner.close();
        }

        public static void questao5(){
            double temp, velMedia, distancia, quantLitros;

            Scanner scanner = new Scanner(System.in);

            System.out.println("Qual a velocidade media: ");
            velMedia = scanner.nextDouble();

            System.out.println("Qual foi o tempo da viagem(horas)");
            temp = scanner.nextDouble();

            distancia = velMedia * temp;

            quantLitros = distancia / 12;

            System.out.printf("Distancia: %.2f\nVelocidade Media: %.2f\nTempo: %.2f\nLitros gastos(viagem):%.2f\n", distancia,velMedia, temp, quantLitros);

            scanner.close();
        }

        public static void questao6(){
            Scanner scanner = new Scanner(System.in);

            System.out.print("Digite os graus em Celsius: ");
            double C = scanner.nextDouble();

            double F = (9 * C + 160)/5;

            System.out.println("Graus Fahrenheit: "+ F);

            scanner.close();
        }

        public static void questao7(){
            Scanner scanner = new Scanner(System.in);

            System.out.print("Digite os graus em Fahrenheit: ");
            double F = scanner.nextDouble();

            double C = (F - 32) * 5 / 9;

            System.out.println("Graus Celsius: "+ C);

            scanner.close();
        }

        public static void questao8(){
            Scanner scanner = new Scanner(System.in);

            double raio, volume, altura;

            System.out.println("Informe o raio:");
            raio = scanner.nextDouble();

            System.out.println("Informe a altura:");
            altura = scanner.nextDouble();

            volume = altura*raio*3.14159;

            System.out.println("O volume da lata é: " + volume + "Cm³");

            scanner.close();
        }

        public static void questao9(){
            Scanner scanner = new Scanner(System.in);

            int ano,mes,dia;

            System.out.println("Ano: ");
            ano = scanner.nextInt();

            System.out.println("Mes: ");
            mes = scanner.nextInt();

            System.out.println("Dia: ");
            dia = scanner.nextInt();

            System.out.println("Dias vividos: " + (ano*365+mes*30+dia));

            scanner.close();
        }

        public static void questao10(){
            Scanner scanner = new Scanner(System.in);

            int n1, n2;

            System.out.println("Digite um numero: ");
            n1 = scanner.nextInt();

            System.out.println("Digite um numero: ");
            n2 = scanner.nextInt();

            if(n1 == n2){
                System.out.println("Numero iguais");
            }
            if (n1 > n2) {
                System.out.println(n1 + " é maior que " + n2);
            }
            if (n1 < n2) {
                System.out.println(n1 + " é menor que " + n2);
            }
            scanner.close();
        }

        public static void questao11(){
            Scanner scanner = new Scanner(System.in);

            int A,B,C;

            System.out.println("Digite um numero: ");
            A = scanner.nextInt();

            System.out.println("Digite um numero: ");
            B = scanner.nextInt();

            System.out.println("Antes da troca\nA = " + A +"\nB = " + B);

            C=B;
            B=A;
            A=C;

            System.out.println("Depois da troca\nA = " + A +"\nB = " + B);

            scanner.close();
        }

        public static void questao12(){
            Scanner scanner = new Scanner(System.in);

            int i;

            System.out.println("Digite um numero:");
            i = scanner.nextInt();

            if(i>=0){
                System.out.printf("|%d| = %d", i, i);
            }else{
                System.out.printf("|-%d| = %d", i, i);//ate pq n existe modulo de negativo
            }
            scanner.close();
        }

        public static void questao13(){
            Scanner scanner = new Scanner(System.in);
            int[] vet = new int[5];

            for(int i = 0 ; i < 5 ; i++){
                System.out.println("Digite o %dª valor :");
                vet[i] = scanner.nextInt();
            }

            System.out.println("Ordem Crescente");
            for(int i = 0 ; i < 5 ; i++){
                System.out.println(vet[i]);
            }

            System.out.println("Ordem Decrescente");
            for(int i = 4 ; i >= 0; i++){
                System.out.println(vet[i]);
            }
            scanner.close();

        }

        public static void questao14() {
            Scanner entrada = new Scanner(System.in);

            int n1, n2, diferenca;

            System.out.println("Digite o primeiro número:");
            n1 = entrada.nextInt();
            System.out.println("Digite o segundo número:");
            n2 = entrada.nextInt();

            diferenca = Math.abs(n1 - n2);
            System.out.printf("A diferença entre os números é: %d\n", diferenca);

            entrada.close();
        }

    public static void questao15() {
        Scanner entrada = new Scanner(System.in);

        double n1, n2, n3, n4, media, rec, novaMedia;

        System.out.println("Digite a primeira nota:");
        n1 = entrada.nextDouble();
        System.out.println("Digite a segunda nota:");
        n2 = entrada.nextDouble();
        System.out.println("Digite a terceira nota:");
        n3 = entrada.nextDouble();
        System.out.println("Digite a quarta nota:");
        n4 = entrada.nextDouble();

        media = (n1 + n2 + n3 + n4) / 4;

        if (media >= 7) {
            System.out.printf("Aluno aprovado com média %.2f\n", media);
        } else {
            System.out.printf("Aluno em recuperação, média: %.2f\n", media);
            System.out.println("Digite a nota da recuperação:");
            rec = entrada.nextDouble();

            novaMedia = (media + rec) / 2;

            if (novaMedia >= 7) {
                System.out.printf("Aluno aprovado na recuperação com média %.2f\n", novaMedia);
            } else {
                System.out.printf("Aluno reprovado com média %.2f\n", novaMedia);
            }
        }
        entrada.close();
    }

    public static void questao16() {
        Scanner entrada = new Scanner(System.in);

        double num1, num2;

        System.out.println("Digite o primeiro número:");
        num1 = entrada.nextDouble();
        System.out.println("Digite o segundo número:");
        num2 = entrada.nextDouble();

        if (num1 > num2) System.out.printf("Maior: %.2f, Menor: %.2f\n", num1, num2);
        else if (num2 > num1) System.out.printf("Maior: %.2f, Menor: %.2f\n", num2, num1);
        else System.out.println("Os valores são iguais!");

        entrada.close();
    }

    public static void questao17() {
        Scanner entrada = new Scanner(System.in);

        int valor;

        System.out.println("Digite um número:");
        valor = entrada.nextInt();

        if (valor >= 0 && valor <= 9) System.out.println("Valor válido!");
        else System.out.println("Valor inválido!");

        entrada.close();
    }

    public static void questao18() {
        Scanner entrada = new Scanner(System.in);

        int codigo;

        System.out.println("Digite um código (1, 2 ou 3):");
        codigo = entrada.nextInt();

        switch (codigo) {
            case 1: System.out.println("Um"); break;
            case 2: System.out.println("Dois"); break;
            case 3: System.out.println("Três"); break;
            default: System.out.println("Código inválido!"); break;
        }

        entrada.close();
    }

    public static void questao19() {
        Scanner entrada = new Scanner(System.in);

        double lado1, lado2, lado3;

        System.out.println("Digite o primeiro lado:");
        lado1 = entrada.nextDouble();
        System.out.println("Digite o segundo lado:");
        lado2 = entrada.nextDouble();
        System.out.println("Digite o terceiro lado:");
        lado3 = entrada.nextDouble();

        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
            if (lado1 == lado2 && lado2 == lado3) System.out.println("Triângulo equilátero");
            else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) System.out.println("Triângulo isósceles");
            else System.out.println("Triângulo escaleno");
        } else System.out.println("Os valores não formam um triângulo!");

        entrada.close();
    }

    public static void questao20() {
        Scanner entrada = new Scanner(System.in);

        int x, y, z;

        do { System.out.println("Digite o primeiro valor (>0):"); x = entrada.nextInt(); } while (x <= 0);
        do { System.out.println("Digite o segundo valor (>0):"); y = entrada.nextInt(); } while (y <= 0);
        do { System.out.println("Digite o terceiro valor (>0):"); z = entrada.nextInt(); } while (z <= 0);

        int maior = Math.max(x, Math.max(y, z));
        int menor = Math.min(x, Math.min(y, z));

        System.out.printf("Menor x Maior = %d\n", menor * maior);
        System.out.printf("Maior ÷ Menor = %.2f\n", (double) maior / menor);

        entrada.close();
    }

    public static void questao21() {
        Scanner entrada = new Scanner(System.in);

        int n;

        System.out.println("Digite um número inteiro:");
        n = entrada.nextInt();

        if (n > 0) System.out.println("Número positivo!");
        else System.out.println("Número negativo!");

        entrada.close();
    }

    public static void questao22() {
        Scanner entrada = new Scanner(System.in);

        int numero, pos = 0, neg = 0;

        System.out.println("Digite um número:");
        numero = entrada.nextInt();

        if (numero > 0) pos = numero;
        else if (numero < 0) neg = numero;
        else System.out.println("Número zero!");

        System.out.printf("Valores armazenados: Positivo = %d, Negativo = %d\n", pos, neg);

        entrada.close();
    }

        public static void main(String[] args) {
        /*
        questao1();
         */
        /*
        questao2();
         */
        /*
        questao3();
        */
        /*
        questao4();
        */
        /*
        questao5();
        */
        /*
        questao6();
        */
        /*
        questao7();
        */
        /*
        questao8();
        */
        /*
        questao9();
        */
        /*
        questao10();
        */
        /*
        questao11();
        */
        /*
        questao12();
        */
         /*
         questao13();
         */
         /*
         questao14();
         */
            /*
         questao15();
         */
            /*
         questao16();
         */
            /*
         questao17();
         */
            /*
         questao18();
         */
            /*
         questao19();
         */
            /*
         questao20();
         */
            /*
         questao21();
         */
            /*
         questao22();
         */
        }
    }