package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.Doctor;
import za.ac.tut.entities.Patient;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2025-05-23T01:32:47")
@StaticMetamodel(MedicalRecord.class)
public class MedicalRecord_ { 

    public static volatile SingularAttribute<MedicalRecord, String> bloodPressure;
    public static volatile SingularAttribute<MedicalRecord, Doctor> doctor;
    public static volatile SingularAttribute<MedicalRecord, String> notes;
    public static volatile SingularAttribute<MedicalRecord, Integer> respiratoryRate;
    public static volatile SingularAttribute<MedicalRecord, Integer> oxygenSaturation;
    public static volatile SingularAttribute<MedicalRecord, Patient> patient;
    public static volatile SingularAttribute<MedicalRecord, Double> temperature;
    public static volatile SingularAttribute<MedicalRecord, Integer> pulse;
    public static volatile SingularAttribute<MedicalRecord, String> diagnosis;
    public static volatile SingularAttribute<MedicalRecord, Date> recordDate;
    public static volatile SingularAttribute<MedicalRecord, Long> id;
    public static volatile SingularAttribute<MedicalRecord, String> prescriptions;

}