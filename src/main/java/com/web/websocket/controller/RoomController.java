package com.web.websocket.controller;

import com.web.websocket.entity.Message;
import com.web.websocket.entity.Room;
import com.web.websocket.repo.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/room")
public class RoomController {

    @Autowired
    private RoomRepository roomRepository;
    @PostMapping("/create")
    public ResponseEntity<?> createRoom(@RequestBody String roomId) {
        if (roomRepository.findByRoomId(roomId) != null) {

            return ResponseEntity.status(HttpStatus.CONFLICT).body("room already exists");
        }

        Room room = new Room();
        room.setRoomId(roomId);
        Room saveRoom = roomRepository.save(room);
        return ResponseEntity.ok(saveRoom);
    }

    @GetMapping("/get/{roomId}")
    public ResponseEntity<?> getRoom(@PathVariable String roomId) {
        Room room = roomRepository.findByRoomId(roomId);
        if (room == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("room not found");
        }
        return ResponseEntity.ok(room);
    }

    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(
            @PathVariable String roomId,
            @RequestParam(value = "page", defaultValue = "0", required = false) int page,
            @RequestParam(value = "size", defaultValue = "20", required = false) int size
    ) {
        Room room = roomRepository.findByRoomId(roomId);
        if (room == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        List<Message> messages = room.getMessages() == null ? Collections.emptyList() : room.getMessages();
        int start = Math.max(0, messages.size() - (page +1) * size);
        int end = Math.min(messages.size(), start + size);
        List<Message> paginantedMessages =  messages.subList(start, end);
        return ResponseEntity.ok(paginantedMessages);


    }
}
