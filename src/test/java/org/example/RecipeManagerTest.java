package org.example;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Самостоятельные проверки без сторонних библиотек. */
public final class RecipeManagerTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static String outputOf(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captured = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        RecipeManager manager = new RecipeManager();
        check(manager.findRecipeById(99) == null, "Поиск в пустом каталоге");
        check(outputOf(() -> manager.removeRecipeById(99)).contains("не найден"),
                "Удаление отсутствующего рецепта");

        Recipe first = new Recipe(1, "Борщ", "Супы");
        Recipe second = new Recipe(2, "Щи", "Супы");
        Recipe sameTitle = new Recipe(3, "Борщ", "Другие");
        manager.addRecipe(first);
        manager.addRecipe(second);
        manager.addRecipe(sameTitle);
        check(manager.findRecipeById(1) == first, "Поиск добавленного рецепта");
        String warning = outputOf(() -> manager.addRecipe(new Recipe(1, "Пицца", "Выпечка")));
        check(warning.contains("уже существует"), "Проверка повторного ID");
        check(!outputOf(manager::printRecipesByCategory).contains("Выпечка"),
                "Дубликат ID не создаёт новую категорию");

        String names = outputOf(manager::printUniqueTitles);
        check(names.lines().filter(line -> line.equals("Борщ")).count() == 1,
                "Повторяющиеся названия выводятся один раз");
        manager.removeRecipeById(2);
        check(manager.findRecipeById(2) == null, "Удаление по ID");
        String grouped = outputOf(manager::printRecipesByCategory);
        check(grouped.contains("Борщ") && !grouped.contains("Щи"),
                "Удаление обновляет категорию");
        manager.removeRecipeById(1);
        check(!outputOf(manager::printRecipesByCategory).contains("Категория: Супы"),
                "Пустая категория удаляется");
        check(manager.findRecipeById(3) == sameTitle, "Другие рецепты сохраняются");
        System.out.println("Все проверки пройдены.");
    }
}
