package com.chatapp;

import jakarta.transaction.Transactional;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

@Transactional
@SpringBootTest
@Sql("/testData.sql")
public abstract class AbstractIntegrationTest {

}
