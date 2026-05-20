package com.udacity.catpoint.service;

import com.udacity.catpoint.data.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SecurityServiceTest {

    private SecurityService securityService;
    private SecurityRepository securityRepository;
    private ImageService imageService;

    private Set<Sensor> sensors;

    @BeforeEach
    void setUp() {
        securityRepository = mock(SecurityRepository.class);
        imageService = mock(ImageService.class);

        sensors = new HashSet<>();

        when(securityRepository.getSensors()).thenReturn(sensors);
        when(securityRepository.getArmingStatus()).thenReturn(ArmingStatus.ARMED_HOME); // ✅ FIX

        // simulate real alarm state behavior
        AlarmStatus[] status = {AlarmStatus.NO_ALARM};

        doAnswer(invocation -> {
            status[0] = invocation.getArgument(0);
            return null;
        }).when(securityRepository).setAlarmStatus(any());

        when(securityRepository.getAlarmStatus()).thenAnswer(invocation -> status[0]);

        securityService = new SecurityService(securityRepository, imageService);
    }

    @Test
    void testPendingAlarmWhenSensorActivated() {
        Sensor sensor = new Sensor("door", SensorType.DOOR);

        sensors.add(sensor);

        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);
        securityService.changeSensorActivationStatus(sensor, true);

        verify(securityRepository).setAlarmStatus(AlarmStatus.PENDING_ALARM);
    }

    @Test
    void testAlarmTriggeredWhenSecondSensorActivated() {
        Sensor sensor1 = new Sensor("door", SensorType.DOOR);
        Sensor sensor2 = new Sensor("window", SensorType.WINDOW);

        sensors.add(sensor1);
        sensors.add(sensor2);

        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);

        securityService.changeSensorActivationStatus(sensor1, true);
        securityService.changeSensorActivationStatus(sensor2, true);

        verify(securityRepository).setAlarmStatus(AlarmStatus.ALARM);
    }

    @Test
    void testPendingAlarmResetsToNoAlarmWhenAllSensorsInactive() {
        Sensor sensor = new Sensor("door", SensorType.DOOR);

        sensors.add(sensor);

        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);

        securityService.changeSensorActivationStatus(sensor, true);
        securityService.changeSensorActivationStatus(sensor, false);

        verify(securityRepository).setAlarmStatus(AlarmStatus.NO_ALARM);
    }

    @Test
    void testAlarmDoesNotChangeWhenAlreadyAlarm() {
        Sensor sensor1 = new Sensor("door", SensorType.DOOR);
        Sensor sensor2 = new Sensor("window", SensorType.WINDOW);

        sensors.add(sensor1);
        sensors.add(sensor2);

        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);

        securityService.changeSensorActivationStatus(sensor1, true);
        securityService.changeSensorActivationStatus(sensor2, true);

        securityService.changeSensorActivationStatus(sensor1, false);

        verify(securityRepository, never()).setAlarmStatus(AlarmStatus.NO_ALARM);
    }

    @Test
    void testDisarmingResetsAlarm() {
        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);

        securityService.setArmingStatus(ArmingStatus.DISARMED);

        verify(securityRepository).setAlarmStatus(AlarmStatus.NO_ALARM);
    }

    @Test
    void testSensorsResetWhenSystemArmed() {
        Sensor sensor = new Sensor("door", SensorType.DOOR);
        sensor.setActive(true);

        sensors.add(sensor);

        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);

        assertFalse(sensor.getActive());
    }

    @Test
    void testCatDetectionTriggersAlarm() {
        when(imageService.imageContainsCat(any(), anyFloat())).thenReturn(true);

        securityService.setArmingStatus(ArmingStatus.ARMED_HOME);

        securityService.processImage(null);

        verify(securityRepository).setAlarmStatus(AlarmStatus.ALARM);
    }

    @Test
    void testNoCatResetsAlarm() {
        when(imageService.imageContainsCat(any(), anyFloat())).thenReturn(false);

        securityService.processImage(null);

        verify(securityRepository).setAlarmStatus(AlarmStatus.NO_ALARM);
    }
}