package org.example;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class RecipeManager {
    private ArrayList<Recipe> recipes = new ArrayList<>();

    private HashMap<String,ArrayList<Recipe>> categories = new HashMap<>();

    public void addRecipe(Recipe recipe){
        if (findRecipeById(recipe.getId()) != null) {
            System.out.println("Рецепт с таким ID уже существует!");
            return;
        }


        recipes.add(recipe);

        String category = recipe.getCategory();

        if (!categories.containsKey(category)){
            categories.put(category,new ArrayList<>());
        }
        categories.get(category).add(recipe);
    }
    public void printAllRecipes(){
        for (Recipe recipe : recipes) {
            System.out.println(recipe);
        }
    }

    public Recipe findRecipeById(int id) {
        for (Recipe recipe : recipes){
            if (recipe.getId()==id){
                return recipe;
            }
        }
        return null;
    }

    public void removeRecipeById(int id) {
        Recipe recipe = findRecipeById(id);

        if (recipe == null){
            System.out.println("Рецепт не найден!");
            return;
        }
        recipes.remove(recipe);

        String category = recipe.getCategory();
        ArrayList<Recipe> list = categories.get(category);

        list.remove(recipe);

        if (list.isEmpty()) {
            categories.remove(category);
        }
    }

    public void printUniqueTitles() {
        HashSet<String> titles = new HashSet<>();

        for (Recipe recipe : recipes) {
            titles.add(recipe.getTitle());
        }

        System.out.println("Уникальные названия:");

        for (String title : titles) {
            System.out.println(title);
        }
    }

    public void printRecipesByCategory() {
        for (Map.Entry<String, ArrayList<Recipe>> entry : categories.entrySet()) {
            System.out.println("Категория: " + entry.getKey());

            for (Recipe recipe : entry.getValue()) {
                System.out.println(recipe);
            }
        }
    }
}
