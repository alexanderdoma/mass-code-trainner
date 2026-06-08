package com.alexanderdoma.thymeleafproject.controller;

import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.alexanderdoma.thymeleafproject.repository.ProductDAO;
import com.alexanderdoma.thymeleafproject.exceptions.ProductException;
import com.alexanderdoma.thymeleafproject.model.Product;

@Controller
public class UserController {
	
	
	
	@GetMapping("/")
	public String getRandomProduct(Model model) {
		model.addAttribute("product", getRandomProduct());
		return "index";
	}
	
	private Product getRandomProduct() {
		ProductDAO productServices = new ProductDAO();
		try {
			List<Integer> listOfIdentifiers = productServices.getIdentifiers();
			Random random = new Random();
			int randomId = listOfIdentifiers.get(random.nextInt(0, listOfIdentifiers.size()));
			return productServices.getById(randomId);
		} catch (ProductException ex) {
			System.out.println("Error: " + ex.getMessage());
			return null;
		}
	}
}
