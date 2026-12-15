package ec.edu.uce.pa.grupo.u2.vehiculos.infraestructure.interceptor;

import java.time.LocalDateTime;

import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditarInterceptor {

  @Inject
  private AuditariaRepository auditoriaRepository;

  
    public Object auditar(InvocationContext context) throws Exception {
        String nombreMetodo = context.getMethod().getName();
        long tiempoInicio = System.currentTimeMillis();
      Object resultado = context.proceed();
      long tiempoFin = System.currentTimeMillis();

      Auditar auditoria = new Auditar();
      auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setTiempoEjecucion(tiempoFin - tiempoInicio);
        auditoria.setFechaEjecucion(LocalDateTime.now());
      return resultado;
    }
}
