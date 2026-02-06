/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Jcafepos;
public abstract class Product {
    protected int id,stock;
    protected String name,category;
    protected double price;
    
    public Product(int id, String name,String category, double price,int stock){
    this.id = id;
    this.name = name;
    this.category = category;
    this.price = price;
    this.stock = stock;
}
    
    public int getid() {
        return id;
    }
    
    public String getName(){
        return name; 
    }
    public String getCategory(){
        return category;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getStock(){
        return stock;
    }

}

