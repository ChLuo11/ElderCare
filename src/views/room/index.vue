<template>
  <div class="room-container">
    <div class="search-bar">
      <el-form :inline="true" :model="searchForm" class="demo-form-inline">
        <el-form-item label="房间类型">
          <el-select v-model="searchForm.roomType" placeholder="请选择房间类型" clearable>
            <el-option label="单人间" :value="1" />
            <el-option label="双人间" :value="2" />
            <el-option label="三人间" :value="3" />
            <el-option label="四人间" :value="4" />
          </el-select>
        </el-form-item>
        <el-form-item label="房间状态">
          <el-select v-model="searchForm.status" placeholder="请选择房间状态" clearable>
            <el-option label="可用" :value="1" />
            <el-option label="维护中" :value="0" />
            <el-option label="已满" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item label="楼层">
          <el-input-number v-model="searchForm.floorNumber" :min="0" placeholder="请输入楼层" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="table-container">
      <el-table :data="roomList" border style="width: 100%">
        <el-table-column prop="roomNumber" label="房间号" width="120" />
        <el-table-column prop="floorNumber" label="楼层" width="80" />
        <el-table-column label="房间类型" width="120">
          <template #default="scope">
            {{ getRoomTypeName(scope.row.roomType) }}
          </template>
        </el-table-column>
        <el-table-column prop="maxCapacity" label="最大容量" width="100" />
        <el-table-column prop="currentOccupancy" label="当前入住" width="100" />
        <el-table-column label="状态" width="100">
          <template #default="scope">
            <el-tag :type="getRoomStatusType(scope.row.status)">
              {{ getRoomStatusName(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="monthlyPrice" label="月租费用" width="120">
          <template #default="scope">
            ¥{{ scope.row.monthlyPrice }}
          </template>
        </el-table-column>
        <el-table-column prop="facilities" label="设施" show-overflow-tooltip />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="scope">
            <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-container">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getRoomList } from '@/api/room'
import { ElMessage, ElMessageBox } from 'element-plus'

const searchForm = ref({
  roomType: '',
  status: '',
  floorNumber: null
})

const roomList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const getRoomTypeName = (type) => {
  const types = {
    1: '单人间',
    2: '双人间',
    3: '三人间',
    4: '四人间'
  }
  return types[type] || '未知'
}

const getRoomStatusName = (status) => {
  const statuses = {
    0: '维护中',
    1: '可用',
    2: '已满'
  }
  return statuses[status] || '未知'
}

const getRoomStatusType = (status) => {
  const types = {
    0: 'warning',
    1: 'success',
    2: 'info'
  }
  return types[status] || ''
}

const fetchRoomList = async () => {
  try {
    const params = {
      pageNum: currentPage.value,
      pageSize: pageSize.value,
      ...searchForm.value
    }
    const response = await getRoomList(params)
    roomList.value = response.data.list
    total.value = response.data.total
  } catch (error) {
    console.error('请求错误:', error)
    ElMessage.error('获取房间列表失败')
  }
}

const handleSearch = () => {
  currentPage.value = 1
  fetchRoomList()
}

const resetSearch = () => {
  searchForm.value = {
    roomType: '',
    status: '',
    floorNumber: null
  }
  handleSearch()
}

const handleSizeChange = (val) => {
  pageSize.value = val
  fetchRoomList()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  fetchRoomList()
}

const handleEdit = (row) => {
  console.log('编辑房间:', row)
  // TODO: 实现编辑功能
}

const handleDelete = (row) => {
  ElMessageBox.confirm(
    `确定要删除房间 ${row.roomNumber} 吗？`,
    '警告',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    // TODO: 实现删除功能
    ElMessage.success('删除成功')
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}

onMounted(() => {
  fetchRoomList()
})
</script>

<style scoped>
.room-container {
  padding: 20px;
}

.search-bar {
  margin-bottom: 20px;
  background-color: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.table-container {
  background-color: #fff;
  padding: 20px;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style> 