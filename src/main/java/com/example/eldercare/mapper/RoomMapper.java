package com.example.eldercare.mapper;

import com.example.eldercare.entity.Room;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RoomMapper {
    /**
     * 根据条件查询房间
     * @param floorNumber 楼层号
     * @param roomType 房间类型
     * @param status 状态
     * @param careLevel 护理等级
     * @param genderRestriction 性别限制
     * @return 房间列表
     */
    List<Room> selectByCondition(@Param("floorNumber") Integer floorNumber,
                               @Param("roomType") Integer roomType,
                               @Param("status") Integer status,
                               @Param("careLevel") Integer careLevel,
                               @Param("genderRestriction") Integer genderRestriction);
    
    /**
     * 根据ID查询房间
     * @param id 房间ID
     * @return 房间信息
     */
    Room selectById(Long id);
    
    /**
     * 检查房间号是否存在
     * @param roomNumber 房间号
     * @return 是否存在
     */
    boolean existsByRoomNumber(String roomNumber);
    
    /**
     * 插入房间
     * @param room 房间信息
     */
    void insert(Room room);
    
    /**
     * 更新房间
     * @param room 房间信息
     */
    void update(Room room);
    
    /**
     * 删除房间
     * @param id 房间ID
     */
    void delete(Long id);
    
    /**
     * 更新房间状态
     * @param id 房间ID
     * @param status 状态
     */
    void updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    /**
     * 更新房间当前入住人数
     * @param id 房间ID
     * @param currentOccupancy 当前入住人数
     */
    void updateCurrentOccupancy(@Param("id") Long id, @Param("currentOccupancy") Integer currentOccupancy);

    /**
     * 根据房间号查询房间信息
     * @param roomNumber 房间号
     * @return 房间信息
     */
    @Select("SELECT * FROM room WHERE room_number = #{roomNumber}")
    Room selectByRoomNumber(String roomNumber);
} 