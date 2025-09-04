package com.nithin.blog_application.Payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;


//@Setter
//@Getter
//@NoArgsConstructor
// NoArgsConstructor is used to create a no-argument constructor
// AllArgsConstructor is used to create a constructor with all fields
//@RequiredArgsConstructor is used to create a constructor with final fields and fields with constraints(like @NotNull)
public class UserDto {
    private int id;
    @NotEmpty
    private String name;
    @Email
    private String email;
    @Size(message = "Password length should be in between 6 and 15 characters" ,min= 6, max = 15)
    private String password;
    private String about;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

}
