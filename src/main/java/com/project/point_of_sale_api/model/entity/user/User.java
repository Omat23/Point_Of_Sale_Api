package com.project.point_of_sale_api.model.entity.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Representa a un usuario en el sistema de Punto de Venta.
 * <p>
 * Detalles de las anotaciones utilizadas (para estudio):
 * <ul>
 *     <li><b>Entity:</b> Permite marcar la clase como una entidad que será manejada por JPA.
 *     Dicha entidad mantendrá una relación con una tabla en específica de la base de datos.</li>
 *     <li><b>Table(name = "user"):</b> Permite indicar la tabla a la cual hará referencia nuestra entidad de JPA hacia
 *     una tabla de SQL. En este caso, se hace referencia a la tabla "user".</li>
 *     <li><b>Inheritance(strategy = JOINED):</b> Permite definir una jerarquía de herencia entre clases donde la clase padre
 *     compartirá ciertas características propias de una herencia dependiendo de la estrategia utilizada, siendo estas
 *     traducidas a la base de datos. En este caso, JOINED permite la creación de una tabla padre individual y tablas hijas independientes.</li>
 *     <li><b>DiscriminatorColumn:</b> Permite definir una columna a la cual se le integrará un valor por defecto para indicar la
 *     clase a la cual pertenece dicha fila. <i>name</i> indica el nombre de la columna, y <i>discriminatorType</i> el tipo (String).</li>
 *     <li><b>NoArgsConstructor:</b> Permite la generación automática de un constructor sin argumentos (vacío).</li>
 *     <li><b>Getter:</b> Permite la generación automática de métodos getter para los atributos de clase.</li>
 * </ul>
 */
@Entity
@Table(name = "user")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "type_user", discriminatorType = DiscriminatorType.STRING)
@NoArgsConstructor
@Getter
public class User {

    /**
     * Identificador único del usuario.
     * <p>
     * <b>Detalles de anotaciones:</b>
     * <ul>
     *     <li><b>Id:</b> Permite marcar el atributo correspondiente al id de la entidad para ser tratado por JPA como Primary Key.</li>
     *     <li><b>GeneratedValue:</b> Permite indicar la generación automática de valores numéricos. La estrategia AUTO incrementa
     *     de uno en uno automáticamente el id en la base de datos por cada inserción.</li>
     *     <li><b>Column:</b> Permite indicar la columna a la cual hará referencia el atributo. <i>name</i> define el nombre en la BD.</li>
     * </ul>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_user")
    protected Long idUser;

    /**
     * Nombre(s) del usuario.
     * <p>
     * <b>Column:</b> Mapeado a la columna "name" en la base de datos.
     */
    @Column(name = "name")
    protected String name;

    /**
     * Apellido paterno del usuario.
     * <p>
     * <b>Column:</b> Mapeado a la columna "paternal_surname" en la base de datos.
     */
    @Column(name = "paternal_surname")
    protected String paternalSurname;

    /**
     * Apellido materno del usuario.
     * <p>
     * <b>Column:</b> Mapeado a la columna "maternal_surname" en la base de datos.
     */
    @Column(name = "maternal_surname")
    protected String maternalSurname;

    /**
     * Fecha de nacimiento del usuario.
     * <p>
     * <b>Column:</b> Mapeado a la columna "date_of_birthday" en la base de datos.
     */
    @Column(name = "date_of_birthday")
    protected LocalDate birthDate;

    /**
     * Contraseña del usuario para el inicio de sesión.
     * <p>
     * <b>Column:</b> Mapeado a la columna "password" en la base de datos.
     */
    @Column(name = "password")
    protected String password;

    /**
     * Se hace uso de un constructor con todos los parámetros excepto el id debido a que su generación será automáticamente
     * generada por la base de datos.
     *
     * @param name            Nombre del usuario.
     * @param paternalSurname Apellido paterno.
     * @param maternalSurname Apellido materno.
     * @param birthDate       Fecha de nacimiento.
     * @param password        Contraseña para el inicio de sesión.
     */
    public User(String name, String paternalSurname, String maternalSurname, LocalDate birthDate, String password) {
        this.name = name;
        this.paternalSurname = paternalSurname;
        this.maternalSurname = maternalSurname;
        this.birthDate = birthDate;
        this.password = password;
    }
}
