package ec.edu.uce.application.service;

import java.math.BigDecimal;

import javax.xml.transform.Result;

import ec.edu.uce.application.service.interceptors.MedirTiempo;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaService bancariaService;
    @Inject
    private MailService mailService;
    @Inject
    private AuditoriaService auditoriaService;

    @MedirTiempo
    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        // Imprimir el id del hilo imperativo
        System.out.println("ID Hilo Imperativo: " + Thread.currentThread().threadId());       
        BigDecimal saldoDestino = this.bancariaService.agregaMonto(cuentaOrigen, monto);
        BigDecimal saldoOrigen = this.bancariaService.restaMonto(cuentaDestino, monto);
        this.mailService.enviarMail("marcsantyshorts@gmail.com", "asunto", "cuerpo");
        this.auditoriaService.guardar("audotoria");
        String mensaje = "Se realizo con exito , su saldo destino es:" + saldoDestino + "susaldo origen es:" + saldoOrigen;

        return mensaje;
    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        long tiempoInicio = System.nanoTime();
        
        // Imprimir el id del hilo inicial (generalmente el de Vert.x o el worker que inicia la petición)
        System.out.println("ID Hilo Reactivo Inicial: " + Thread.currentThread().threadId());
        
        Uni<BigDecimal> saldoDestino = this.bancariaService.agregaMontoPromesa(cuentaOrigen, monto);
        Uni<BigDecimal> saldoOrigen = this.bancariaService.restaMontoPromesa(cuentaDestino, monto);
      
        this.mailService.enviarMail("marcsantyshorts@gmail.com", "asunto", "cuerpo");
        this.auditoriaService.guardar("audotoria");

        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(resul -> {
            // Este bloque se ejecuta de forma asíncrona cuando las promesas se cumplen.
            // Aquí imprimimos el ID del hilo para ver si cambió al pool reactivo y el mensaje de éxito.
            System.out.println("ID Hilo al resolver Uni: " + Thread.currentThread().threadId());
            String mensaje = "Se realizo con exito , su saldo destino es:" + resul.getItem1() + "susaldo origen es:" + resul.getItem2();
            System.out.println(mensaje);
            return mensaje;
        }).subscribe().with(item -> {}); // Añadimos la suscripción para que el flujo reactivo realmente se ejecute

        // Verás que este tiempo es bajísimo porque el método no espera a que termine el .map()
        double tiempoTotalMs = (System.nanoTime() - tiempoInicio) / 1_000_000.0;
        System.out.println("Tiempo de demora en hilo principal (no bloqueante): " + tiempoTotalMs + " ms");
        
        return "finalizado";
    }
}