
package com.example.Discount.Campaign.Automation.System.Repository;

import com.example.Discount.Campaign.Automation.System.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}
