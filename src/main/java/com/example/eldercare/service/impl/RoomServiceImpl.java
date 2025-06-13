package com.example.eldercare.service.impl;

import com.example.eldercare.entity.Room;
import com.example.eldercare.mapper.RoomMapper;
import com.example.eldercare.service.RoomService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {
    private static final Logger logger = LoggerFactory.getLogger(RoomServiceImpl.class);

    @Autowired
    private RoomMapper roomMapper;

    @Override
    @Transactional
    public void createRoom(Room room) {
        if (roomMapper.existsByRoomNumber(room.getRoomNumber())) {
            throw new IllegalArgumentException("房间号已存在");
        }
        room.setCreateTime(LocalDateTime.now());
        room.setUpdateTime(LocalDateTime.now());
        roomMapper.insert(room);
    }

    @Override
    public PageInfo<Room> getRooms(Integer floorNumber, Integer roomType, Integer status,
                                 Integer careLevel, Integer genderRestriction,
                                 Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Room> rooms = roomMapper.selectByCondition(floorNumber, roomType, status, careLevel, genderRestriction);
        return new PageInfo<>(rooms);
    }

    @Override
    public Room getRoomById(Long id) {
        return roomMapper.selectById(id);
    }

    @Override
    public boolean existsByRoomNumber(String roomNumber) {
        return roomMapper.existsByRoomNumber(roomNumber);
    }

    @Override
    @Transactional
    public void updateRoom(Room room) {
        Room existingRoom = roomMapper.selectById(room.getId());
        if (existingRoom == null) {
            throw new IllegalArgumentException("房间不存在");
        }
        room.setUpdateTime(LocalDateTime.now());
        roomMapper.update(room);
    }

    @Override
    @Transactional
    public void deleteRoom(Long id) {
        Room room = roomMapper.selectById(id);
        if (room == null) {
            throw new IllegalArgumentException("房间不存在");
        }
        roomMapper.delete(id);
    }

    @Override
    @Transactional
    public Room assignRoom(Integer careLevel, Integer gender, Integer roomType) {
        // 查找符合条件的可用房间
        List<Room> availableRooms = roomMapper.selectByCondition(null, roomType, 1, careLevel, gender);
        
        if (availableRooms.isEmpty()) {
            throw new RuntimeException("没有符合条件的可用房间");
        }
        
        // 选择入住人数最少的房间
        Room selectedRoom = availableRooms.stream()
            .min((r1, r2) -> r1.getCurrentOccupancy().compareTo(r2.getCurrentOccupancy()))
            .orElseThrow(() -> new RuntimeException("房间分配失败"));
        
        // 更新房间状态
        int newOccupancy = selectedRoom.getCurrentOccupancy() + 1;
        selectedRoom.setCurrentOccupancy(newOccupancy);
        
        if (newOccupancy >= selectedRoom.getMaxCapacity()) {
            selectedRoom.setStatus(2); // 已满
        }
        
        roomMapper.update(selectedRoom);
        return selectedRoom;
    }
    
    @Override
    @Transactional
    public void releaseRoom(Long roomId) {
        Room room = roomMapper.selectById(roomId);
        if (room == null) {
            throw new RuntimeException("房间不存在");
        }
        
        int newOccupancy = room.getCurrentOccupancy() - 1;
        if (newOccupancy < 0) {
            throw new RuntimeException("房间入住人数异常");
        }
        
        room.setCurrentOccupancy(newOccupancy);
        room.setStatus(1); // 设置为可用
        
        roomMapper.update(room);
    }

    @Override
    public Room getByRoomNumber(String roomNumber) {
        logger.info("查询房间信息，房间号：{}", roomNumber);
        Room room = roomMapper.selectByRoomNumber(roomNumber);
        if (room == null) {
            logger.warn("房间不存在，房间号：{}", roomNumber);
        }
        return room;
    }

    @Override
    public List<Room> selectByCondition(Integer floorNumber, Integer roomType, Integer status,
                                      Integer careLevel, Integer genderRestriction) {
        return roomMapper.selectByCondition(floorNumber, roomType, status, careLevel, genderRestriction);
    }

    @Override
    @Transactional
    public void updateRoomOccupancy(Long id, Integer occupancy) {
        Room room = roomMapper.selectById(id);
        if (room == null) {
            throw new IllegalArgumentException("房间不存在");
        }
        if (occupancy < 0) {
            throw new IllegalArgumentException("入住人数不能为负数");
        }
        if (occupancy > room.getMaxCapacity()) {
            throw new IllegalArgumentException("入住人数不能超过最大容量");
        }
        room.setCurrentOccupancy(occupancy);
        room.setUpdateTime(LocalDateTime.now());
        roomMapper.update(room);
    }

    @Override
    public boolean checkRoomAvailability(Long id) {
        Room room = roomMapper.selectById(id);
        if (room == null) {
            throw new IllegalArgumentException("房间不存在");
        }
        // 检查房间状态是否为启用
        if (room.getStatus() != 1) {
            return false;
        }
        // 检查当前入住人数是否小于最大容量
        return room.getCurrentOccupancy() < room.getMaxCapacity();
    }

    @Override
    @Transactional
    public void updateRoomStatus(Long id, Integer status) {
        if (status != 0 && status != 1) {
            throw new IllegalArgumentException("房间状态值不合法");
        }
        Room room = roomMapper.selectById(id);
        if (room == null) {
            throw new IllegalArgumentException("房间不存在");
        }
        // 如果要停用房间，检查是否有入住老人
        if (status == 0 && room.getCurrentOccupancy() > 0) {
            throw new IllegalArgumentException("房间有入住老人，不能停用");
        }
        room.setStatus(status);
        room.setUpdateTime(LocalDateTime.now());
        roomMapper.update(room);
    }
} 