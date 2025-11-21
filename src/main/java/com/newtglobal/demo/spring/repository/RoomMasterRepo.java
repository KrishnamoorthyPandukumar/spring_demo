package com.newtglobal.demo.spring.repository;


import com.newtglobal.demo.spring.entity.RoomsMasterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomMasterRepo extends JpaRepository<RoomsMasterEntity,Long> {
    Optional<RoomsMasterEntity> findByRoomId(String roomId);
}
