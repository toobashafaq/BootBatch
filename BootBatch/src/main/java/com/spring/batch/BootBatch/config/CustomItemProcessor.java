package com.spring.batch.BootBatch.config;

import com.spring.batch.BootBatch.model.Product;
import org.springframework.batch.item.ItemProcessor;

public class CustomItemProcessor implements ItemProcessor<Product, Product> {
    @Override
    public Product process(Product item) throws  Exception{
//  logic for transform
        int discountPer=Integer.parseInt(item.getDiscount().trim());
        System.out.println(discountPer);
        double originalPrice=Double.parseDouble(item.getPrice().trim());
        System.out.println(originalPrice);
        double discount = (discountPer / 100.0) * originalPrice;
        System.out.println(discount);
        double finalPrice=originalPrice-discount;
        System.out.println(finalPrice);
        item.setDiscountedPrice(finalPrice);
        return item;
    }
}
