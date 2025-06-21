package com.example.Sale.Campaign.Management.System.Services;

import com.example.Sale.Campaign.Management.System.DTO.PageDTO;
import com.example.Sale.Campaign.Management.System.DTO.ProductDTO;
import com.example.Sale.Campaign.Management.System.DTO.ResponseDTO;
import com.example.Sale.Campaign.Management.System.Models.Product;
import com.example.Sale.Campaign.Management.System.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

@Autowired
ProductRepository productRepository;

    public ResponseDTO saveProduct(List<ProductDTO> productDTO)
    {
        ResponseDTO responseDTO=new ResponseDTO();
        try{
            List<Product> products=new ArrayList<>();
            for(ProductDTO dto:productDTO) {
                Product product=new Product();
                product.setTitle(dto.getTitle());
                product.setMrp(dto.getMrp());
                product.setDiscount(dto.getDiscount());
                double currentprice = dto.getMrp() - (dto.getMrp() * dto.getDiscount() / 100);
                product.setCurrentprice(currentprice);
                product.setInventory(dto.getInventory());
                products.add(product);
            }
            productRepository.saveAll(products);
            responseDTO.setMessage("Products Saved Successfully");
            responseDTO.setHttpStatus(HttpStatus.CREATED);
            responseDTO.setBody(products);
        } catch (Exception e) {
            responseDTO.setMessage("Failed to save products"+e.getMessage());
            responseDTO.setHttpStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return responseDTO;
    }
    public ResponseDTO getProduct(int offset,int pagesize)
    {
        ResponseDTO responseDTO=new ResponseDTO();
        try{
             Pageable pageable = PageRequest.of(offset, pagesize);
                Page<Product> page=productRepository.findAll(pageable);
                PageDTO pageDTO=new PageDTO();
            pageDTO.setProducts(page.getContent());
            pageDTO.setPagenumber(page.getNumber());
            pageDTO.setTotalpages(page.getTotalPages());
            pageDTO.setSize(pagesize);
            responseDTO.setMessage("products fetched sucessfully");
            responseDTO.setHttpStatus(HttpStatus.OK);
            responseDTO.setBody(pageDTO);
            return responseDTO;
        }catch (Exception e){
           responseDTO.setMessage("Failed to fethching products"+e.getMessage());
           responseDTO.setHttpStatus(HttpStatus.INTERNAL_SERVER_ERROR);
           return responseDTO;
        }
    }
}