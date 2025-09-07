package com.nit.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class BookItemProcessor implements ItemProcessor<String, String> {
	
	@Override
	public String process(String item) throws Exception {
		System.out.println("BookItemProcessor.process()");
		switch(item) {
		case"HFJ" :
			return item+"--KS" ;
			
		case"TIJ" :
			return item+"--BE" ;
			
		case"BBJ" :
			return item+"--RNR" ;
			
		case"EJ" :
			return item+"--JB" ;
			
		case"CRJ" :
			return item+"--HS & PN" ;
			
			default:
				return null;
		}
	}

}
