package com.Libreria.Libreria.insfrastructure.persistence;

import java.math.BigDecimal;


public interface TopBookPromedioProjection {
    Long getIdLibro();
    String getNameLibro();
    BigDecimal getPromedio();
}
