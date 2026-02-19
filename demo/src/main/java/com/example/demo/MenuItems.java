package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class MenuItems {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  @NotBlank(message = "Name is required")
  private String name;
  @Positive(message = "Price must be greater than zero")
  private double price;
  private String category;

  public MenuItems(){

  }

  public long getId(){
    return id;
  }
  public void setId(long id){
    this.id = id;
  }
  public String getName(){
    return name;
  }
  public void setName(String name){
    this.name = name;
  }
  public double getPrice(){
    return price;
  }
  public void setPrice(double price){
    this.price = price;
  }
  public String getCategory(){
    return category;
  }
  public void setCategory(String category){
    this.category = category;
  }
}
