package com.example.proveedor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Data // Lombok: genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor // Lombok: genera un constructor vacío
@AllArgsConstructor // Lombok: genera un constructor con todos los atributos
@Table("proveedor") // Indica que esta clase está mapeada a la tabla "proveedor" en la BD
public class Proveedor {

    @Id
    private Long id;
    //Nombre del proveedor (campo obligatorio en la BD)
    private String nombre;

    //Dirección física del proveedor
    private String direccion;

    //Teléfono de contacto
    private String telefono;

    //Correo electrónico del proveedor (es único en la BD)
    private String email;

    //Estado del proveedor (true = activo, false = inactivo)
    private Boolean activo;

    //Fecha y hora de creación del registro
    private Instant fechaCreacion;
}
