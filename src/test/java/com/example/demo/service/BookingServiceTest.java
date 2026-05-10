package com.example.demo.service;

import com.example.demo.model.Station;
import com.example.demo.model.Train;
import com.example.demo.repository.IBookingRepository;
import com.example.demo.repository.IStationRepository;
import com.example.demo.repository.ITrainRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private ITrainRepository trainRepo;
    @Mock
    private IBookingRepository bookingRepo;
    @Mock
    private IStationRepository stationRepo;
    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private BookingService bookingService;

    @Test
    @DisplayName("Should prevent overbooking with correct error message")
    void shouldPreventOverbooking() {
        String trainId = "IR1580";
        Train mockTrain = new Train(trainId, null, 100);
        mockTrain.setReservedSeats(90);

        Station s1 = new Station("Bucharest");
        Station s2 = new Station("Brasov");

        when(trainRepo.findById(trainId)).thenReturn(Optional.of(mockTrain));
        when(stationRepo.findByName("Bucharest")).thenReturn(Optional.of(s1));
        when(stationRepo.findByName("Brasov")).thenReturn(Optional.of(s2));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            bookingService.reserveTickets("user@test.com", trainId, 20, "Bucharest", "Brasov");
        });

        assertTrue(exception.getMessage().contains("Not enough seats"),
                "Expected overbooking message but got: " + exception.getMessage());
    }

    @Test
    @DisplayName("Should complete booking process successfully")
    void shouldCompleteBookingProcess() {
        String trainId = "IR1580";
        Train mockTrain = new Train(trainId, null, 100);
        Station s1 = new Station("Bucharest");
        Station s2 = new Station("Brasov");

        when(trainRepo.findById(trainId)).thenReturn(Optional.of(mockTrain));
        when(stationRepo.findByName("Bucharest")).thenReturn(Optional.of(s1));
        when(stationRepo.findByName("Brasov")).thenReturn(Optional.of(s2));

        bookingService.reserveTickets("user@test.com", trainId, 2, "Bucharest", "Brasov");

        verify(bookingRepo, times(1)).save(any());
        verify(notificationService).sendEmail(anyString(), anyString(), anyString());
    }
}