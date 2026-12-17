package com.busreservation.tripservice.mapper;

import com.busreservation.tripservice.dto.request.StopRequest;
import com.busreservation.tripservice.dto.response.StopResponse;
import com.busreservation.tripservice.model.Stop;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class StopMapper {

    public Stop convert(StopRequest request) {

        Stop stop = new Stop();

        stop.setStopName(request.getStopName());
        stop.setCity(request.getCity());
        stop.setState(request.getState());

        stop.setLatitude(
                request.getLatitude() == null
                        ? null
                        : BigDecimal.valueOf(request.getLatitude())
        );

        stop.setLongitude(
                request.getLongitude() == null
                        ? null
                        : BigDecimal.valueOf(request.getLongitude())
        );

        return stop;
    }

    public Stop convert(UUID stopId , StopRequest  stop) {

        Stop updatestop = new Stop();
        updatestop.setStopId(stopId);
        updatestop.setCity(stop.getCity());
        updatestop.setLatitude(BigDecimal.valueOf(stop.getLatitude()));
        updatestop.setLongitude(BigDecimal.valueOf(stop.getLongitude()));
        updatestop.setState(stop.getState());
        updatestop.setStopName(stop.getStopName());
        return updatestop;
    }

    public StopResponse convert(Stop stop) {

        return new StopResponse(
                stop.getStopId(),
                stop.getStopName(),
                stop.getCity(),
                stop.getState(),
                stop.getLatitude() == null
                        ? null
                        : stop.getLatitude().doubleValue(),
                stop.getLongitude() == null
                        ? null
                        : stop.getLongitude().doubleValue()
        );
    }
}