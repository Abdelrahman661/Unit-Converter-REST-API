package com.unitconverter.controller;

import com.unitconverter.model.ConversionRequest;
import com.unitconverter.model.ConversionResponse;
import com.unitconverter.service.UnitConverterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UnitConverterController {

    @Autowired
    private UnitConverterService unitConverterService;

    @PostMapping("/convert")
    public ConversionResponse convert(@Valid @RequestBody ConversionRequest request) {
        return unitConverterService.convert(request);
    }

    @GetMapping("/categories")
    public List<String> getCategories() {
        return unitConverterService.getCategories();
    }

    @GetMapping("/units/{category}")
    public List<String> getUnitsByCategory(@PathVariable String category) {
        return unitConverterService.getUnitsByCategory(category);
    }

    @GetMapping("/sample-payload")
    public Map<String, Object> getSamplePayload() {
        return unitConverterService.getSamplePayload();
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "API is running";
    }
}