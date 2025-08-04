package com.example.drools.service;

import com.example.drools.model.Product;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.StatelessKieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JewelleryShopService {

	@Autowired KieContainer kieContainer;
	public Product getProductDiscount(Product product) {
		return product;
	}
}