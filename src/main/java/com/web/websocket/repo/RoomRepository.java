package com.web.websocket.repo;

import com.web.websocket.entity.Room;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;

public interface RoomRepository extends MongoRepository<Room, String> {

    public Room findByRoomId(String roomId);
}
