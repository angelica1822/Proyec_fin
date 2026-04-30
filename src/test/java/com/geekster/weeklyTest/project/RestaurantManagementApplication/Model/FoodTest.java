package com.geekster.weeklyTest.project.RestaurantManagementApplication.Model;

import com.geekster.weeklyTest.project.RestaurantManagementApplication.Model.Enums.FoodType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FoodTest {

    @Test
    void testCrearFoodValido() {
        Food food = new Food("Pizza Margarita", "Pizza con tomate y queso", FoodType.MainCourse, "pizza.jpg", 25.0);
        assertEquals("Pizza Margarita", food.getFoodTitle());
        assertEquals(25.0, food.getFoodPrice());
    }

    @Test
    void testTituloNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
            new Food(null, "Descripción", FoodType.MainCourse, "img.jpg", 25.0)
        );
        assertEquals("El nombre del plato no puede ser vacío.", ex.getMessage());
    }

    @Test
    void testTituloVacio() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
            new Food("", "Descripción", FoodType.MainCourse, "img.jpg", 25.0)
        );
        assertEquals("El nombre del plato no puede ser vacío.", ex.getMessage());
    }

    @Test
    void testPrecioNegativo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
            new Food("Pizza", "Descripción", FoodType.MainCourse, "img.jpg", -10.0)
        );
        assertEquals("El precio debe ser mayor a 0.", ex.getMessage());
    }

    @Test
    void testPrecioCero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
            new Food("Pizza", "Descripción", FoodType.MainCourse, "img.jpg", 0.0)
        );
        assertEquals("El precio debe ser mayor a 0.", ex.getMessage());
    }

    @Test
    void testPrecioNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
            new Food("Pizza", "Descripción", FoodType.MainCourse, "img.jpg", null)
        );
        assertEquals("El precio debe ser mayor a 0.", ex.getMessage());
    }

    @Test
    void testDescripcionVacia() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
            new Food("Pizza", "", FoodType.MainCourse, "img.jpg", 25.0)
        );
        assertEquals("La descripción del plato no puede ser vacía.", ex.getMessage());
    }
}