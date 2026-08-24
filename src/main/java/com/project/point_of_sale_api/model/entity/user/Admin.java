package com.project.point_of_sale_api.model.entity.user;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

/**
 * Representa a un administrador en el sistema de Punto de Venta, hereda de User.
 * <p>
 * Detalles de las anotaciones utilizadas (para estudio):
 * <ul>
 *     <li><b>Entity:</b> Permite marcar la clase como una entidad que será manejada por JPA.</li>
 *     <li><b>Table(name = "admin"):</b> Indica la tabla de la base de datos a la que hace referencia.</li>
 *     <li><b>DiscriminatorValue(value = "ADMIN"):</b> Indica el valor que se guardará en la columna discriminadora (definida en la clase padre) para identificar los registros de esta clase hija.</li>
 *     <li><b>AllArgsConstructor / NoArgsConstructor:</b> Generan constructores con todos los argumentos y sin argumentos (vacío) respectivamente.</li>
 *     <li><b>Getter / Setter:</b> Generan automáticamente los métodos de acceso para los atributos de clase.</li>
 *     <li><b>EqualsAndHashCode(callSuper = true):</b> Genera los métodos equals y hashCode, incluyendo los atributos de la superclase (User) en la evaluación.</li>
 * </ul>
 */
@Entity
@Table(name = "admin")
@DiscriminatorValue(value = "ADMIN")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class Admin extends User{

    /**
     * Correo electrónico del administrador.
     * <p>
     * <b>Column:</b> Mapeado a la columna "email" en la base de datos.
     */
    @Column(name = "email", unique = true)
    private String email;

}
