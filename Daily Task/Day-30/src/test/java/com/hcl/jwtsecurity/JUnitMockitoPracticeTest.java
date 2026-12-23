package com.hcl.jwtsecurity;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Day 32 - JUnit 5 and Mockito")
class JUnitMockitoPracticeTest {

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private BookingService bookingService;

    @BeforeAll
    static void beforeAll() {
        System.out.println("BeforeAll :: Started");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("BeforeEach :: Initializing test");
    }

    @AfterEach
    void afterEach() {
        System.out.println("AfterEach :: Test completed");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("AfterAll :: Completed");
    }

    // 1. Basic JUnit test
    @Test
    @DisplayName("Should add two numbers")
    void shouldAddTwoNumbers() {
        int result = 10 + 20;
        assertEquals(30, result);
    }

    // 2. Assertions
    @Test
    @DisplayName("Should validate assertions")
    void shouldValidateAssertions() {
        String status = "CONFIRMED";

        assertAll(
                () -> assertNotNull(status),
                () -> assertEquals("CONFIRMED", status),
                () -> assertTrue(status.startsWith("CONF")),
                () -> assertFalse(status.isEmpty())
        );
    }

    // 3. Exception testing
    @Test
    @DisplayName("Should reject invalid booking ID")
    void shouldRejectInvalidBookingId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> bookingService.getBooking(0L)
        );
    }

    // 4. Parameterized tests
    @ParameterizedTest
    @CsvSource({
            "100, 200, 300",
            "10, 20, 30",
            "5, 5, 10",
            "50, 25, 75"
    })
    @DisplayName("Should add multiple number combinations")
    void shouldAddMultipleNumbers(
            int a, int b, int expected) {

        assertEquals(expected, a + b);
    }

    // 5. Mockito stubbing
    @Test
    @DisplayName("Should return booking from mocked repository")
    void shouldReturnBooking() {

        Booking booking =
                new Booking(101L, "Hussain", "CONFIRMED");

        when(bookingRepository.findById(101L))
                .thenReturn(Optional.of(booking));

        Booking result = bookingService.getBooking(101L);

        assertNotNull(result);
        assertEquals(101L, result.getId());
        assertEquals("Hussain", result.getPassengerName());
        assertEquals("CONFIRMED", result.getStatus());

        verify(bookingRepository).findById(101L);
    }

    // 6. Behavior verification
    @Test
    @DisplayName("Should verify repository invocation")
    void shouldVerifyRepositoryInvocation() {

        Booking booking =
                new Booking(102L, "Hussain", "CONFIRMED");

        when(bookingRepository.findById(102L))
                .thenReturn(Optional.of(booking));

        bookingService.getBooking(102L);

        verify(bookingRepository, times(1))
                .findById(102L);

        verify(bookingRepository, never())
                .deleteById(102L);
    }

    // 7. ArgumentCaptor
    @Test
    @DisplayName("Should capture saved booking")
    void shouldCaptureSavedBooking() {

        Booking booking =
                new Booking(103L, "Hussain", "CONFIRMED");

        bookingService.saveBooking(booking);

        ArgumentCaptor<Booking> captor =
                ArgumentCaptor.forClass(Booking.class);

        verify(bookingRepository).save(captor.capture());

        Booking captured = captor.getValue();

        assertEquals(103L, captured.getId());
        assertEquals("Hussain", captured.getPassengerName());
        assertEquals("CONFIRMED", captured.getStatus());
    }

    // 8. Not found
    @Test
    @DisplayName("Should throw exception when booking is absent")
    void shouldThrowExceptionWhenBookingNotFound() {

        when(bookingRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> bookingService.getBooking(999L)
        );

        verify(bookingRepository).findById(999L);
    }

    // 9. Disabled test
    @Disabled("Demonstration of Disabled annotation")
    @Test
    void disabledTestExample() {
        assertEquals(10, 5);
    }

    // Test service
    static class BookingService {

        private final BookingRepository bookingRepository;

        BookingService(BookingRepository bookingRepository) {
            this.bookingRepository = bookingRepository;
        }

        Booking getBooking(Long id) {

            if (id == null || id <= 0) {
                throw new IllegalArgumentException(
                        "Invalid booking ID"
                );
            }

            return bookingRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Booking not found"));
        }

        void saveBooking(Booking booking) {
            bookingRepository.save(booking);
        }
    }

    // Mocked repository interface
    interface BookingRepository {

        Optional<Booking> findById(Long id);

        Booking save(Booking booking);

        void deleteById(Long id);
    }

    // Test model
    static class Booking {

        private final Long id;
        private final String passengerName;
        private final String status;

        Booking(Long id, String passengerName, String status) {
            this.id = id;
            this.passengerName = passengerName;
            this.status = status;
        }

        public Long getId() {
            return id;
        }

        public String getPassengerName() {
            return passengerName;
        }

        public String getStatus() {
            return status;
        }
    }
}
