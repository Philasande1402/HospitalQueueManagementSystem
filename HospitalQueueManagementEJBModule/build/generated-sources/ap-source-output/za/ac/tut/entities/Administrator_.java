package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;
import za.ac.tut.entities.AccountStatus;
import za.ac.tut.entities.Clerk;
import za.ac.tut.entities.Doctor;

@Generated(value="EclipseLink-2.7.10.v20211216-rNA", date="2025-05-23T01:32:47")
@StaticMetamodel(Administrator.class)
public class Administrator_ { 

    public static volatile SingularAttribute<Administrator, Date> lastLogin;
    public static volatile SingularAttribute<Administrator, String> password;
    public static volatile SingularAttribute<Administrator, String> phoneNumber;
    public static volatile SingularAttribute<Administrator, Long> adminId;
    public static volatile SingularAttribute<Administrator, String> fullName;
    public static volatile ListAttribute<Administrator, Doctor> managedDoctors;
    public static volatile ListAttribute<Administrator, Clerk> managedClerks;
    public static volatile SingularAttribute<Administrator, String> email;
    public static volatile SingularAttribute<Administrator, String> username;
    public static volatile SingularAttribute<Administrator, AccountStatus> status;

}