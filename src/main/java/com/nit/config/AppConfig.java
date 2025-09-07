package com.nit.config;


import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nit.listener.JobmonitoringListener;
import com.nit.processor.BookItemProcessor;
import com.nit.reader.BookItemReader;
import com.nit.writter.BookItemWritter;

@Configuration
@EnableBatchProcessing
public class AppConfig {

    @Autowired
    private JobBuilderFactory jbFactory;

    @Autowired
    private StepBuilderFactory sbFactory;

    @Autowired
    private JobmonitoringListener listener;

    @Autowired
    private BookItemReader reader;

    @Autowired
    private BookItemProcessor processor;

    @Autowired
    private BookItemWritter writer;

    @Bean(name = "step1")
    public Step createStep1() {
        System.out.println("AppConfig.createStep1()");
    	return sbFactory.get("step1")
            .<String, String>chunk(3)
            .reader(reader)
            .processor(processor)
            .writer(writer)
            .build();
    }

    @Bean(name="job1")
    public Job createJob1() {
    	return jbFactory.get("job1")
    			.incrementer(new RunIdIncrementer())
    			.listener(listener)
    			.start(createStep1())
    			.build();
    			
        
    }
}