package org.example.Itiplab3;

import org.junit.jupiter.api.*;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BasicConceptsTest {

    @BeforeEach
    void setup() { System.out.println("Подготовка перед каждым тестом"); }

    @AfterEach
    void tearDown() { System.out.println("Завершение после каждого теста"); }

    @Test
    void shouldCheckAssertions() {
        String value = "Guttier";
        assertEquals("Guttier", value);
        assertNotNull(value);
        assertTrue(value.startsWith("Gu"));
        assertFalse(value.isEmpty());
    }

    @Test
    void shouldThrowException() {
        assertThrows(ArithmeticException.class, () -> { int result = 10 / 0; });
    }

    @Test
    void shouldSpyOnList() {
        List<String> list = new ArrayList<>();
        List<String> spyList = spy(list);
        spyList.add("Guttier");
        verify(spyList).add("Guttier");
        assertEquals(1, spyList.size());
    }
}