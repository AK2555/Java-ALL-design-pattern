package org.example.designPattern.specification;

public interface Specification<T> {
    boolean isSatisfiedBy(T item);
}
