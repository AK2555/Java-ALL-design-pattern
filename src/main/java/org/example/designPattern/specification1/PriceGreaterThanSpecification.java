package org.example.designPattern.specification1;

public class PriceGreaterThanSpecification implements Specification<Product>{
    private final double minPrice;


    PriceGreaterThanSpecification(double minPrice){
        this.minPrice=minPrice;
    }

    @Override
    public boolean isSatisfiedBy(Product product) {
        return product.getPrice()>minPrice;
    }

}
