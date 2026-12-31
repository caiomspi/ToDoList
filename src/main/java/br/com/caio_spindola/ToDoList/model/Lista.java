package br.com.caio_spindola.ToDoList.model;

import br.com.caio_spindola.ToDoList.enums.Prioridades;
import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.UUID;

public class Lista {
    @Id
    @Column
    private UUID id;

    @Column(length = 150)
    private String descricao;

    @Column
    @Enumerated(EnumType.STRING)
    private Prioridades prioridade;

    @Column
    private Timestamp hora;

    @JoinColumn(name="user_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario usuario;
}
