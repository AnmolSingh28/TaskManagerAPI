package com.example.demo.service;

import com.example.demo.dto.TaskMapper;
import com.example.demo.dto.TaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.exception.ConflictException;
import com.example.demo.repository.TaskRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Task;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
//@RequiredArgsConstructor //repo ka already constructor bts banadega, no need of using autowired

public class TaskService {
    @Autowired
    private  TaskRepository repo; //instance of jparepo

    @Autowired
    private TaskMapper mapper;
    /*public TaskService(TaskRepository repo) {
        this.repo = repo; //permanent variable me convert
    }*/
    //constructor injection kyuki bahar se
    // service class me kuch inejct kr rhe h

    //create:-
    public TaskResponse createTask(TaskRequest request){
        //dto-->entity
        Task taskEntity=mapper.toEntity(request);
        //save in repo
        Task savedTask=repo.save(taskEntity);
        return mapper.toResponse(savedTask);
    }
   //get all:-
    //PICKED EVERY ENTITIES FROM DB AND MADE THEM INTO DTO AND SEND IT AS LIST
    public Page<TaskResponse> getAllTasks(Pageable pageable){
        return repo.findAll(pageable).map(mapper::toResponse);
  
    }
    //ek task aaya apan ne return kara repo se save use karke
   //save task:-
    public TaskResponse saveTask(TaskRequest task){
        if(repo.existsByTitle(task.title())){
            throw new ConflictException("Task with title"+task.title()+"already exists");
        }
        Task taskEntity=mapper.toEntity(task);
        Task savedTask=repo.save(taskEntity);
        return mapper.toResponse(savedTask);
    }
    //return type is Task so that hame badle
    // me task ka info mile jese id wagera
    //get by id
    public TaskResponse getTaskById(Long id){
        Task task=repo.findById(id).orElse(null);
        if(task==null) return null;
        return mapper.toResponse(task);
    }

    public TaskResponse updateTask(TaskRequest task,Long id){
        //old task db se nikalo
        Task existingTask=repo.findById(id).orElseThrow(()->new RuntimeException("Not found"));
        //Data update kro given data se(jo task me h jo user ne bheja h)
        existingTask.setTitle(task.title());
        existingTask.setDescription(task.description());
        //ab updated task woh hoga jo exisiting task+new changes and use db me save
        Task updatedTask=repo.save(existingTask);
        //return response dto
        return mapper.toResponse(updatedTask);

    }
    public void deleteTask(Long id){
        // repo.delete(task); real life me request aati h id se
        if(!repo.existsById(id)){
            throw new RuntimeException("Task not found");
        }
        repo.deleteById(id);

    }
    public boolean existsByTitle(String title){
        return repo.existsByTitle(title);
    }



}
