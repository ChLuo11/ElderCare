import request from '@/utils/request'

// 获取房间列表
export function getRoomList(params) {
  return request({
    url: '/rooms',
    method: 'get',
    params
  })
}

// 获取房间详情
export function getRoomDetail(id) {
  return request({
    url: `/rooms/${id}`,
    method: 'get'
  })
}

// 创建房间
export function createRoom(data) {
  return request({
    url: '/rooms',
    method: 'post',
    data
  })
}

// 更新房间
export function updateRoom(id, data) {
  return request({
    url: `/rooms/${id}`,
    method: 'put',
    data
  })
}

// 删除房间
export function deleteRoom(id) {
  return request({
    url: `/rooms/${id}`,
    method: 'delete'
  })
}

// 分配房间
export function assignRoom(params) {
  return request({
    url: '/rooms/assign',
    method: 'post',
    params
  })
}

// 释放房间
export function releaseRoom(id) {
  return request({
    url: `/rooms/${id}/release`,
    method: 'post'
  })
}

// 获取楼层房间列表
export function getRoomsByFloor(floorNumber) {
  return request({
    url: `/rooms/floor/${floorNumber}`,
    method: 'get'
  })
}

// 获取所有楼层
export function getAllFloors() {
  return request({
    url: '/rooms/floors',
    method: 'get'
  })
}

// 更新房间入住人数
export function updateRoomOccupancy(id, occupancy) {
  return request({
    url: `/rooms/${id}/occupancy`,
    method: 'put',
    params: { occupancy }
  })
}

// 检查房间是否可入住
export function checkRoomAvailability(id) {
  return request({
    url: `/rooms/${id}/check-availability`,
    method: 'get'
  })
}

// 更新房间状态
export function updateRoomStatus(id, status) {
  return request({
    url: `/rooms/${id}/status`,
    method: 'put',
    params: { status }
  })
} 