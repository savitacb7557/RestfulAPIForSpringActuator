package com.tcs.boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.net.ssl.SSLEngineResult.Status;

@RestController
@RequestMapping("/loan/api/v1.0")
public class LoanController {

    private final RestfulApiApplication restfulApiApplication;


    @Autowired
    LoanService service;

    LoanController(RestfulApiApplication restfulApiApplication) {
        this.restfulApiApplication = restfulApiApplication;
    }

    /*
    @PostMapping("/create")    //http://localhost:/loan/api/v1.0/create
     public ResponseEntity<Loan> loanApplication(@RequestBody Loan loan){

        //return service.addLone(l);
    	Loan newLoan = service.addLone(loan);
    	//return new ResponseEntity<Loan>(newLoan,HttpStatus.OK);
    	HttpHeaders headers = new HttpHeaders();
    	headers.add("xx-created-by", "savita");
    	headers.add("content-type", "application/json");
    	
    	return new ResponseEntity<Loan>(newLoan,headers,HttpStatus.OK);
    }*/
    

    @PostMapping("/create")    //http://localhost:/loan/api/v1.0/create
     public ResponseEntity<Loan> loanApplication(@RequestBody Loan loan){

        //return service.addLone(l);
    	Loan newLoan = service.addLone(loan);
    	//return new ResponseEntity<Loan>(newLoan,HttpStatus.OK);
    	HttpHeaders headers = new HttpHeaders();
    	headers.add("xx-created-by", "savita");
    	headers.add("content-type", "application/json");
    	
    	//return new ResponseEntity<Loan>(newLoan,headers,HttpStatus.OK);
    	return ResponseEntity.ok(null);
    }


    /// //http://localhost:45587/loan/api/v1.0/fetch/1

    
    /*
    @GetMapping("/fetch/{lId}")
    public Loan getLoan(@PathVariable Long lId) {
        return service.getLoan(lId);
    }*/
    
    /*
    @GetMapping("/fetch/{lId}")
    public ResponseEntity<Loan> getLoan(@PathVariable Long lId) {
        return new ResponseEntity<Loan>(HttpStatus.BAD_REQUEST);
    }*/
    
    /*
    @GetMapping("/fetch/{lId}")
    public BodyBuilder getLoan(@PathVariable Long lId) {
        //return new ResponseEntity<Loan>(HttpStatus.BAD_REQUEST);
    	return ResponseEntity.badRequest();
    }*/
    
    /*
    @GetMapping("/fetch/{lId}")
    public ResponseEntity<Loan> getLoan(@PathVariable Long lId) {
        //return new ResponseEntity<Loan>(HttpStatus.BAD_REQUEST);
    	return ResponseEntity.status(400).body(null);
    }*/
    
    @GetMapping("/fetch/{lid}")
    public ResponseEntity<Loan> getLoan(@PathVariable Long lid) {
        //return new ResponseEntity<Loan>(HttpStatus.BAD_REQUEST);
    	System.out.println("fron getID");
    	if(true) {
    	return new ResponseEntity<>(service.getLoan(lid),HttpStatus.OK);
    	}else {
    		throw new IllegalArgumentException("Invalid load id" +lid);
    	}
    }
    

    @GetMapping("/all")
    public List<Loan> getLoans() {
        return service.getLoans();
    }

//for updating completely
    @PutMapping("/modify")
    public Loan doUpdate(@RequestBody Loan l){
        return service.update(l);
    }

    @PutMapping("/modify2")
    public Loan doUpdate2(@RequestBody Loan l){
        return service.update2(l);
    }

    /*first way to perform delete operation
    @DeleteMapping("/remove/{lId}")
    public void  delete(@PathVariable Loan lId){
        service.remove(lId.getLoanId());*/
        
       
    //another way to perform delete operation
    @DeleteMapping("/remove/{lId}")
    public ResponseEntity<Void>  delete(@PathVariable Loan lId){
        service.remove(lId.getLoanId());
        return new ResponseEntity<>(HttpStatusCode.valueOf(204));
    }
    
    
	/*
	 * @ExceptionHandler(value = { IllegalArgumentException.class})
	 * 
	 * @ResponseStatus(HttpStatus.BAD_REQUEST) public
	 * ResponseEntity<Map<String,String>>handleHandler(IllegalArgumentException ex){
	 * Map<String,String> errorMap = new HashMap<>();
	 * errorMap.put("LoanId",ex.getMessage() ); return
	 * ResponseEntity.status(400).body(errorMap); }
	 */
    
}





