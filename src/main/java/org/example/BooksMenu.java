package org.example;
import java.util.Scanner;

public class BooksMenu {

    // Método para comparar precios
    public static Book compararPrecio(Book b1, Book b2) {
        if (b1 == null || b2 == null) {
            System.out.println("Uno de los libros no existe.");
            return null;
        }

        if (b1.getPrice() >= b2.getPrice()) {
            return b1;
        } else {
            return b2;
        }
    }

    public static void main(String s[]) {
        Scanner scanner = new Scanner(System.in);  // Create a Scanner object
        Book[] books = new Book[10];
        int bkIdx = 0;

        while(true) {
            System.out.println("Press 1 to view books, 2 to add books, 3 to compare prices, any other key to exit");
            String userAction = scanner.nextLine();
            if (userAction.equals("1")) {
                for(int i = 0; i < books.length; i++) {
                    if(books[i] != null) {
                        System.out.println("[" + i + "] " + books[i]);
                    }
                }
            } else if (userAction.equals("2")) {
                if(bkIdx == 10) {
                    System.out.println("10 books added already. Cannot add any more books!");
                    continue;
                }
                System.out.println("Enter book title");
                String tmpTitle = scanner.nextLine();
                System.out.println("Enter book author");
                String tmpAuthor = scanner.nextLine();
                System.out.println("Enter book price");
                float tmpPrice = Float.parseFloat(scanner.nextLine());
                Book bkTmp = new Book();
                bkTmp.setTitle(tmpTitle);
                bkTmp.setAuthor(tmpAuthor);
                bkTmp.setPrice(tmpPrice);
                books[bkIdx++] = bkTmp;
            } else if(userAction.equals("3")) {
                System.out.println("Ingrese el índice del primer libro (0 a 9):");
                int idx1 = Integer.parseInt(scanner.nextLine());

                System.out.println("Ingrese el índice del segundo libro (0 a 9):");
                int idx2 = Integer.parseInt(scanner.nextLine());

                if (idx1 < 0 || idx1 >= bkIdx || idx2 < 0 || idx2 >= bkIdx) {
                    System.out.println("Índices inválidos. Asegúrese de que ambos libros existan.");
                    continue;
                }

                Book libroMasCaro = compararPrecio(books[idx1], books[idx2]);
                if (libroMasCaro != null) {
                    System.out.println("El libro más caro es: " + libroMasCaro);
                }
            } else {
                break;
            }
        }
    }
}
