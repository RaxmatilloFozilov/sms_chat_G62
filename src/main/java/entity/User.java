package entity;

import enums.Status;
import enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString(exclude = "password")
public class User {

    private String id;
    private String fullName;
    private String email;
    private String password;
    private Status status;
    private UserRole role;
}