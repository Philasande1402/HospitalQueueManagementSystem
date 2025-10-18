package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.Doctor;
import za.ac.tut.entities.Patient;
import za.ac.tut.entities.QueueEntry.Priority;
import za.ac.tut.entities.QueueEntry.Status;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2025-05-23T01:32:47")
@StaticMetamodel(QueueEntry.class)
public class QueueEntry_ { 

    public static volatile SingularAttribute<QueueEntry, Date> registrationTime;
    public static volatile SingularAttribute<QueueEntry, Doctor> assignedDoctor;
    public static volatile SingularAttribute<QueueEntry, String> notes;
    public static volatile SingularAttribute<QueueEntry, Patient> patient;
    public static volatile SingularAttribute<QueueEntry, Integer> queueNumber;
    public static volatile SingularAttribute<QueueEntry, Long> id;
    public static volatile SingularAttribute<QueueEntry, Priority> priority;
    public static volatile SingularAttribute<QueueEntry, Status> status;

}