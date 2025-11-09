package com.juan.provider.impl;

import com.juan.provider.api.SaludoService;

public class SaludoServiceImpl implements SaludoService {
    @Override
    public String saludar(String nombre) {
        return "Hola " + nombre + ", saludo desde el Bundle Proveedor!";
    }
}

