package com.puce.entity;

import com.puce.roles.TipoTarjeta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tarjetas_suscripcion")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TarjetaSuscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoTarjeta tipo;

    @OneToOne(mappedBy = "tarjetaSuscripcion")
    private Usuario usuario;

}
