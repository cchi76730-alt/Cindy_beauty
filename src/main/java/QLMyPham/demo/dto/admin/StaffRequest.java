package QLMyPham.demo.dto.admin;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StaffRequest {
    private String username;
    private String password;
    private String email;
}
