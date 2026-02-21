package com.pms.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name="product")
@XmlAccessorType(XmlAccessType.NONE)
@Schema(description = "It is a Product Model")
public class ProductDTO implements java.io.Serializable {
	@XmlElement(name="pid")
	@Schema(description = "A unique ID of a product", example = "101")	private Integer productId;
	@XmlElement(name="pname")
	@Schema(description = "Name of the product", example = "Laptop")	private String productName;
	@XmlElement(name="price")
	private double price;
	@XmlElement(name="company")
    @Schema(description = "Manufacturer of the product", example = "Dell")
	private String manufacturer;
	public Integer getProductId() {
		return productId;
	}
	public void setProductId(Integer productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	
	

}
