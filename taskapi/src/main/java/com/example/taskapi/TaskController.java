package com.example.taskapi;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository, com.example.taskapi.TaskRepository taskRepository1) {

        this.taskRepository = taskRepository1;
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskRepository.findById(id)
                .map(task -> ResponseEntity.accepted().body(task))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Task createTask(@RequestBody Task task){
        return taskRepository.save(task);
    }

    @PutMapping
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task taskdetail) {
        return taskRepository.findById(id).map(task -> {
            task.setTitle(taskdetail.getTitle());
            task.setDescription(taskdetail.getDescription());
            task.setCompleted(taskdetail.isCompleted());
            Task updatedTask = taskRepository.save(task);
            return ResponseEntity.ok(updatedTask);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id){
        return taskRepository.findById(id)
                .map(task -> {taskRepository.delete(task);
                return ResponseEntity.ok().build();})
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/titles")
    public ResponseEntity<String> getTitles(){
        List<Task> allTasks = taskRepository.findAll();
       /* List<String> titles = allTasks.stream()
                .map(Task::getTitle)
                .collect(Collectors.toList());
        List<String> newList = new ArrayList<>();
        for (String s: titles
             ) {
           s =  "Title : " + s.toUpperCase();
           newList.add(s);

        }

        List<String> updatedlist = titles.stream().map(title -> "Title :: " +title.toUpperCase()).collect(Collectors.toList());
*/
        Optional<Task> completedTask = allTasks.stream().filter(task -> !task.isCompleted()).findAny();

        if(completedTask.isPresent()) {

            return ResponseEntity.ok().body("its present");
        } else {

            return ResponseEntity.ok().body("its not present");
        }

    }




}


