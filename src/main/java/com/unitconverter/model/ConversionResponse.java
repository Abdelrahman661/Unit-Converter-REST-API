package com.unitconverter.model;

public class ConversionResponse {
    private double originalValue;
    private String fromUnit;
    private String toUnit;
    private double convertedValue;
    private String formula;

    public ConversionResponse(double originalValue, String fromUnit, String toUnit, double convertedValue, String formula) {
        this.originalValue = originalValue;
        this.fromUnit = fromUnit;
        this.toUnit = toUnit;
        this.convertedValue = convertedValue;
        this.formula = formula;
    }

    public double getOriginalValue() { return originalValue; }
    public String getFromUnit() { return fromUnit; }
    public String getToUnit() { return toUnit; }
    public double getConvertedValue() { return convertedValue; }
    public String getFormula() { return formula; }
}