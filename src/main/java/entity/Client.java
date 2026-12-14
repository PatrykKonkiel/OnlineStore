package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Client {
    private String name;
    private String lastName;
    private String email;
    private String address;
}
