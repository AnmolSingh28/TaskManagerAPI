package com.example.demo.controller;

import com.example.demo.dto.PageResponse;
import com.example.demo.dto.TaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.exception.ConflictException;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Task;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks") //API VERSIONING 
public class TaskController {

    private  final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    //get
    //we used status codes so we used response
    // entity and we used httpStatus
  @GetMapping
  //PAGINATION:- 1) SEND DATA OR FETCH DATA WHEN ITS TOO MUCH SO U FETCH ONLY A LITTLE LIKE 20 SO U KEEP THAT 20 DATA IN ONE PAGE AND U FETCH PAGE BY PAGE
  // 2) IF THERES A LIST USED ANYWHERE U CAN PAGINATE IT SOMETHING WHICH RETURNS A LOT OF DATA AND NOT SINGLE DATA , THERE PAGINATION CAN BE USED
  // 3) IT WORKS ONLY ON GET REQS AND NOT ON GET/TASKS/{ID} OR POST/PUT/DELETE
  // 4) WE USING OFFSET BASED PAGINATION THERES ANOTHER KIND KNOWN AS CURSOR BASED WHICH IS UED IN INSTA AND X LIKE U SCROLL AND NEW DATA COMES AFTER THE LATEST POINT OF YOUR DATA VIEWING
  // 5) WE CAN USE A CUSTOM DTO BASED PAGE INORDER TO AVOID EXPOSURE OF SPRING INTERNALS-->PageResponse
    public ResponseEntity<PageResponse<TaskResponse>> getAll(

            @PageableDefault(size=20,sort="id",direction = Sort.Direction.DESC)
            Pageable pageable
  ){

      Page<TaskResponse> tasks=service.getAllTasks(pageable);
        return  ResponseEntity.ok(PageResponse.from(tasks));
  }
  //create
    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest req){
        /*if(service.existsByTitle(req.title())){
            return new ConflictException("Task with title"+req.title()+"already exists");
        }*/
        TaskResponse savedTask=service.saveTask(req);
        return new ResponseEntity<>(savedTask,HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        service.deleteTask(id);
        return ResponseEntity.ok("Task Created Successfully");
    }
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id,@Valid @RequestBody TaskRequest req){
        TaskResponse response=service.updateTask(req, id);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }

    /*
    *  RESTFUL DESIGN OF APIS:-
    * ONLY NOUNS AND PLURAL
    *   URL:- /users correct      URL:-/getAllUseer:- Wrong
    *   URL:- /user  wrong
    *   URL:-/users/orders/25 :- find a user with an order 25
    *
    *   HTTP 1.2 VS HTTP 2.0
    *   1) 1.2:- HEAD OF LINE BLOCKING
    *       AT ONE TIME U CAN REQUEUST ONLY ONE RESOURCE AND NOT MORE THAN 1
    *  2) 2;- MULTIPLEXING HOTI H ,BINARY FORMAT HOTA H ,FAST HOTA H ,GRPC ME USE HOTA H ,
    *        FOR A CONNECTION U CAN REQUEST 10 TIMES AT SAME TIME SO NO WAITING
    *        PARALLEL EXECUTION
    *
    *   IDEMPOTENCY;-
    *    WHEN U DO THE SAME REQUEST AGAIN AND AGAIAN AND THERE IS NO EFFECT ON SERVER
    *   1) GET;- JUST FETCH THATS IT NOTHING HAPPENS
    *   2) PUT;- U JUST UPDATED SOMETHING AND ITS NOW EITHER IN FRONTEND OR IN DB
    *   3) DELETE:- AGAIN DELETING THE SAME THING WILL NOT HAVE ANY EFFECT
    *     NOT IDEMPOTENT;-
    *   4) CREATE:- POSTING CAN RESULT IN CREATING MORE THAN ONE COPIES AND NEW RECORDS SO ITS NOT IDEMPOTENT
    * */

}
