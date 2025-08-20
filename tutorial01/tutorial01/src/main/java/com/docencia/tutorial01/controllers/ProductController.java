package com.docencia.tutorial01.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ProductController {

    private static final List<Map<String, String>> products = new ArrayList<>(List.of(
        Map.of("id", "1", "name", "TV", "description", "Best TV", "price", "199.99"),
        Map.of("id", "2", "name", "iPhone", "description", "Best iPhone", "price", "899.99"),
        Map.of("id", "3", "name", "Chromecast", "description", "Best Chromecast", "price", "35.99"),
        Map.of("id", "4", "name", "Glasses", "description", "Best Glasses", "price", "79.99")
    ));

    @GetMapping("/products")
    public String index(Model model) {
        model.addAttribute("title", "Products - Online Store");
        model.addAttribute("subtitle", "List of products");
        model.addAttribute("products", products);
        return "product/index";
    }

    @GetMapping("/products/{id}")
    public String show(@PathVariable String id, Model model) {
        try {
            // Try to parse the ID as an integer
            int productId = Integer.parseInt(id) - 1;

            // Check if the product ID is within valid range
            if (productId < 0 || productId >= products.size()) {
                return "redirect:/";
            }

            Map<String, String> product = products.get(productId);
            
            // Check if price is greater than 100 for red color
            double price = Double.parseDouble(product.get("price"));
            boolean isExpensive = price > 100;
            
            model.addAttribute("title", product.get("name") + " - Online Store");
            model.addAttribute("subtitle", product.get("name") + " - Product Information");
            model.addAttribute("product", product);
            model.addAttribute("isExpensive", isExpensive);
            return "product/show";
        } catch (NumberFormatException e) {
            // If ID is not a valid number (like abc, xyz, etc.), redirect to home
            return "redirect:/";
        } catch (Exception e) {
            // Catch any other unexpected errors and redirect to home
            return "redirect:/";
        }
    }

    @GetMapping("/products/create")
    public String create(Model model) {
        model.addAttribute("title", "Create Product");
        model.addAttribute("productForm", new ProductForm());
        return "product/create";
    }

    @PostMapping("/products/save")
    public String save(@Valid @ModelAttribute("productForm") ProductForm productForm, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Create Product");
            return "product/create";
        }

        // Create a new product and add it to the list
        Map<String, String> newProduct = new HashMap<>();
        newProduct.put("id", String.valueOf(products.size() + 1));
        newProduct.put("name", productForm.getName());
        newProduct.put("description", "Price: $" + productForm.getPrice());
        newProduct.put("price", String.valueOf(productForm.getPrice()));
        
        products.add(newProduct);

        // Redirect to success page
        return "redirect:/products/success";
    }

    @GetMapping("/products/success")
    public String success(Model model) {
        model.addAttribute("title", "Product Created - Online Store");
        model.addAttribute("subtitle", "Success");
        return "product/success";
    }

}