package modelo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

	public static void main(String[] args) {
		try {
            // Carga la configuración del archivo persistence.xml
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("ProyectoJPA02");
            EntityManager em = emf.createEntityManager();
            
            System.out.println("-------------------------------------------------");
            System.out.println("¡Éxito! Las tablas se han creado en la base de datos.");
            System.out.println("-------------------------------------------------");
            
            em.close();
            emf.close();
        } catch (Exception e) {
            System.err.println("Error al conectar o generar las tablas:");
            e.printStackTrace();
        }

	}

}





