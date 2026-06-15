package org.example.designPattern.specification1;

public class NameStartsWithSpecification implements Specification<Product>{
    private final String prefix;

    NameStartsWithSpecification(String prefix){
        this.prefix=prefix;
    }


    @Override
    public boolean isSatisfiedBy(Product product) {
        return product.getName().startsWith(prefix);
    }
}
