package com.bansal.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bansal.bindings.Product;

@RestController
public class ProductController {

	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteProduct(@RequestBody Product p){
		return new ResponseEntity<String>("Product deleted", HttpStatus.OK);
	}
	
	@PutMapping(
			value = "/update/{name}", 
			consumes = "application/json", 
			produces = "text/plain") 
	public ResponseEntity<String> updateProduct(
			@PathVariable("name") String name,
			@RequestBody Product p) {
		System.out.println("Product name " + name);
		System.out.println(p);
		String msg = "Product update";
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}

	@PostMapping(
			value = "/product", 
			consumes = {"application/json","application/xml"}, 
			produces = {"application/json","application/xml"}
			)
	public ResponseEntity<String> addProduct(Product p) {
		System.out.println(p);
		String msg = "Product saved";
		return new ResponseEntity<String>(msg, HttpStatus.CREATED);
	}

	@GetMapping(value = "/product/{id}", 
			consumes = {"application/json","application/xml"},
			produces = {"application/json","application/xml"})
	public ResponseEntity<Product> getProduct(@PathVariable("id") Integer id) {
		Product p = new Product(id, "Mouse", 2000.00);
		return new ResponseEntity<Product>(p, HttpStatus.OK);
	}

//	@GetMapping(value = "/product", produces = "application/json")
//	 public ResponseEntity<Product> getProduct(@RequestParam("id") Integer id) {
//		Product p = new Product(id, "Mouse", 2000.00);
//		return new ResponseEntity<Product>(p, HttpStatus.OK);
//	}

	@GetMapping(value = "/products", produces = {"application/json","application/xml"})
	public ResponseEntity<List<Product>> getProducts(@RequestParam("product") Product p) {
		Product p1 = new Product(1, "Mouse", 2000.00);
		Product p2 = new Product(2, "Pen", 5000.00);
		Product p3 = new Product(3, "Keyboard", 3000.00);
		List<Product> asList = Arrays.asList(p1, p2, p3);

		return new ResponseEntity<List<Product>>(asList, HttpStatus.OK);
	}

}
