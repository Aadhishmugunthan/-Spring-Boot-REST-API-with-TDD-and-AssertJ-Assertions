package com.ttd.tddrest;


import lombok.Builder;
import lombok.Value;

@Builder(toBuilder = true)
@Value
public class User {

    Long userId;
    String username;
    String firstName;
    String lastName;

}
