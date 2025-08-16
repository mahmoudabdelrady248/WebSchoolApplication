package com.eazybytes.eazyschool.controller;

import com.eazybytes.eazyschool.model.Holiday;
import com.eazybytes.eazyschool.service.HolidaysService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Controller
public class HolidaysController {

    private final HolidaysService holidaysService;
    @Autowired
    public HolidaysController(HolidaysService holidaysService){
        this.holidaysService = holidaysService;
    }

    @GetMapping("/holidays/{display}")
    public ModelAndView displayHolidaysPage(@PathVariable String display, ModelAndView modelAndView){
        modelAndView.setViewName("holidays");
        modelAndView.addObject("display", display);
        Holiday.Type[] types = Holiday.Type.values();
        Iterable<Holiday> holidays = this.holidaysService.findAllHolidays();
        List<Holiday> holidayList = StreamSupport.stream(holidays.spliterator(), false).collect(Collectors.toList());
        for(Holiday.Type type : types)
            modelAndView.addObject(type.toString(),
                    holidayList.stream()
                            .filter(holiday -> holiday.getType().equals(type))
                            .collect(Collectors.toList())
                    );

        return modelAndView;
    }
}
