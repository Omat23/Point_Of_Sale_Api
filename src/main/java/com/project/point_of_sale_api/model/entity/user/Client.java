package com.project.point_of_sale_api.model.entity.user;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

/**
 * Representa a un cliente en el sistema de Punto de Venta, hereda de User.
 * <p>
 * Detalles de las anotaciones utilizadas (para estudio):
 * <ul>
 *     <li><b>Entity:</b> Permite marcar la clase como una entidad que será manejada por JPA.</li>
 *     <li><b>Table(name = "client"):</b> Indica la tabla de la base de datos a la que hace referencia.</li>
 *     <li><b>DiscriminatorValue(value = "CLIENT"):</b> Indica el valor que se guardará en la columna discriminadora (definida en la clase padre) para identificar los registros de esta clase hija.</li>
 *     <li><b>AllArgsConstructor / NoArgsConstructor:</b> Generan constructores con todos los argumentos y sin argumentos (vacío) respectivamente.</li>
 *     <li><b>Getter / Setter:</b> Generan automáticamente los métodos de acceso para los atributos de clase.</li>
 *     <li><b>EqualsAndHashCode(callSuper = true):</b> Genera los métodos equals y hashCode, incluyendo los atributos de la superclase (User) en la evaluación.</li>
 * </ul>
 */
@Entity
@Table(name = "client")
@DiscriminatorValue(value = "CLIENT")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class Client extends User{

    /**
     * Número de teléfono del cliente.
     * <p>
     * <b>Column:</b> Mapeado a la columna "phone" en la base de datos.
     */
    @Column(name = "phone", unique = true)
    private String phoneNumber;

}
