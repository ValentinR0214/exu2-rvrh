package mx.edu.utez.Server.operaciones.controller;

import mx.edu.utez.Server.operaciones.model.OperacionesDTO;
import mx.edu.utez.Server.utils.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/operaciones")
@CrossOrigin(origins = {"*"})
public class OperacionesController {

    @Autowired
    private OperacionesService operacionesService;

    @PostMapping("/sumar")
    public ResponseEntity<APIResponse<Double>> realizarSuma(@RequestBody OperacionesDTO dto){
        try{
            Double resultado = operacionesService.sumarNumeros(dto);
            APIResponse<Double> response = new APIResponse<>("Suma realizada con exito", resultado, true);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch(Exception e){
            APIResponse<Double> errorResponse = new APIResponse<>("Error al realiar la operacion" + e.getMessage(), null, false);
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        }
    }
}
