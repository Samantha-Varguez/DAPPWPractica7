package org.uv.DAPPWebPractice07;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController; 

@RestController
@RequestMapping("/empleados")
@CrossOrigin(origins = "http://localhost:5173") 
public class ControllerEmpleados { 

    @Autowired
private RepositoryEmpleados RepositoryEmpleados;

    @GetMapping("/holamundo/{val}")
    public String holaMundo(@PathVariable String val){
        return "HolaMundo " + val;
    }

    @GetMapping
    public List <Empleado> obtenerEmpleados() {
        return RepositoryEmpleados.findAll(Sort.by(Sort.Direction.ASC, "clave"));
    
}

@GetMapping("/{id}")
public Empleado findById(@PathVariable Long Id) {
    Optional<Empleado> optionalEmpleados = RepositoryEmpleados.findById(Id);
    if (!optionalEmpleados.isEmpty())
        return optionalEmpleados.get();
    else
        return null;
}

@PostMapping
public ResponseEntity<Empleado> guardar(@RequestBody Empleado emp) {
    Empleado empNew=RepositoryEmpleados.save(emp);
    return ResponseEntity.ok(empNew);


}

  @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Long id, @RequestBody Empleado empleadoActualizado) {
        Optional<Empleado> optionalEmpleado = RepositoryEmpleados.findById(id);

        if (optionalEmpleado.isPresent()) {
            Empleado empleadoEx = optionalEmpleado.get();
            // Update the fields you want (example):
            empleadoEx.setNombre(empleadoActualizado.getNombre());
            empleadoEx.setDireccion(empleadoActualizado.getDireccion());
            empleadoEx.setTelefono(empleadoActualizado.getTelefono());

            // Save updated employee
            Empleado empleadoGuardado = RepositoryEmpleados.save(empleadoEx);
            return ResponseEntity.ok(empleadoGuardado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ DELETE employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Long id) {
        Optional<Empleado> optionalEmpleado = RepositoryEmpleados.findById(id);

        if (optionalEmpleado.isPresent()) {
            RepositoryEmpleados.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }


}