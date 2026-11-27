package com.barbearia.domain.entity.produto;

import java.util.UUID;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ProdutoIdConverter
        implements AttributeConverter<ProdutoId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(ProdutoId id) {
        return id == null ? null : id.valor();
    }

    @Override
    public ProdutoId convertToEntityAttribute(UUID uuid) {
        return uuid == null ? null : new ProdutoId(uuid);
    }
}