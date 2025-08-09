package com.unitconverter.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ConversionRequest {

    @NotNull(message = "Value is required")
    private Double value;

    @NotBlank(message = "From unit is required")
    private String fromUnit;

    @NotBlank(message = "To unit is required")
    private String toUnit;

    @NotBlank(message = "Category is required")
    private String category;

    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }

    public String getFromUnit() { return fromUnit; }
    public void setFromUnit(String fromUnit) { this.fromUnit = fromUnit; }

    public String getToUnit() { return toUnit; }
    public void setToUnit(String toUnit) { this.toUnit = toUnit; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}