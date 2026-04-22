package org.iesvdm.tddjava.asserts;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.comparesEqualTo;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class PreguntasTest {

    // -----------------------------
    // 1. BigDecimal
    // -----------------------------
    @Test
    void shouldCompareInvoiceTotal() {

        BigDecimal expected = new BigDecimal("121.00");
        BigDecimal actual = new BigDecimal("121.0");

        assertNotEquals(expected, actual);
        assertTrue(expected.compareTo(actual) == 0);

        BigDecimal menor = new BigDecimal("10.01");
        BigDecimal mayor = new BigDecimal("10.02");

        assertTrue(menor.compareTo(mayor) < 0);
        assertTrue(mayor.compareTo(menor) > 0);

        BigDecimal suma = menor.add(mayor);
        assertEquals(new BigDecimal("20.03"), suma);

        assertThat(expected, comparesEqualTo(actual));
    }

    // -----------------------------
    // 2. Integer.parseInt
    // -----------------------------
    @Test
    void shouldRejectInvalidInteger() {
        assertThrows(IllegalArgumentException.class,
                () -> Integer.parseInt("12A"));
    }

    @Test
    void shouldRejectInvalidIntegerExactly() {
        assertThrowsExactly(IllegalArgumentException.class,
                () -> Integer.parseInt("12A"));
    }

    // -----------------------------
    // 3. UserDto
    // -----------------------------
    record UserDto(String name, String email, int age) {}

    @Test
    void shouldValidateUserDto() {
        UserDto user = new UserDto("Alice", "alice@example.com", 30);

        assertAll("user",
                () -> assertEquals("Alice", user.name()),
                () -> assertTrue(user.email().contains("@")),
                () -> assertTrue(user.age() >= 18)
        );
    }

    // -----------------------------
    // 4. Iterable ordenado
    // -----------------------------
    @Test
    void shouldReturnSortedNames() {
        List<String> expected = List.of("Ana", "Luis", "Zoe");
        Iterable<String> actual =
                new LinkedHashSet<>(List.of("Ana", "Luis", "Zoe"));

        assertIterableEquals(expected, actual);
    }

    // -----------------------------
    // 5. assertLinesMatch
    // -----------------------------
    @Test
    void shouldMatchLogLines() {
        List<String> expected = List.of(
                "INFO .* started",
                "Processed \\d+ records"
        );

        List<String> actual = List.of(
                "INFO import-42 started",
                "Processed 15 records"
        );

        assertLinesMatch(expected, actual);
    }

    // -----------------------------
    // 6. checksumService (stub)
    // -----------------------------
    static class ChecksumService {
        byte[] sha256Prefix(String file) {
            return new byte[]{10, 20, 30, 40}; // stub
        }
    }

    ChecksumService checksumService = new ChecksumService();

    @Test
    void shouldGenerateExpectedChecksum() {
        byte[] expected = new byte[]{10, 20, 30, 40};
        byte[] actual = checksumService.sha256Prefix("report.csv");

        assertArrayEquals(expected, actual);
    }

    // -----------------------------
    // 7. Singleton TaxConfig
    // -----------------------------
    static class TaxConfig {
        private static final TaxConfig INSTANCE = new TaxConfig();
        private TaxConfig() {}
        public static TaxConfig getInstance() { return INSTANCE; }
    }

    @Test
    void shouldReuseSameConfigInstance() {
        TaxConfig expected = TaxConfig.getInstance();
        TaxConfig actual = TaxConfig.getInstance();

        assertSame(expected, actual);
    }

    // -----------------------------
    // 8. Defensive copy
    // -----------------------------
    static class Order {
        private final List<String> items;

        Order(List<String> items) {
            this.items = List.copyOf(items);
        }

        List<String> getItemsView() {
            return List.copyOf(items);
        }

        List<String> copyItems() {
            return List.copyOf(items);
        }
    }

    @Test
    void shouldReturnDefensiveCopy() {
        Order order = new Order(List.of("CPU", "RAM"));

        List<String> exported = order.getItemsView();
        List<String> snapshot = order.copyItems();

        assertEquals(exported, snapshot);
        assertNotSame(exported, snapshot);
    }

    // -----------------------------
    // 9. assertDoesNotThrow
    // -----------------------------
    @Test
    void shouldParseIsoDate() {
        LocalDate date = assertDoesNotThrow(
                () -> LocalDate.parse("2026-04-09")
        );

        assertEquals(2026, date.getYear());
    }

    @Test
    void shouldBuildExpectedTaxMap() {
    Map<String, Integer> expected = new LinkedHashMap<>();
    expected.put("IVA", 21);
    expected.put("IRPF", 15);

    Map<String, Integer> actual = new HashMap<>();
    actual.put("IRPF", 15);
    actual.put("IVA", 21);

    assertEquals(expected, actual); 
    }   
}
