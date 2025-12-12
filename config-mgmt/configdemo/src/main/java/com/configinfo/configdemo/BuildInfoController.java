package com.configinfo.configdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BuildInfoController {
    /*   @Value("${build.id:123}") , @Value("${build.version:122.2.2}") , @Value("${build.name:default name}")
    these will be setting a default value for buildId,Version,Name.If we haven't specified a value or property
    in properties file for id then it will pick up the default id which has been specified here in java code
    and inject BuildInfo class in controller using Autowired annotation*/

    /*    If we are using @Configuration annotation in someother class to pick up values from properties file then we
        can remove or comment @Value annotation.In our case we have used BuildInfo class so commented out the @value fields
         allowing configuration class to pick up the values from the properties file */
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

    @GetMapping("/build-info")
    public String getBuildInfo() {
        return "Build Id : " + buildInfo.getId() + " Version : " + buildInfo.getVersion() +
                " Name : " + buildInfo.getName();
    }


}
