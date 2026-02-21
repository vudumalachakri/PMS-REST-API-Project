package com.pms.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.pms.entity.Product;
import com.pms.model.ProductDTO;
import com.pms.repository.ProductRepository;
import com.pms.service.IProductService;

@Service
public class ProductServiceImpl implements IProductService {

	@Autowired
	private ProductRepository repo;

	// Convert Entity → DTO
	private ProductDTO convertToDTO(Product product) {
		ProductDTO dto = new ProductDTO();
		dto.setProductId(product.getProductId());
		dto.setProductName(product.getProductName());
		dto.setPrice(product.getPrice());
		dto.setManufacturer(product.getManufacturer());
		return dto;
	}

	// Convert DTO → Entity
	private Product convertToEntity(ProductDTO dto) {
		Product product = new Product();
		product.setProductId(dto.getProductId());
		product.setProductName(dto.getProductName());
		product.setPrice(dto.getPrice());
		product.setManufacturer(dto.getManufacturer());
		return product;
	}

	@Cacheable(value="storeAllProducts",key ="#root.method.name")
	@Override
	public List<ProductDTO> searchAllProducts() {
		/*
		return repo.findAll()
				.stream()
				.map(this::convertToDTO)
				.collect(Collectors.toList());
				*/
		List<Product> productList=repo.findAll();
		List<ProductDTO> productDTOList= new ArrayList<>();
		productList.forEach(product->{
			ProductDTO productDTO = new ProductDTO();
			BeanUtils.copyProperties(product, productDTO);
			productDTOList.add(productDTO);
		});
		return productDTOList;
	}
  /*
	@Scheduled(fixedDelay=20000)
	@CacheEvict(value="storeAllProducts",allEntries=true)
	public void clearStoreAllProducts() {
		
	}
	*/
	@Scheduled(cron="0 0 21 * * ?")
	@CacheEvict(value="storeAllProducts",allEntries=true)
	public void clearStoreAllProductsCache() {
		
	}
	@Cacheable(value="singleProducts",key="#id",unless="result==null")
	@Override
	public ProductDTO searchProductById(Integer id) {
		Optional<Product> opt =repo.findById(id);
		if(opt.isPresent()) {
			Product product =opt.get();
			ProductDTO productDTO=new ProductDTO();
			BeanUtils.copyProperties(product, productDTO);
			return productDTO;
		}
		return null;
	}
	/*
	@Override
	public ProductDTO searchProductByIdv2(Integer id) {
		Optional<Product> opt =repo.findById(id);
		if(opt.isPresent()) {
			Product product =opt.get();
			ProductDTO productDTO=new ProductDTO();
			productDTO.setProductId(product.getProductId());
			productDTO.setProductName(product.getProductName());
			productDTO.setManufacturer(product.getManufacturer());
			return productDTO;
		}
		return null;
	}
	*/

	@Override
	public List<ProductDTO> searchProductsByManufacturer(String manufacturer) {
		List<Product> productList=repo.findByManufacturer(manufacturer);
		List<ProductDTO> productDTOList = new ArrayList<>();
		productList.forEach(product->{
			ProductDTO productDTO=new ProductDTO();
			BeanUtils.copyProperties(product, productDTO);
			productDTOList.add(productDTO);
		});
		return productDTOList;
	}

	@Override
	public String addProduct(ProductDTO productDTO) {
		Product product=new Product();
		BeanUtils.copyProperties(productDTO, product);
		if(repo.existsById(product.getProductId())) {
			return "product already exist";
		}
		else {
			repo.save(product);
			return "product is added to database";
		}
	}

	
	@CachePut(value="singleProduct" ,key="#productDTO.productId",unless="#result==null")
	@Override
	public ProductDTO updateProduct(ProductDTO productDTO) {
		Product product= new Product();
		BeanUtils.copyProperties(productDTO, product);
		if(repo.existsById(product.getProductId())) {
			repo.saveAndFlush(product);
			return productDTO;
		}
		else {
			return null;
		}
	}

	
	@CacheEvict(value ="single product",key="#id")
	@Override
	public String deleteProductById(Integer id) {
		
		if (repo.existsById(id)) {
			repo.deleteById(id);
			return "Product deleted successfully!";
		}
		return "Product not found!";
		
	}

}
