package com.secor.cwa;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "profiles")
@Getter
@Setter
public class Profile
{
    @Id
    String phone;
    String firstName;
    String lastName;
    String email;
    String city;
}
