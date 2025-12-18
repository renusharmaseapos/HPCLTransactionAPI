package com.seapos.webapi.controller;

import com.seapos.webapi.models.DeviceInfo;
import com.seapos.webapi.services.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("webapi/v1/device")
public class DeviceController {

    @Autowired
    private DeviceService service;

    @PostMapping("/GetDeviceList")
    public List<DeviceInfo> GetDeviceList(long merchantCode) {

        return service.GetDeviceList(merchantCode);


    }
}
