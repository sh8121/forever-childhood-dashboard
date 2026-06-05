package com.boossang.foreverchildhooddashboard.domain;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class BooleanToYNConverter implements AttributeConverter<Boolean, String> {
    @Override
    public String convertToDatabaseColumn(Boolean bool) {
        if(bool == null)
            throw new IllegalArgumentException("Null Not Supported");

        if(bool)
            return "Y";
        else
            return "N";
    }

    @Override
    public Boolean convertToEntityAttribute(String yn) {
        if(yn == null)
            throw new IllegalArgumentException("Null Not Supported");

        if(yn.equalsIgnoreCase("Y"))
            return true;
        else if(yn.equalsIgnoreCase("N"))
            return false;
        else
            throw new IllegalArgumentException("Not Supported Value");
    }
}
