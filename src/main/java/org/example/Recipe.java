package org.example;


public class Recipe {
    private int id;
    private String title;
    private String category;

    public Recipe(int id, String title, String category){
        this.id=id;
        this.title=title;
        this.category=category;
    }

    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString(){
        return "Recipe{id=" + id + ", title='" + title + "', category='" + category + "'}";
    }
}
