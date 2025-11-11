package com.gg.grp.base.common.mapStruct;


import java.util.List;

public interface DtoMapper<D, V> {
    D toDTO(V vo);
    List<D> toDTO(List<V> vos);
    V toVO(D dto);
    List<V> toVO(List<D> dtos);
}
