
package org.example;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args){
        RecipeManager manager = new RecipeManager();

        // Добавление рецептов
        manager.addRecipe(new Recipe(1, "Борщ", "Супы"));
        manager.addRecipe(new Recipe(2, "Щи", "Супы"));
        manager.addRecipe(new Recipe(3, "Оливье", "Салаты"));
        manager.addRecipe(new Recipe(4, "Плов", "Горячие блюда"));
        manager.addRecipe(new Recipe(5, "Борщ", "Супы"));

        // Проверка уникальности ID
        System.out.println("Проверка повторяющегося ID:");
        manager.addRecipe(new Recipe(1, "Пицца", "Выпечка"));

        // Вывод всех рецептов
        System.out.println("\nВсе рецепты:");
        manager.printAllRecipes();

        // Вывод уникальных названий
        manager.printUniqueTitles();

        // Группировка по категориям
        System.out.println("\nРецепты по категориям:");
        manager.printRecipesByCategory();

        // Поиск по ID
        System.out.println("\nПоиск рецепта с ID 2:");
        System.out.println(manager.findRecipeById(2));

        // Удаление рецепта
        System.out.println("\nУдаляем рецепт с ID 2:");
        manager.removeRecipeById(2);

        // Вывод после удаления
        System.out.println("\nВсе рецепты после удаления:");
        manager.printAllRecipes();

        // Проверка группировки после удаления
        System.out.println("\nГруппировка после удаления:");
        manager.printRecipesByCategory();
    }
}


