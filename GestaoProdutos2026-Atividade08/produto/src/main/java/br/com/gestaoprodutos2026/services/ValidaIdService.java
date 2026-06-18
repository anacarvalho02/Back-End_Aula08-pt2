package br.com.gestaoprodutos2026.services;

import org.springframework.stereotype.Service;

@Service
public class ValidaIdService {

    public boolean validaId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        id = id.trim();
        if (!id.matches("\\d+")) {
            return false;
        }
        return converterParaLong(id) >= 1;
    }

    public Long converterParaLong(String id) {
        return Long.parseLong(id.trim());
    }
}
