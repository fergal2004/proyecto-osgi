
package com.mi.proyecto.osgi.consumidor;

import com.mi.proyecto.osgi.api.ServicioMensaje; 

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

@Component
public class ConsumidorServicio {

    private ServicioMensaje servicio;

    
    @Reference
    public void setServicioMensaje(ServicioMensaje servicio) {
        System.out.println("CONSUMIDOR: ¡Servicio Inyectado!");
        this.servicio = servicio;
    }

    
    @Activate
    public void start() {
        System.out.println("CONSUMIDOR: Componente activado. Usando servicio...");
        if (servicio != null) {
            
            System.out.println("==> " + servicio.getMensaje());
        } else {
            System.out.println("CONSUMIDOR: Error, el servicio es nulo.");
        }
    }

    @Deactivate
    public void stop() {
        System.out.println("CONSUMIDOR: Componente desactivado.");
    }
}