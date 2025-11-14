package com.example.recipe_saver.controller;

import com.example.recipe_saver.model.Recipe;
import com.example.recipe_saver.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @PostMapping
    public String saveRecipe(@ModelAttribute Recipe recipe){
        recipeService.saveRecipe(recipe);
        return "redirect:/recipes";
    }

    @GetMapping
    public String listRecipes(Model model){
        model.addAttribute("recipes",recipeService.getAllRecipes());
        return "recipes";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("recipe",new Recipe());
        return "create_recipe";
    }

    @GetMapping("/edit/{id}")
    public String editRecipe(@PathVariable Long id,Model model){
        Recipe recipe = null;
        try{
            recipe = recipeService.getRecipeById(id);
        }catch(IllegalArgumentException e){
            System.out.println("Invalid recipe Id:"+id);
        }
        model.addAttribute("recipe",recipe);
        return "edit_recipe";
    }

    @PostMapping("/update/{id}")
    public String updateRecipe(@PathVariable Long id,@ModelAttribute Recipe recipe){
        recipe.setId(id);
        recipeService.saveRecipe(recipe);
        return "redirect:/recipes";
    }

    @PostMapping("/delete/{id}")
    public String deleteRecipe(@PathVariable Long id){
        Recipe recipe = null;
        try{
            recipe = recipeService.getRecipeById(id);
            recipeService.deleteRecipeById(id);
        }catch(IllegalArgumentException e){
            System.out.println("During deletion,Invalid recipe Id:"+id);
        }
        return "redirect:/recipes";
    }
}
