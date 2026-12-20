package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@ToString
@AllArgsConstructor
@Getter
public class Client {
    private String name;
    private String lastName;
    private String email;
    private String address;
}
