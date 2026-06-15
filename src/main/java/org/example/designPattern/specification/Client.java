package org.example.designPattern.specification;

public class Client {
    public static void main(String[] args) {
        Specification<Integer> rule1=new GreaterThanTen();
        Specification<Integer> rule2=new IsEven();
        Specification<Integer> combined=new AndSpecification<>(rule1,rule2);
        System.out.println(combined.isSatisfiedBy(8));
        System.out.println(combined.isSatisfiedBy(12));
    }
}
