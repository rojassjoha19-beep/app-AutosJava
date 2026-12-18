package Builder;

import Servicios.ServiceLocator;
import java.util.HashMap;
import java.util.Map;

public class BuilderServiceLocator {

	// se caragan los servicios antes del build()
	private Map<String, Object> servicios = new HashMap<>();

	public BuilderServiceLocator agregar(String clave, Object servicio) {
		if (clave == null || clave.isBlank()) {
			throw new IllegalArgumentException("La clave del servicio no puede estar vacia");
		}
		if (servicio == null) {
			throw new IllegalArgumentException("El servicio no puede ser null" + clave);
		}
		if (servicios.containsKey(clave)) {
			throw new IllegalStateException("Ya hay un servicio registrado con la clave: " + clave);
		}

		servicios.put(clave, servicio);
		return this;
	}

	public ServiceLocator build() {
		return new ServiceLocator(servicios);
	}
}
