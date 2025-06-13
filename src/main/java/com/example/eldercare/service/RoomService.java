package com.example.eldercare.service;

import com.example.eldercare.entity.Room;
import com.github.pagehelper.PageInfo;
import java.util.List;

public interface RoomService {
    /**
     * 分配房间
     * @param careLevel 护理等级
     * @param gender 性别
     * @param roomType 房间类型
     * @return 分配的房间
     */
    Room assignRoom(Integer careLevel, Integer gender, Integer roomType);
    
    /**
     * 释放房间
     * @param roomId 房间ID
     */
    void releaseRoom(Long roomId);
    
    /**
     * 分页查询房间
     * @param floorNumber 楼层号
     * @param roomType 房间类型
     * @param status 状态
     * @param careLevel 护理等级
     * @param genderRestriction 性别限制
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    PageInfo<Room> getRooms(Integer floorNumber, Integer roomType, Integer status, 
                           Integer careLevel, Integer genderRestriction, 
                           Integer pageNum, Integer pageSize);
    
    /**
     * 根据ID获取房间
     * @param id 房间ID
     * @return 房间信息
     */
    Room getRoomById(Long id);
    
    /**
     * 根据房间号查询房间信息
     * @param roomNumber 房间号
     * @return 房间信息，如果不存在返回null
     */
    Room getByRoomNumber(String roomNumber);

    /**
     * 根据条件查询房间
     * @param floorNumber 楼层号
     * @param roomType 房间类型
     * @param status 状态
     * @param careLevel 护理等级
     * @param genderRestriction 性别限制
     * @return 房间列表
     */
    List<Room> selectByCondition(Integer floorNumber, Integer roomType, Integer status,
                               Integer careLevel, Integer genderRestriction);

    /**
     * 检查房间号是否存在
     * @param roomNumber 房间号
     * @return 是否存在
     */
    boolean existsByRoomNumber(String roomNumber);
    
    /**
     * 创建房间
     * @param room 房间信息
     */
    void createRoom(Room room);
    
    /**
     * 更新房间
     * @param room 房间信息
     */
    void updateRoom(Room room);
    
    /**
     * 删除房间
     * @param id 房间ID
     */
    void deleteRoom(Long id);

    /**
     * 更新房间入住人数
     * @param id 房间ID
     * @param occupancy 入住人数
     * @throws IllegalArgumentException 如果入住人数不合法
     */
    void updateRoomOccupancy(Long id, Integer occupancy);

    /**
     * 检查房间是否可入住
     * @param id 房间ID
     * @return 是否可入住
     */
    boolean checkRoomAvailability(Long id);

    /**
     * 更新房间状态
     * @param id 房间ID
     * @param status 房间状态(0-停用，1-启用)
     * @throws IllegalArgumentException 如果状态不合法或房间有入住老人
     */
    void updateRoomStatus(Long id, Integer status);
} 