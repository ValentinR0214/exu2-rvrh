package mx.edu.utez.Server.operaciones.controller;

import mx.edu.utez.Server.operaciones.model.OperacionesDTO;
import org.springframework.stereotype.Service;

@Service
public class OperacionesService {

    public Double sumarNumeros(OperacionesDTO dto){
        if(dto.getNum1() == null || dto.getNum2() == null){
           throw new IllegalArgumentException("Los numeros no pueden ser nulos");
        }
        return dto.getNum1() + dto.getNum2();
    }
}
