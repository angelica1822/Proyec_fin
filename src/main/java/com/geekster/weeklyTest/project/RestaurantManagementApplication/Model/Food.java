package com.geekster.weeklyTest.project.RestaurantManagementApplication.Model;

import com.geekster.weeklyTest.project.RestaurantManagementApplication.Model.Enums.FoodType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer foodId;

    private String foodTitle;
    private String foodDesc;

    @Enumerated(EnumType.STRING)
    private FoodType foodType;

    private String foodImg;
    private Double foodPrice;

    public Food(String foodTitle, String foodDesc, FoodType foodType, String foodImg, Double foodPrice) {
        if (foodTitle == null || foodTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del plato no puede ser vacío.");
        }
        if (foodDesc == null || foodDesc.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción del plato no puede ser vacía.");
        }
        if (foodPrice == null || foodPrice <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        this.foodTitle = foodTitle;
        this.foodDesc = foodDesc;
        this.foodType = foodType;
        this.foodImg = foodImg;
        this.foodPrice = foodPrice;
    }
}