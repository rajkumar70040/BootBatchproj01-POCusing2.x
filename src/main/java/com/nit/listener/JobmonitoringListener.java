package com.nit.listener;

import java.util.Date;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class JobmonitoringListener implements JobExecutionListener {
	private long start,end;
	
	@Override
	public void beforeJob(JobExecution jobExecution) {
		System.out.println("JobmonitoringListener.beforeJob()");
		start=System.currentTimeMillis();
		System.out.println("Job Started at::"+new Date());
		
	}
	@Override
	public void afterJob(JobExecution jobExecution) {
		System.out.println("JobmonitoringListener.afterJob()");
		end=System.currentTimeMillis();
		System.out.println("Job Endded at::"+new Date());
		System.out.println("Job Excution time::"+(end-start)+"ms");
		System.out.println("Job Execution status::"+jobExecution.getExitStatus());
	}

}
