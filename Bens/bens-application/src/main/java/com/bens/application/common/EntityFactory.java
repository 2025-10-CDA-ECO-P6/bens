package com.bens.application.common;

public interface EntityFactory<T, C> {
    T create(C command);
}