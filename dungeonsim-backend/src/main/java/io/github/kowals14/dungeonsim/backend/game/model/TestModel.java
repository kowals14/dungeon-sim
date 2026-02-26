package io.github.kowals14.dungeonsim.backend.game.model;

import io.github.kowals14.dungeonsim.backend.game.entity.TestEntity;

import java.util.UUID;

public class TestModel {
    private final UUID instanceId;
    private String body;

    public TestModel(String body) {
        this.instanceId = UUID.randomUUID();
        this.body = body;
    }

    public TestModel(TestEntity testEntity) {
        this.instanceId =  UUID.randomUUID();
        this.body = testEntity.getBody();
    }

    public UUID getInstanceId() {
        return instanceId;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
