package com.techlearninghub.twentyonepoints;

import com.techlearninghub.twentyonepoints.config.AsyncSyncConfiguration;
import com.techlearninghub.twentyonepoints.config.EmbeddedSQL;
import com.techlearninghub.twentyonepoints.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(classes = { Application.class, JacksonConfiguration.class, AsyncSyncConfiguration.class })
@EmbeddedSQL
public @interface IntegrationTest {
}
