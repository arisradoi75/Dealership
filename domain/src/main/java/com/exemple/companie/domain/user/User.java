package com.exemple.companie.domain.user;

import com.exemple.companie.domain.DDD;
// AGGREGATE ROOT pentru un cont. Nu implementează UserDetails: aceea e o problemă de Spring Security,
// iar domeniul nu depinde de Spring (vezi UserPrincipal în app-jar).
@DDD.Aggregate
public class User {

    private Integer id;
    private String name;
    private String username;
    private String email;
    private String passwordHash;
    private TypeUser type;

    // Cerut de Hibernate. Codul nostru nu-l folosește.
    protected User() {
    }

    public static User create(String name, String username, String email, String passwordHash, TypeUser type) {
        User user = new User();
        user.name = name;
        user.username = username;
        user.email = email;
        user.passwordHash = passwordHash;
        user.type = type;
        return user;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public TypeUser getType() {
        return type;
    }
}
