package com.jsp.allocationService.service;
import com.jsp.allocationService.Entity.AllocationEntity;
import com.jsp.allocationService.repository.AllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class AllocationServiceImpl implements AllocationService{
    @Autowired
    private AllocationRepository allocationRepository;

    @Override
    public void processAllocation(List<Map<String, Object>> allocationList)
    {
//        List<AllocationEntity> entityList = new ArrayList<>();
//        for(Map<String,Object> allocation :allocationList)
//        {
//            Integer frequency = (Integer) allocation.get("frequency");
//            Double grantNumber = (Double) allocation.get("grantNumber");
//            Double allocationNumber = grantNumber /frequency;
//            for(int i =0; i<frequency; i++)
//            {
//                AllocationEntity entity = new AllocationEntity();
//                entity.setStatus("Pending");
//            }
//        }
//        allocationRepository.saveAll(entityList);

        List<AllocationEntity> allocationEntityList = allocationList.stream()
                        .flatMap(map->{
                    Integer frequency = map.get("frequency")!=null ?
                            (Integer) map.get("frequency") : 5;
                    return IntStream.range(0,frequency)
                            .mapToObj(i->{
                                AllocationEntity entity = new AllocationEntity();
                                entity.setStatus("Pending");
                                entity.setCreatedDate(new Date());
                                return entity;
                            });
                }).collect(Collectors.toList());

    }
}
