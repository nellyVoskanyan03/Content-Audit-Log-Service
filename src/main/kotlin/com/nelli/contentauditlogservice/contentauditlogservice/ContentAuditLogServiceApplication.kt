package com.nelli.contentauditlogservice.contentauditlogservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration
import org.springframework.boot.runApplication

@SpringBootApplication
class ContentAuditLogServiceApplication

fun main(args: Array<String>) {
    runApplication<ContentAuditLogServiceApplication>(*args)
}
