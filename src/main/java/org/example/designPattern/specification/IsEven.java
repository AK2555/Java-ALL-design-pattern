package org.example.designPattern.specification;

public class IsEven implements Specification<Integer>{
    @Override
    public boolean isSatisfiedBy(Integer item) {
        return item%2==0;
    }
}
