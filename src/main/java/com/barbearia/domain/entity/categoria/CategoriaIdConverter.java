package com.barbearia.domain.entity.categoria;

import java.util.UUID;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class CategoriaIdConverter
        implements AttributeConverter<CategoriaId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(CategoriaId id) {
        return id == null ? null : id.valor();
    }

    @Override
    public CategoriaId convertToEntityAttribute(UUID uuid) {
        return uuid == null ? null : new CategoriaId(uuid);
    }
}