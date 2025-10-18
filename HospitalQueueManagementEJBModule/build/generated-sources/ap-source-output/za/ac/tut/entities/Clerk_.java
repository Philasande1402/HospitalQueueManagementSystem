package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.AccountStatus;
import za.ac.tut.entities.Patient;
import za.ac.tut.entities.QueueEntry;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2025-05-23T01:32:47")
@StaticMetamodel(Clerk.class)
public class Clerk_ { 

    public static volatile SingularAttribute<Clerk, Date> lastLogin;
    public static volatile ListAttribute<Clerk, Patient> registeredPatients;
    public static volatile SingularAttribute<Clerk, String> password;
    public static volatile SingularAttribute<Clerk, String> role;
    public static volatile SingularAttribute<Clerk, String> phoneNumber;
    public static volatile ListAttribute<Clerk, QueueEntry> registeredQueueEntries;
    public static volatile SingularAttribute<Clerk, Long> clerkId;
    public static volatile SingularAttribute<Clerk, String> fullName;
    public static volatile SingularAttribute<Clerk, String> email;
    public static volatile SingularAttribute<Clerk, String> username;
    public static volatile SingularAttribute<Clerk, AccountStatus> status;

}