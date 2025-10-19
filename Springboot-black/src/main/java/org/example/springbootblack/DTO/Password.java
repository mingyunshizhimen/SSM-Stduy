package org.example.springbootblack.DTO;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class Password {
    private String oldPassword;
    private String newPassword;
    private String confirmPassword;
}
