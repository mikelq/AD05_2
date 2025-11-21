package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.domain.Continent;
import com.example.demo.domain.Country;
import com.example.demo.repository.ContinentRepository;

@Controller
public class ContinentController {
	
	@Autowired
	private ContinentRepository continentRepository;
	
	@GetMapping("/continents")
	public String getCountries (Model model) {
		model.addAttribute("continents",continentRepository.findAll());
	return "continents/List";
	}
	
	@GetMapping("/continents/new")
	public String initCreationForm (Model model) {
	Continent continent = new Continent();
	model.addAttribute("continent",continent);
	return "continents/continentForm";
	}
	
	@PostMapping ("continents/new/submit")
	public String submitCreationForm(@ModelAttribute Continent continent) {
		continentRepository.save(continent);
		return "redirect:/continents";
	}
	
	@GetMapping ("continents/edit/{id}")
	public String initEditForm(@PathVariable("id")int id,Model model) {
		model.addAttribute("continent",continentRepository.findById(id));
		return "continents/continentForm";
	}
	
	@GetMapping("continents/delete/{id}")
	public String initDelete(@PathVariable("id")int id) {
		continentRepository.deleteById(id);
		return "redirect:/continents";
	}
}
