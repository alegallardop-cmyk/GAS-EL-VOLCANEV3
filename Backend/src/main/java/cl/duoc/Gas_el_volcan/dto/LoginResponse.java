package cl.duoc.Gas_el_volcan.dto;

import cl.duoc.Gas_el_volcan.model.Cliente;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private Cliente usuario;
}
