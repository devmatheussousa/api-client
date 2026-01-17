package com.example.AprenderDockerSpring.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "clientes")
@EntityListeners(AuditingEntityListener.class) // Habilita o listener de auditoria para a entidade Cliente
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder // Habilita o padrão Builder para a classe Cliente
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include // Inclui o campo id na comparação de igualdade e hashcode
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(length = 120)
    private String telefone;

    @ManyToOne(fetch = FetchType.LAZY) // Define o relacionamento muitos-para-um com a entidade Usuario
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @CreatedDate // Anotação que indica que o campo createdAt deve ser preenchido automaticamente com a data e hora de criação do registro
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate // Anotação que indica que o campo updatedAt deve ser preenchido automaticamente com a data e hora da última modificação do registro
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public boolean hasUsuario(){
        return this.usuario != null;
    }

}
