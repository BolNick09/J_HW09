package task2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task2
{
    private List<String> products;

    public Task2()
    {
        this.products = Arrays.asList(
                "Apple", "Banana", "Milk", "Bread", "Eggs", "Cheese",
                "Apple", "Butter", "Bread", "Yogurt", "Juice", "Tea",
                "Coffee", "Sugar", "Salt", "Pasta", "Rice", "Fish",
                "Meat", "Chicken", "Apple", "Bread", "Milk", "Cookies"
        );
    }


    public List<String> showAllProducts()
    {
        return products.stream()
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> showProductsWithShortName()
    {
        return products.stream()
                .filter(product -> product.length() < 5)
                .distinct()
                .collect(Collectors.toList());
    }


    public long countProductOccurrences(String productName)
    {
        return products.stream()
                .filter(product -> product.equalsIgnoreCase(productName))
                .count();
    }


    public long countProductsStartingWith(char letter)
    {
        return products.stream()
                .filter(product -> !product.isEmpty() &&
                        Character.toLowerCase(product.charAt(0)) == Character.toLowerCase(letter))
                .count();
    }

    public List<String> getAllProducts()
    {
        return new ArrayList<>(products);
    }
}