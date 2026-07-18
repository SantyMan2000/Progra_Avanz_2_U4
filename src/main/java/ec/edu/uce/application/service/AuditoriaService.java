package ec.edu.uce.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class AuditoriaService {

    public void guardar(String auditoria){

         try{
        Thread.sleep(1000);

    } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();

        System.out.println("se registra la auditoria: " );
    }

}
}