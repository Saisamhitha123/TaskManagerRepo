package com.taskmanager.interfaces.http;


import com.taskmanager.domain.Attachment;
import com.taskmanager.domain.Comment;
import com.taskmanager.domain.Task;
import com.taskmanager.domain.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class TaskManagerController {

    @Autowired
    TaskService taskService;

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    // 2. Modify Task
    @PutMapping("/{taskId}")
    public Task updateTask(@PathVariable Long taskId,
                           @RequestBody Task updatedTask) {

        return taskService.updateTask(taskId, updatedTask);
    }

    // 3. Add Comment
    @PostMapping("/{taskId}/comments")
    public Comment addComment(@PathVariable Long taskId,
                              @RequestBody Comment comment) {

        return taskService.addComment(taskId, comment);
    }

    // 4. Update Comment
    @PutMapping("/{taskId}/comments/{commentId}")
    public Comment updateComment(@PathVariable Long taskId,
                                 @PathVariable Long commentId,
                                 @RequestBody Comment updatedComment) {

        return taskService.updateComment(commentId, updatedComment);
    }

    // 5. Add Attachment
    @PostMapping("/{taskId}/comments/{commentId}/attachments")
    public Attachment addAttachment(@PathVariable Long taskId,
                                    @PathVariable Long commentId,
                                    @RequestBody Attachment attachment) {

        return taskService.addAttachment(commentId, attachment);
    }
}
