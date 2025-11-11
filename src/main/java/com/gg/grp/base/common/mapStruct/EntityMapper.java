package com.gg.grp.base.common.mapStruct;


import java.util.List;

public interface EntityMapper<E, D> {
    E toEntity(D dto);
    List<E> toEntity(List<D> dtos);
    D toDTO(E entity);
    List<D> toDTO(List<E> entitys);
}
