/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package za.ac.tut.ejb.bl;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entities.Consultation;

/**
 *
 * @author Mmaga
 */
@Local
public interface ConsultationFacadeLocal {

   Consultation findById(Long id);
   
   List<Consultation> findByPatientId(Long patientId);
   
   Consultation save(Consultation consultation);
   
    
}
