

package com.consecionaria.automoviles;

import com.consecionaria.automoviles.igu.Principal;
import com.consecionaria.automoviles.logica.Automovil;
import com.consecionaria.automoviles.persistencia.AutomovilJpaController;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class Automoviles {

    public static void main(String[] args) {
        Principal main_panel= new Principal();
        main_panel.setVisible(true);
        main_panel.setLocationRelativeTo(null);
        

        Automovil auto = new Automovil();
        auto.setMarca("Toyota");
        auto.setModelo("Corolla");

        //automovilController.create(auto);

    }
}
