package com.unitconverter.service;

import com.unitconverter.model.ConversionRequest;
import com.unitconverter.model.ConversionResponse;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UnitConverterService {

    private static final Map<String, Map<String, Double>> conversionRates = new HashMap<>();

    static {
        Map<String, Double> lengthRates = new HashMap<>();
        lengthRates.put("meter", 1.0);
        lengthRates.put("kilometer", 0.001);
        lengthRates.put("centimeter", 100.0);
        conversionRates.put("length", lengthRates);

        Map<String, Double> weightRates = new HashMap<>();
        weightRates.put("gram", 1.0);
        weightRates.put("kilogram", 0.001);
        weightRates.put("pound", 0.00220462);
        conversionRates.put("weight", weightRates);

        // Placeholder for temperature units (special handling in convert method)
        Map<String, Double> temperatureRates = new HashMap<>();
        temperatureRates.put("celsius", 1.0);      // base reference
        temperatureRates.put("fahrenheit", 1.0);   // base reference
        conversionRates.put("temperature", temperatureRates);
    }

    public ConversionResponse convert(ConversionRequest request) {
        String category = request.getCategory().toLowerCase();

        if (!conversionRates.containsKey(category)) {
            throw new IllegalArgumentException("Invalid category");
        }

        // Special handling for temperature
        if (category.equals("temperature")) {
            return convertTemperature(request);
        }

        Map<String, Double> rates = conversionRates.get(category);
        if (!rates.containsKey(request.getFromUnit()) || !rates.containsKey(request.getToUnit())) {
            throw new IllegalArgumentException("Invalid unit");
        }

        double baseValue = request.getValue() / rates.get(request.getFromUnit());
        double convertedValue = baseValue * rates.get(request.getToUnit());
        String formula = String.format("%f %s = %f %s",
                request.getValue(), request.getFromUnit(), convertedValue, request.getToUnit());

        return new ConversionResponse(request.getValue(), request.getFromUnit(), request.getToUnit(), convertedValue, formula);
    }

    private ConversionResponse convertTemperature(ConversionRequest request) {
        String from = request.getFromUnit().toLowerCase();
        String to = request.getToUnit().toLowerCase();
        double value = request.getValue();
        double result;
        String formula;

        if (from.equals("celsius") && to.equals("fahrenheit")) {
            result = (value * 9 / 5) + 32;
            formula = value + " Celsius = " + result + " Fahrenheit";
        } else if (from.equals("fahrenheit") && to.equals("celsius")) {
            result = (value - 32) * 5 / 9;
            formula = value + " Fahrenheit = " + result + " Celsius";
        } else if (from.equals(to)) {
            result = value;
            formula = "No conversion needed.";
        } else {
            throw new IllegalArgumentException("Invalid temperature units");
        }

        return new ConversionResponse(value, from, to, result, formula);
    }

    public List<String> getCategories() {
        return new ArrayList<>(conversionRates.keySet());
    }

    public List<String> getUnitsByCategory(String category) {
        if (!conversionRates.containsKey(category.toLowerCase())) {
            throw new IllegalArgumentException("Invalid category");
        }
        return new ArrayList<>(conversionRates.get(category.toLowerCase()).keySet());
    }

    public Map<String, Object> getSamplePayload() {
        Map<String, Object> sample = new HashMap<>();
        sample.put("value", 100);
        sample.put("fromUnit", "meter");
        sample.put("toUnit", "kilometer");
        sample.put("category", "length");
        return sample;
    }
}
