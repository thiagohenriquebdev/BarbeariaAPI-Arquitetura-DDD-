package com.barbearia.application.dto.response;

import java.time.Instant;
import java.util.UUID;

public record AtendimentoResponse(UUID id,String nome,
Instant inicioAtendimento){}
