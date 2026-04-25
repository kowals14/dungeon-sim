package io.github.kowals14.dungeonsim.backend.game.mapper;

import io.github.kowals14.dungeonsim.backend.game.model.TestModel;
import io.github.kowals14.dungeonsim.shared.dto.TestDTO;
import org.springframework.stereotype.Component;

@Component
public class TestMapper {
    public TestDTO toTestDTO(TestModel testModel) {
        return new TestDTO(
                testModel.getInstanceId(),
                testModel.getBody()
        );
    }
}
