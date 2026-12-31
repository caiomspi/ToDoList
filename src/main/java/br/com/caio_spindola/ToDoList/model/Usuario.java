package br.com.caio_spindola.ToDoList.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;

@Entity
@Table
@Data
public class Usuario {

    @Id
    @Column(name = "id")
    private UUID user_id;

    @Column(nullable = false, length = 30)
    private String user;

    @Column(nullable = false, length = 64)
    private String pass;
}
