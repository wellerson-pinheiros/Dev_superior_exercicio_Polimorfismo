import entities.ImportedProduct;
import entities.Product;
import entities.UserProduct;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main(String[] args){

       Locale.setDefault(Locale.US);
       Scanner sc = new Scanner(System.in);
       int qtd;
       char escolha;
       String nome;
       Double price;
       Double customsFee;
       String dateString;
       DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
       List<Product> products = new ArrayList<Product>();

        System.out.println("Enter the number of products: ");
        qtd = sc.nextInt();

        for(int i=0; i<qtd; i++){
            System.out.println("Product data #" + (i+1) + ": ");
            System.out.println("Cammon, used or imported (c/u/i)");
            escolha = sc.next().charAt(0);
            System.out.print("Name: ");
            sc.nextLine();
            nome = sc.nextLine();
            System.out.print("Price: ");
            price = sc.nextDouble();
            if(escolha == 'c'){
                Product product = new Product(nome, price);
                products.add(product);
            }
            else if(escolha == 'u'){
                System.out.print("Manufacture date (dd/MM/YYYY): )");
                sc.nextLine();
                dateString = sc.nextLine();
                LocalDate manufactureDate = LocalDate.parse(dateString, dtf);
                Product product = new UserProduct(nome, price,manufactureDate);
                products.add(product);
            }
            else if(escolha == 'i'){
                System.out.print("Customs fee: ");
                customsFee = sc.nextDouble();
                Product product = new ImportedProduct(nome,price,customsFee);
                products.add(product);
            }
        }
        System.out.println("-------------------------------");
        System.out.println();
        System.out.println("PRICE TAGS: ");

        for(Product p : products){
            System.out.println(p.priceTag());
        }
    }

}
