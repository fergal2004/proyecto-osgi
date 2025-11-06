
package com.mi.proyecto.osgi.proveedor;

import com.mi.proyecto.osgi.api.ServicioMensaje;
import org.osgi.service.component.annotations.Component;


@Component(service = ServicioMensaje.class)
public class ServicioMensajeImpl implements ServicioMensaje {

    @Override
    public String getMensaje() {
        // Esta es la lógica real
        return "¡Hola Mundo desde un bundle OSGi!";
    }
}