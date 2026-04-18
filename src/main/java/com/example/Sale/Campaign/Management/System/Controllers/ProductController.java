package com.example.Discount.Campaign.Automation.System.Controllers;

import com.example.Discount.Campaign.Automation.System.DTO.ProductDTO;
import com.example.Discount.Campaign.Automation.System.DTO.ResponseDTO;
import com.example.Discount.Campaign.Automation.System.Models.ProductPriceHistory;
import com.example.Discount.Campaign.Automation.System.Repository.ProductPriceRepository;
import com.example.Discount.Campaign.Automation.System.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {
    @Autowired
    ProductService productService;
    @Autowired
    ProductPriceRepository productPriceHistoryRepository;

    @PostMapping("add-product")
    public ResponseDTO addProduct(@RequestBody List<ProductDTO> products) {
        return productService.saveProduct(products);
    }

    @GetMapping("paging")
    public ResponseEntity<ResponseDTO> getproductbypage(@RequestParam int pagenumber, @RequestParam int pagesize) {
        ResponseDTO responseDTO = productService.getProduct(pagenumber, pagesize);
        return new ResponseEntity<>(responseDTO, responseDTO.getHttpStatus());
    }

}
