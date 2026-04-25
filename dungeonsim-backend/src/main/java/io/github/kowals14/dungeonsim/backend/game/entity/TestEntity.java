package io.github.kowals14.dungeonsim.backend.game.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "test")
public class TestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String body;

    public TestEntity(String body) {
        this.body = body;
    }

    public TestEntity() {
        new TestEntity("Default");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
