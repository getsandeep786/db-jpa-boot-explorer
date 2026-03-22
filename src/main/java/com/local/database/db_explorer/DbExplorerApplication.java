package com.local.database.db_explorer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;


@SpringBootApplication
public class DbExplorerApplication {

    private static final Logger LOGGER = LogManager.getLogger(DbExplorerApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(DbExplorerApplication.class, args);
        LOGGER.info("DbExplorerApplication Started...");
    }

}
