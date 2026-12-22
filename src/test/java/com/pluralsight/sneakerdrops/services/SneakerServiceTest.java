package com.pluralsight.sneakerdrops.services;

import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class SneakerServiceTest {

    @Mock
    private SneakerRepository sneakerRepository;

    private SneakerService sneakerService;

    @BeforeEach
    void setUp() {
        sneakerService = new SneakerService(sneakerRepository);
    }


}