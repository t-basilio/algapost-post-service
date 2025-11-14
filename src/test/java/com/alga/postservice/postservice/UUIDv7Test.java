package com.alga.postservice.postservice;

import com.alga.postservice.postservice.common.IdGenerator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.UUID;

class UUIDv7Test {

    @Test
    void shouldGenerationUUIDv7() {
        UUID uuid = IdGenerator.generateTimeBasedUUID();

        Assertions.assertEquals(7, uuid.version());
    }
}
