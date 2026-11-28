
package com.hortia.validation;

import com.hortia.dto.PlantaRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;

public class TemperaturasValidasValidator
        implements ConstraintValidator<TemperaturasValidas, PlantaRequest> {

    @Override
    public boolean isValid(
            PlantaRequest request,
            ConstraintValidatorContext context) {

        if (request == null) {
            return true;
        }

        BigDecimal temperaturaMin = request.getTemperaturaMin();
        BigDecimal temperaturaMax = request.getTemperaturaMax();

        if (temperaturaMin == null || temperaturaMax == null) {
            return true;
        }

        return temperaturaMin.compareTo(temperaturaMax) <= 0;
    }
}
