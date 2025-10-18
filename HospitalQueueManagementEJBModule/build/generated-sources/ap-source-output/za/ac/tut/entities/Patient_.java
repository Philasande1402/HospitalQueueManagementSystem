package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.Consultation;
import za.ac.tut.entities.MedicalRecord;
import za.ac.tut.entities.Patient.Gender;
import za.ac.tut.entities.QueueEntry;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2025-05-23T01:32:47")
@StaticMetamodel(Patient.class)
public class Patient_ { 

    public static volatile SingularAttribute<Patient, String> firstName;
    public static volatile SingularAttribute<Patient, String> lastName;
    public static volatile SingularAttribute<Patient, Gender> gender;
    public static volatile ListAttribute<Patient, MedicalRecord> medicalRecords;
    public static volatile SingularAttribute<Patient, String> contactNumber;
    public static volatile SingularAttribute<Patient, Date> dateOfBirth;
    public static volatile SingularAttribute<Patient, QueueEntry> queueEntry;
    public static volatile SingularAttribute<Patient, Long> id;
    public static volatile ListAttribute<Patient, Consultation> consultations;
    public static volatile SingularAttribute<Patient, String> email;

}