import java.util.Scanner;

class Node {
    String nome;
    Node next;

    public Node(String nome) {
        this.nome = nome;
        this.next = null;
    }
}

class Fila {
    private Node head;

    public Fila() {
        this.head = null;
    }

public void inserir(String nome) {
    Node novo = new Node(nome);

    if (head == null) {
        head = novo;
    } else {
        Node atual = head;

        while (atual.next != null) {
            atual = atual.next;
        }
        atual.next = novo;
    }
}

public void atender() {
    if (head == null) {
        System.out.println("Fila vazia!");
    } else {
        System.out.println("Atendendo:" + head.nome);
        head = head.next;
    }
    }

public void exibir() {
    Node atual = head;

    if (atual == null) {
        System.out.println("Fila Vazia!");
        return;
    }

    while (atual != null) {
        System.out.print(atual.nome + "->");
        atual = atual.next;
    }
    System.out.println("null");
}

public boolean buscar(String nome) {
    Node atual = head;

    while (atual != null) {
        if (atual.nome.equals(nome)){
            return true;
        }
        atual = atual.next;
    }
    return false;
}

public int contar () {
    int count = 0;
    Node atual = head;

    while (atual != null) {
        count ++;
        atual = atual.next;
    }
    return count;
}
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new
    Scanner(System.in);
    Fila fila = new Fila();

    int opcao;

    do { 
        System.out.println("=-=-=-=ESCOLHA UMA OPÇÃO=-=-=-=");
        System.out.println("1 - Inserir");
        System.out.println("2 - Atender");
        System.out.println("3 - Exibir");
        System.out.println("4 - Buscar");
        System.out.println("5 - Contar");
        System.out.println("0 - Sair");

        opcao = sc.nextInt();
        sc.nextLine();

        switch (opcao) {
            case 1:
                System.out.print("Nome:");
                String nome = sc.nextLine();
                fila.inserir(nome);
                break;

            case 2:
                fila.atender();
                break;

            case 3:
                fila.exibir();
                break;

            case 4:
                System.out.print("Nome para buscar:");
                String busca = sc.nextLine();
                System.out.println(fila.buscar(busca) ? "Encontrado!" : "Não encontrado!");
                break;

            case 5:
                System.out.println("Total:" + fila.contar());
                break;
        }

    } while (opcao != 0);
    sc.close();
    }
}