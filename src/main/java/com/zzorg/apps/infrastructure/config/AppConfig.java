package com.zzorg.apps.infrastructure.config;

import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AppConfig {
    private String appName;
    private String appVersion;
    private String dbDriver;
    private String dbUrl;
    private String dbUser;
    private String dbPassword;
    private boolean h2_console;
    private boolean flyway;

}
