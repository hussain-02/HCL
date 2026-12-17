package com.busreservation.tripservice.service.impl;

import com.busreservation.tripservice.dao.StopDao;
import com.busreservation.tripservice.dto.request.StopRequest;
import com.busreservation.tripservice.dto.response.StopResponse;
import com.busreservation.tripservice.mapper.StopMapper;
import com.busreservation.tripservice.model.Stop;
import com.busreservation.tripservice.service.StopService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class StopServiceImpl implements StopService {

    private final StopDao stopDao;
    private final StopMapper mapper;

    @Override
    public Stop createStop(StopRequest request) {
        log.info("StopServiceImpl :: createStop() :: Init :: Create stop Name : {}",request.getStopName());
        Stop stop = mapper.convert(request);
        Stop savedStop = stopDao.save(stop);
        log.info("StopServiceImpl :: createStop() :: Ends :: Create stop Name : {}",request.getStopName());
        return savedStop;
    }

    @Override
    public Stop getStopById(UUID stopId) {
        log.info("StopServiceImpl :: getStopById() :: Init :: Get stop by Id : {}",stopId);
        Stop stop = stopDao.getStopById(stopId)
                .orElseThrow(() -> new RuntimeException("No Stop  is Founded Stop Id : " + stopId));
        log.info("StopServiceImpl :: getStopById() :: Ends :: Get stop by Id : {}",stopId);
        return stop;
    }

    @Override
    public List<Stop> getAllStops() {
        log.info("StopServiceImpl :: getAllStops() :: Init :: Get all stops " );
        List<Stop> stops = stopDao.getAllResponse();
        log.info("StopServiceImpl :: getAllStops() :: Init :: Get all stops " );
        return stops;
    }

    @Override
    public StopResponse updateStop(UUID stopId, StopRequest request) {
        log.info("StopServiceImpl :: updateStop() :: Init :: update stop by Id : {}",stopId);
        Stop existingStop = stopDao.getStopById(stopId)
                .orElseThrow(() ->
                        new RuntimeException("Stop not found: " + stopId));

        existingStop = mapper.convert(stopId ,request);
        Stop updatedStop = stopDao.save(existingStop);

        log.info("StopServiceImpl :: updateStop() :: Ends :: update stop by Id : {}",stopId);
        return mapper.convert(updatedStop);
    }

    @Override
    public void deleteStop(UUID stopId) {
        log.info("StopServiceImpl :: deleteStop() :: Init :: delete stop by Id : {}",stopId);
        stopDao.delete(stopId);
        log.info("StopServiceImpl :: deleteStop() :: Init :: delete stop by Id : {}",stopId);

    }
}
