package com.juan.provider;

import com.juan.provider.api.SaludoService;
import com.juan.provider.impl.SaludoServiceImpl;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;

public class Activator implements BundleActivator {

    @Override
    public void start(BundleContext context) throws Exception {
        System.out.println("== Iniciando Service Provider Bundle ==");
        SaludoService service = new SaludoServiceImpl();
        context.registerService(SaludoService.class.getName(), service, null);
        System.out.println("Servicio SaludoService registrado!");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        System.out.println("== Deteniendo Service Provider Bundle ==");
    }
}
