package io.github.kowals14.dungeonsim.backend.game.service;

import io.github.kowals14.dungeonsim.backend.game.mapper.TestMapper;
import io.github.kowals14.dungeonsim.backend.game.model.TestModel;
import io.github.kowals14.dungeonsim.backend.game.repository.TestRepository;
import io.github.kowals14.dungeonsim.shared.dto.TestDTO;
import org.springframework.stereotype.Service;

@Service
public class TestService {
    private final TestRepository testRepository;
    private final TestMapper mapper;

    public TestService(
            TestRepository testRepository,
            TestMapper mapper
    ) {
        this.testRepository = testRepository;
        this.mapper = mapper;
    }

    public TestDTO getTest(Long id) {
        return mapper.toTestDTO(
                new TestModel(testRepository.findById(id)
                                            .get())
        );
    }
}
