package com.parrothub.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "parrots")
@Data
@NoArgsConstructor
public class Parrot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Thymeleaf needs this getter

    private String name;
    private String species; // replaces breed
    private int age;
    private String gender;
    private double price;
  //  private String status = "Pending"; // ✅ default value

    @Column(length = 1000)
    private String description;

    @Column(name = "image_url")
    private String imageUrl;

    // Many parrots can have one seller
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;

    // One parrot can have many orders
    @OneToMany(mappedBy = "parrot", cascade = CascadeType.ALL)
    private List<Order> orders;

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public User getSeller() {
        return seller;
    }

    public void setSeller(User seller) {
        this.seller = seller;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

	
}
