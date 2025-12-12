package com.configinfo.configdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class BuildInfoRefreshController {
    /*// @Value("${build.id:123}")
    @Value("${build.id)")
    private String buildId;
    //@Value("${build.version:122.2.2}")
    @Value("${build.version}")
    private String buildVersion;
    //@Value("${build.name:default name}")
    @Value("${build.name}")
    private String buildName;

    @GetMapping("/build-info")
    public String getBuildInfo() {
        return "Build Id : " + buildId + " Version : " + buildVersion +
                "Name : " + buildName;
    }*/
    @Autowired
    public BuildInfo buildInfo;

    @GetMapping("/build-info-refresh")
    public String getBuildInfo() {
        return "Build Id : " + buildInfo.getId() + " Version : " + buildInfo.getVersion() +
                " Name : " + buildInfo.getName();
    }


}
