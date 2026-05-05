package com.github.msx80.tilefest;


@FunctionalInterface
public interface ThrowingFunction<T, R> {
    R apply(T arg) throws Exception;
}