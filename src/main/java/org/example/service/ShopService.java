package org.example.service;
import java.util.*;

import java.io.*;

import static java.awt.SystemColor.menu;

public class ShopService {

    public boolean login(String username,String password){
        try{
            BufferedReader br = new BufferedReader(new FileReader("users.txt"));
            String line;
            while((line=br.readLine())!=null){
                String data[] = line.split(",");
                if(username.equals(data[0]) && password.equals(data[1])){
                    br.close();
                    return true;
                }
            }
            br.close();
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public void viewProducts(){
        try{
            BufferedReader br = new BufferedReader(new FileReader("products.txt"));
            String line;
            System.out.println("ID  Name  Price");
            while((line=br.readLine())!=null){
                String p[] = line.split(",");
                System.out.println(p[0]+"  "+p[1]+"  "+p[2]);
            }
            br.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void addToCart(int productId){

        try{

            BufferedReader br = new BufferedReader(new FileReader("products.txt"));
            Scanner sc = new Scanner(System.in);

            String line;

            while((line = br.readLine()) != null){

                String[] p = line.split(",");
                if(Integer.parseInt(p[0]) == productId){
                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    FileWriter fw = new FileWriter("cart.txt", true);
                    fw.write(p[0] + "," + p[1] + "," + p[2] + "," + quantity + "\n");
                    fw.close();
                    System.out.println("Product added to cart!");
                    break;
                }
            }

            br.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void viewCart(){
        try{
            BufferedReader br = new BufferedReader(new FileReader("cart.txt"));
            String line;
            int total=0;
            int subtotal=1;
            System.out.println("\nCart Items");
            while((line=br.readLine())!=null){
                subtotal = 1;
                String p[] = line.split(",");
                subtotal = Integer.parseInt(p[2]) * Integer.parseInt(p[3]);
                System.out.println(p[1]+" - "+p[2]+" - "+p[3]+" - "+subtotal);

                total += subtotal;
            }

            System.out.println("Total Price: "+total);
            System.out.println("Checkout ");
            Scanner sc = new Scanner(System.in);

            System.out.println("If you want to checkout type 1 or press any key : ");
            int yes = sc.nextInt();



               if(yes==1){
                   try (FileWriter writer = new FileWriter("cart.txt", false)) {

                       System.out.println("checkout successfully.");
                   } catch (IOException e) {
                       e.printStackTrace();
                   }
               }else{
                     System.out.println("checkout failed.");
               }

            br.close();
        }catch(Exception e){
            System.out.println("Cart Empty");
        }
    }
}
