import java.util.Scanner;
 
public class Conjuntos {
    public static Scanner input = new Scanner(System.in);
    static final int vMaximo = 30;
    static int tamConjuntoA = 0;
    static int tamConjuntoB = 0;
    static int[] conjuntoA = new int[vMaximo];
    static int[] conjuntoB = new int[vMaximo];
    public static void main(String[] args) {
       imprimirMenu();
    }
 
    public static void imprimirMenu() {
        int escolha;
        int valor;
        do{
        System.out.println("--------------------------------------------------------------");
        System.out.println("Escolha uma das opções abaixo.");
        System.out.println("1. Inserir 1 elemento no Conjunto A");
        System.out.println("2. Inserir 1 elemento no Conjunto B");
        System.out.println("3. Imprimir os Conjuntos A e B");
        System.out.println("4. Gerar e Imprimir a união de A e B");
        System.out.println("5. Gerar e Imprimir a interseção entre A e B");
        System.out.println("6. Gerar e Imprimir a diferença entre A e B");
        System.out.println("7. Gerar e Imprimir a diferença entre B e A");
        System.out.println("0. Sair do sistema");
        System.out.print("Escolha uma opção: ");
        escolha = input.nextInt();
        System.out.println("--------------------------------------------------------------");

        switch (escolha) {
            case 0:
                System.out.println("Obrigado por usar o sistema");
                break;
            case 1:
                System.out.print("Digite o valor que deseja adicionar ao conjunto A: ");
                valor = input.nextInt();
                inserirValorConjunto(conjuntoA, tamConjuntoA, valor);
                if (buscaSequencial(conjuntoA, tamConjuntoA, valor) == -1) {
                    tamConjuntoA++;
                }
                break;
            case 2:
                System.out.print("Digite o valor que deseja adicionar ao conjunto B: ");
                valor = input.nextInt();
                inserirValorConjunto(conjuntoB, tamConjuntoB, valor);
                if (buscaSequencial(conjuntoB, tamConjuntoB, valor) == -1) {
                    tamConjuntoB++;
                }
                break;
            case 3:
                imprimirConjuntos(conjuntoA, conjuntoB, tamConjuntoA, tamConjuntoB);
                break;
            case 4:
                uniaoConjuntos(conjuntoA, conjuntoB, tamConjuntoA, tamConjuntoB);
                break;
            case 5:
                interseccaoConjuntos(conjuntoA, conjuntoB, tamConjuntoA, tamConjuntoB);
                break;
             case 6:
                System.out.print("A diferença entre A e B é: {");
                diferencaConjuntos(conjuntoA, conjuntoB, tamConjuntoA, tamConjuntoB);
                System.out.print("}\n");
                break;
             case 7:
                System.out.print("A diferença entre B e A é: {");
                diferencaConjuntos(conjuntoB, conjuntoA, tamConjuntoB, tamConjuntoA);
                System.out.print("}\n");
                break;
       
            default:
                System.out.println("Você digitou uma opção inválida, digite uma opção válida!");
                break;
        }
        } while(escolha != 0);
    }
 
    public static int buscaSequencial(int[] v, int tam, int x) {
        for (int i = 0; i < tam; i++) {
            if (v[i] == x) {
                return i;
            }
        }
        return -1;
    }
 
    public static void inserirValorConjunto(int[] v, int tam, int valor) {
        if (tam < vMaximo) {
            if(buscaSequencial(v, tam, valor) != -1) {
            System.out.println("O número " + valor + " ja está no conjunto");
            System.out.println("Por favor, digite outro");
        } else {
            v[tam] = valor;
        }
        } else {
            System.out.println("O conjunto que você selecionou está cheio");
        }  
        
    }

    public static void imprimirConjuntos(int[] cA, int[] cB, int tamA, int tamB) {
        System.out.print("Conjunto A: {");
        for(int i = 0; i < tamA; i++) {
            System.out.print(cA[i]);
            if (i < tamA - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("}\n");


        System.out.print("Conjunto B: {");
        for(int i = 0; i < tamB; i++) {
            System.out.print(cB[i]);
            if (i < tamB - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("}\n");
    }

    public static void uniaoConjuntos(int[] cA, int[] cB, int tamA, int tamB) {
        int tamU = 0;
        int[] uniao = new int[tamA + tamB];
        for(int i = 0; i < tamA; i++) {
            uniao[tamU] = cA[i];
            tamU++;
        }

        for(int i = 0; i < tamB; i++) {
            if (buscaSequencial(uniao, tamU, cB[i]) == -1) {
                uniao[tamU] = cB[i];
                tamU++;
            }
        }

        System.out.print("A união dos conjuntos A e B é: {");
        for(int i = 0; i < tamU; i++) {
            System.out.print(uniao[i]);
            if (i < tamU - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("}\n");
    }

    public static void interseccaoConjuntos(int[] cA, int[] cB, int tamA, int tamB) {
        int tamI = 0;
        int[] interseccao = new int[tamA + tamB];
        for(int i = 0; i < tamA; i++) {
            if (buscaSequencial(cA, tamA, cB[i]) != -1) {
                interseccao[tamI] = cB[i];
                tamI++;
            }
        }

        System.out.print("A intersecção dos conjuntos A e B é: {");
        for(int i = 0; i < tamI; i++) {
            System.out.print(interseccao[i]);
            if (i < tamI - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("}\n");
    }

    public static void diferencaConjuntos(int[] c1, int[] c2, int tam1, int tam2) {
        int tamD = 0, limite;
        if (tam1 < tam2) {
            limite = tam1;
        } else {
            limite = tam2;
        }
        int[] diferenca = new int[tam1 + tam2];
        for(int i = 0; i < limite; i++) {
            diferenca[tamD] = c1[i] - c2[i];
            tamD++;
        }

        for(int i = 0; i < tamD; i++) {
            System.out.print(diferenca[i]);
            if (i < tamD - 1) {
                System.out.print(", ");
            }
        }
    }
}