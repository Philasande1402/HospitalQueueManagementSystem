package za.ac.tut.entities;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.AccountStatus;
import za.ac.tut.entities.Consultation;
import za.ac.tut.entities.QueueEntry;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2025-05-23T01:32:47")
@StaticMetamodel(Doctor.class)
public class Doctor_ { 

    public static volatile SingularAttribute<Doctor, Integer> assignedPatients;
    public static volatile SingularAttribute<Doctor, String> lastName;
    public static volatile SingularAttribute<Doctor, String> firstName;
    public static volatile SingularAttribute<Doctor, String> password;
    public static volatile SingularAttribute<Doctor, String> contactNumber;
    public static volatile SingularAttribute<Doctor, String> specialization;
    public static volatile SingularAttribute<Doctor, Long> id;
    public static volatile ListAttribute<Doctor, Consultation> consultations;
    public static volatile SingularAttribute<Doctor, String> email;
    public static volatile ListAttribute<Doctor, QueueEntry> queueEntries;
    public static volatile SingularAttribute<Doctor, String> username;
    public static volatile SingularAttribute<Doctor, AccountStatus> status;

}