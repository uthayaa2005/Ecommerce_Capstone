package org.example.controller;

import org.example.service.ShopService;



public class ShopController {

    ShopService service = new ShopService();

    public boolean login(String username,String password){
        return service.login(username,password);
    }

    public void showProducts(){
        service.viewProducts();
    }

    public void addProductToCart(int id){
        service.addToCart(id);
    }

    public void showCart(){
        service.viewCart();
    }
}

