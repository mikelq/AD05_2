package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.domain.Country;
import com.example.demo.repository.ContinentRepository;
import com.example.demo.repository.CountryRepository;

@Controller
public class CountryController {
	
	@Autowired
	private CountryRepository countryRepository;
	@Autowired
	private ContinentRepository continentRepository;
	
	@GetMapping("/countries")
	public String getCountries (Model model) {
		model.addAttribute("countries",countryRepository.findAll());
	return "countries/list";
	}
	
	@GetMapping("/countries/new")
	public String initCreationForm (Model model) {
		
	Country country = new Country();
	model.addAttribute("country",country);
	// Obtenemos la lista de continentes
    model.addAttribute("continents", continentRepository.findAll());
	return "countries/countryForm";
	}
	
	@PostMapping ("countries/new/submit")
	public String submitCreationForm(@ModelAttribute Country country) {
		//guardamos el pais en la base de datos
		countryRepository.save(country);
		return "redirect:/countries";
	}
	
	@GetMapping ("countries/edit/{id}")
	public String initEditForm(@PathVariable("id")int id,Model model) {
		model.addAttribute("country",countryRepository.findById(id));
		model.addAttribute("continents", continentRepository.findAll());
		return "countries/countryForm";
	}
	
	@GetMapping("countries/delete/{id}")
	public String initDelete(@PathVariable("id")int id) {
		countryRepository.deleteById(id);
		return "redirect:/countries";
	}
	
}
