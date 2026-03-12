package org.example.view;



import org.example.controller.ShopController;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        ShopController controller = new ShopController();

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        if(controller.login(username,password)){

            System.out.println("Login Success");

            while(true){

                System.out.println("\n1 View Products");
                System.out.println("2 Add To Cart");
                System.out.println("3 View Cart");
                System.out.println("4 Exit");

                int choice = sc.nextInt();

                switch(choice){

                    case 1:
                        controller.showProducts();
                        break;

                    case 2:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        controller.addProductToCart(id);
                         break;

                    case 3:
                        controller.showCart();
                        break;

                    case 4:
                        System.exit(0);
                }
            }

        }else{
            System.out.println("Invalid Login");
        }
    }
}
