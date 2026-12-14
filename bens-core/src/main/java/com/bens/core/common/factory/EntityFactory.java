package com.bens.core.common.factory;

public interface EntityFactory<T, C> {
    T create(C command);
}
