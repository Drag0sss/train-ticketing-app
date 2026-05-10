package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Station;
import com.example.demo.model.Train;
import com.example.demo.repository.IBookingRepository;
import com.example.demo.repository.ITrainRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private ITrainRepository trainRepo;

    @Mock
    private IBookingRepository bookingRepo;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private AdminService adminService;

    @Test
    @DisplayName("Should notify all passengers when train is delayed")
    void shouldNotifyPassengersOnDelay() {
        // Arrange
        String trainId = "IR1580";
        Station dep = new Station("Bucharest");
        Station arr = new Station("Brasov");
        Train mockTrain = new Train(trainId, null, 100);

        when(trainRepo.findById(trainId)).thenReturn(Optional.of(mockTrain));

        List<Booking> mockBookings = List.of(
                new Booking("passenger1@test.com", mockTrain, 2, dep, arr),
                new Booking("passenger2@test.com", mockTrain, 1, dep, arr)
        );
        when(bookingRepo.findByTrainId(trainId)).thenReturn(mockBookings);

        adminService.markTrainDelay(trainId, true);

        verify(notificationService, times(2)).sendEmail(anyString(), contains("DELAY"), anyString());
    }

    @Test
    @DisplayName("Should update status but not notify if no bookings exist")
    void shouldNotNotifyIfNoBookings() {
        String trainId = "EMPTY_TRAIN";
        Train mockTrain = new Train(trainId, null, 100);
        when(trainRepo.findById(trainId)).thenReturn(Optional.of(mockTrain));
        when(bookingRepo.findByTrainId(trainId)).thenReturn(List.of());

        adminService.markTrainDelay(trainId, true);

        verify(trainRepo).save(mockTrain);
        verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
    }
}