package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.Doctor;
import za.ac.tut.entities.Patient;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2025-05-23T01:32:47")
@StaticMetamodel(Consultation.class)
public class Consultation_ { 

    public static volatile SingularAttribute<Consultation, Doctor> doctor;
    public static volatile SingularAttribute<Consultation, Date> consultationDate;
    public static volatile SingularAttribute<Consultation, String> notes;
    public static volatile SingularAttribute<Consultation, Patient> patient;
    public static volatile SingularAttribute<Consultation, String> diagnosis;
    public static volatile SingularAttribute<Consultation, Long> id;
    public static volatile SingularAttribute<Consultation, Boolean> completed;
    public static volatile SingularAttribute<Consultation, String> prescriptions;

}