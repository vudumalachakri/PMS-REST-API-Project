package com.pms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ems.exception.ProductDoesNotExist;
import com.pms.model.ProductDTO;
import com.pms.service.IProductService;

//import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Product API", description = "Operations on Products")
//@CrossOrigin(origins="*",methods= {RequestMethod.GET,RequestMethod.POST})
public class ProductRestController {
	@Autowired
	IProductService service;
	
	
	
	@GetMapping(value="/allProducts",produces="application/json")
	@Operation(summary = "Fetch all products", description = "Fetches all products from Database")
	@ApiResponses(value={
			@ApiResponse(responseCode="200",description="All products are returned from database"),
			@ApiResponse(responseCode="401",description="you have entered bad credentials"),
			@ApiResponse(responseCode="404",description="you have entered wrong url to access the endpoint")
		})
	public ResponseEntity<List<ProductDTO>> findAllProducts(){
		//cachepurpose
		long x = System.currentTimeMillis();
		List<ProductDTO> productDTOList=service.searchAllProducts();
		long y = System.currentTimeMillis();
		System.out.println("Time taken for findAlllProducts():"+(y-x)+"millis");
		return new ResponseEntity<List<ProductDTO>>(productDTOList,HttpStatus.OK);
	}
	//====================================================================================================================

	
	@GetMapping(value="/{id}",produces={"application/json"})
	
	 @Operation(summary = "Find product by ID v1")	
	public ProductDTO findProductById(@PathVariable Integer id){
		if(id==103) {
			throw new ProductDoesNotExist();
		}
		return service.searchProductById(id);
	}
	//====================================================================================================================

	/*
	@GetMapping(value="/{id}",produces={"application/json"},headers="API-VERSION=2")
	@Operation(summary = "Find product by ID v2", description = "API VERSION = 2")	
	public ProductDTO findProductByIdv2(@PathVariable Integer id){
		return service.searchProductByIdv2(id);
	}
	*/
	
	@GetMapping(value="/products/{manufacturer}",produces="application/json")
    @Operation(summary = "Find products by manufacturer")
	public List<ProductDTO> findProductsByManufacturer(@PathVariable String manufacturer){
		return service.searchProductsByManufacturer(manufacturer);
	}
	//====================================================================================================================

	@PostMapping(value="/product/add",consumes="application/json")
	@Operation(summary = "Add new product")	public String addProduct(@RequestBody ProductDTO productDTO) {
		return service.addProduct(productDTO);
	}
	//====================================================================================================================

	@PutMapping(value="/product/update",consumes="application/json")
    @Operation(summary = "Update existing product")

	public String updateProduct(@RequestBody ProductDTO productDTO) {
		ProductDTO dto= service.updateProduct(productDTO);
		if(dto==null) {
			return "product does'nt exist";
		}
		else {
			return "product is saved";
			
		}
	}
	
	//====================================================================================================================

	@DeleteMapping(value="/product/delete/{id}")
    @Operation(summary = "Delete product by ID")
	public String deleteProductById(@PathVariable Integer id) {
		return service.deleteProductById(id);
	}
	
	
	

}
