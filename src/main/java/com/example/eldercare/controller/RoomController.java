package com.example.eldercare.controller;

import com.example.eldercare.dto.RoomCreateRequest;
import com.example.eldercare.entity.Room;
import com.example.eldercare.service.RoomService;
import com.example.eldercare.dto.Result;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.util.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/rooms")
@Tag(name = "房间管理", description = "房间相关的API")
public class RoomController {
    private static final Logger logger = LoggerFactory.getLogger(RoomController.class);
    @Autowired
    private RoomService roomService;

    @PostMapping
    @Operation(summary = "添加房间", description = "创建新的房间")
    public ResponseEntity<?> createRoom(@RequestBody RoomCreateRequest request) {
        try {
            Room room = new Room();
            room.setRoomNumber(request.getRoomNumber());
            room.setFloorNumber(request.getFloorNumber());
            room.setRoomType(request.getRoomType());
            room.setMaxCapacity(request.getMaxCapacity());
            room.setCurrentOccupancy(0);
            room.setGenderRestriction(request.getGenderRestriction());
            room.setCareLevel(request.getCareLevel());
            room.setMonthlyPrice(request.getMonthlyPrice());
            room.setFacilities(request.getFacilities());
            room.setStatus(1); // 1 for available

            roomService.createRoom(room);
            return ResponseEntity.ok(room);
        } catch (IllegalArgumentException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "创建房间失败：" + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping
    public ResponseEntity<PageInfo<Room>> getRooms(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) Integer roomType,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Integer floorNumber,
            @RequestParam(required = false) Integer careLevel,
            @RequestParam(required = false) Integer genderRestriction) {
        PageInfo<Room> rooms = roomService.getRooms(
            floorNumber, roomType, status, careLevel, genderRestriction, pageNum, pageSize);
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoomById(@PathVariable Long id) {
        try {
            Room room = roomService.getRoomById(id);
            if (room == null) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "房间不存在");
                return ResponseEntity.status(404).body(errorResponse);
            }
            return ResponseEntity.ok(room);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "参数格式错误：房间ID必须是数字");
            return ResponseEntity.status(400).body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/assign")
    public ResponseEntity<Room> assignRoom(
            @RequestParam Integer careLevel,
            @RequestParam Integer gender,
            @RequestParam Integer roomType) {
        Room room = roomService.assignRoom(careLevel, gender, roomType);
        return ResponseEntity.ok(room);
    }

    @PostMapping("/{id}/release")
    public ResponseEntity<?> releaseRoom(@PathVariable Long id) {
        roomService.releaseRoom(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/number/{roomNumber}")
    @Operation(summary = "根据房间号查询房间", description = "根据房间号查询房间详细信息")
    public Result<Room> getByRoomNumber(@PathVariable String roomNumber) {
        if (!StringUtils.hasText(roomNumber)) {
            return Result.error("房间号不能为空");
        }
        Room room = roomService.getByRoomNumber(roomNumber);
        if (room == null) {
            return Result.error("房间不存在");
        }
        return Result.success(room);
    }

    @GetMapping("/floor/{floorNumber}")
    @Operation(summary = "获取楼层房间列表", description = "根据楼层号获取该楼层的所有房间列表")
    public Result<List<Room>> getRoomsByFloor(
            @Parameter(description = "楼层号", example = "3") @PathVariable Integer floorNumber) {
        try {
            logger.info("获取楼层房间列表，楼层号：{}", floorNumber);
            List<Room> rooms = roomService.selectByCondition(floorNumber, null, null, null, null);
            return Result.success(rooms, "获取成功");
        } catch (Exception e) {
            logger.error("获取楼层房间列表失败", e);
            return Result.error("获取楼层房间列表失败：" + e.getMessage());
        }
    }

    @GetMapping("/floors")
    @Operation(summary = "获取所有楼层", description = "获取系统中所有存在的楼层号列表")
    public Result<List<Integer>> getAllFloors() {
        try {
            logger.info("获取所有楼层信息");
            List<Room> allRooms = roomService.selectByCondition(null, null, null, null, null);
            List<Integer> floors = allRooms.stream()
                .map(Room::getFloorNumber)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
            return Result.success(floors, "获取成功");
        } catch (Exception e) {
            logger.error("获取楼层信息失败", e);
            return Result.error("获取楼层信息失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}/occupancy")
    @Operation(summary = "更新房间入住人数", description = "更新指定房间的当前入住人数")
    public Result<Void> updateRoomOccupancy(
            @Parameter(description = "房间ID") @PathVariable Long id,
            @Parameter(description = "入住人数") @RequestParam Integer occupancy) {
        try {
            logger.info("更新房间入住人数，房间ID：{}，入住人数：{}", id, occupancy);
            roomService.updateRoomOccupancy(id, occupancy);
            return Result.success(null, "更新成功");
        } catch (IllegalArgumentException e) {
            logger.error("更新房间入住人数失败：{}", e.getMessage());
            return Result.error(e.getMessage());
        } catch (Exception e) {
            logger.error("更新房间入住人数失败", e);
            return Result.error("更新房间入住人数失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}/check-availability")
    @Operation(summary = "检查房间是否可入住", description = "检查指定房间是否可以入住")
    public Result<Boolean> checkRoomAvailability(
            @Parameter(description = "房间ID") @PathVariable Long id) {
        try {
            logger.info("检查房间是否可入住，房间ID：{}", id);
            boolean isAvailable = roomService.checkRoomAvailability(id);
            return Result.success(isAvailable, isAvailable ? "房间可入住" : "房间不可入住");
        } catch (Exception e) {
            logger.error("检查房间是否可入住失败", e);
            return Result.error("检查房间是否可入住失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "更新房间状态", description = "更新指定房间的状态（启用/停用）")
    public Result<Void> updateRoomStatus(
            @Parameter(description = "房间ID") @PathVariable Long id,
            @Parameter(description = "房间状态(0-停用，1-启用)") @RequestParam Integer status) {
        try {
            logger.info("更新房间状态，房间ID：{}，状态：{}", id, status);
            roomService.updateRoomStatus(id, status);
            return Result.success(null, "更新成功");
        } catch (IllegalArgumentException e) {
            logger.error("更新房间状态失败：{}", e.getMessage());
            return Result.error(e.getMessage());
        } catch (Exception e) {
            logger.error("更新房间状态失败", e);
            return Result.error("更新房间状态失败：" + e.getMessage());
        }
    }
} 