package org.example.designPattern.specification;

public class GreaterThanTen implements Specification<Integer>{
    @Override
    public boolean isSatisfiedBy(Integer item) {
        return item>10;
    }
}
