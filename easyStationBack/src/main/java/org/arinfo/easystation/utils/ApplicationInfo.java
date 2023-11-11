package org.arinfo.easystation.utils;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import net.minidev.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@Validated
@Getter
@Setter
@RequestMapping("app")
public class ApplicationInfo {
    @Value("${easy_station.name}")
    private String applicationName;
    @Value("${easy_station.build.version}")
    private String buildVersion;
    @Value("${easy_station.build.version}")
    private String buildTimeStamp;
    @Value("${easy_station.description}")
    private String appDescription;

    @GetMapping("/info")
    @ResponseBody
    public JSONObject getInfo()
    {
        JSONObject jo=new JSONObject();
        jo.put("application_name",applicationName);
        jo.put("buildVersion",buildVersion);
        jo.put("buildTimeStamp",buildTimeStamp);
        jo.put("appDescription",appDescription);
        return jo;
    }
}
