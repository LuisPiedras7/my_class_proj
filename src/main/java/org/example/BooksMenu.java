package org.example;
import java.util.Scanner;

/*public class BooksMenu {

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
}*/

public class BooksMenu {

    private static Book getExpensiveBook(Book book1, Book book2) {
        return book1.getPrice() >= book2.getPrice() ? book1 : book2;
    }

    private static void compareBooks(Book b1, Book b2) {
        if (b1.equals(b2)) {
            System.out.println("The books are the same");
        } else {
            System.out.println("The books are not the same");
        }
    }

    public static void main(String[] s) {
        Scanner scanner = new Scanner(System.in);
        Book[] books = new Book[10];
        int bkIdx = 0;

        while (true) {
            System.out.println("\nPress 1 to view books,\n2 to add books,\n3 to change the price of a book\n4 to compare the books, any other key to exit");
            String userAction = scanner.nextLine();

            if (userAction.equals("1")) {
                for (int i = 0; i < bkIdx; i++) {
                    if (books[i] != null) {
                        System.out.println(books[i]);
                    }
                }

            } else if (userAction.equals("2")) {
                if (bkIdx == 10) {
                    System.out.println("10 books added already. Cannot add any more books!");
                    continue;
                }

                System.out.println("How do you want to create a book object?");
                System.out.println("Press 1 for default constructor,\n2 for creating a clone of an existing object\nany other key for overloaded constructor");
                String constructor = scanner.nextLine();

                if (constructor.equals("2")) {
                    System.out.println("Enter the index of book to clone");
                    int indexToClone = Integer.parseInt(scanner.nextLine());

                    if (indexToClone < 0 || indexToClone >= bkIdx || books[indexToClone] == null) {
                        System.out.println("Invalid index for cloning");
                        continue;
                    }

                    try {
                        Book cloned = (Book) books[indexToClone].clone();
                        books[bkIdx++] = cloned;
                    } catch (CloneNotSupportedException e) {
                        System.out.println("Cloning not supported.");
                    }

                } else {
                    System.out.println("Enter book title");
                    String tmpTitle = scanner.nextLine();
                    System.out.println("Enter book author");
                    String tmpAuthor = scanner.nextLine();
                    System.out.println("Enter book price");
                    float tmpPrice = Float.parseFloat(scanner.nextLine());

                    if (constructor.equals("1")) {
                        Book bkTmp = new Book();
                        bkTmp.setTitle(tmpTitle);
                        bkTmp.setAuthor(tmpAuthor);
                        bkTmp.setPrice(tmpPrice);
                        books[bkIdx++] = bkTmp;
                    } else {
                        books[bkIdx++] = new Book(tmpTitle, tmpAuthor, tmpPrice);
                    }
                }

            } else if (userAction.equals("3")) {
                System.out.println("Enter index of book to change price");
                int idx = Integer.parseInt(scanner.nextLine());

                if (idx < 0 || idx >= bkIdx || books[idx] == null) {
                    System.out.println("Invalid book index.");
                    continue;
                }

                System.out.println("Enter the new price for the book");
                float newPrice = Float.parseFloat(scanner.nextLine());
                books[idx].setPrice(newPrice);
                System.out.println("Price updated.");

            } else if (userAction.equals("4")) {
                System.out.println("Enter index of first book to compare");
                int idx1 = Integer.parseInt(scanner.nextLine());

                System.out.println("Enter index of second book to compare");
                int idx2 = Integer.parseInt(scanner.nextLine());

                if (idx1 < 0 || idx1 >= bkIdx || idx2 < 0 || idx2 >= bkIdx ||
                        books[idx1] == null || books[idx2] == null) {
                    System.out.println("Invalid indices for comparison.");
                    continue;
                }

                compareBooks(books[idx1], books[idx2]);

            } else {
                break;
            }
        }
    }
}
