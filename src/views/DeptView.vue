<script setup lang="ts">
import {onMounted, ref, reactive} from "vue";
import {type ComponentSize, ElMessage} from 'element-plus';
import {

  getDeptByInfo,
  addOrUpdateDept,
  deleteDept,
  checkDeptName,
  checkDeptRelation
} from "@/api/dept.ts";

// 定义数据类型
interface DeptItem {
  id: number;
  name: string;
  projectList?: {
    id: number;
    name: string;
    price: number;
  }[];
}

interface Project {
  id: number;
  name: string;
  price: number;
}

// 分页和查询参数
const currentPage = ref(1);
const pageSize = ref(10);
const size = ref<ComponentSize>('default');
const background = ref(false);
const disabled = ref(false);
const total = ref(0);

// 查询条件
const deptName = ref('');

// 数据列表
const deptData = ref<DeptItem[]>([]);
const projectList = ref<Project[]>([]);

// 对话框控制
const dialogVisibleDelete = ref(false);
const dialogAddDept = ref(false);

// 表单数据
const addDeptForm = ref<DeptItem>({
  id: 0,
  name: ''
});

// 操作类型
const optiontype = ref('add');
const currentData = ref<any>(null);

// 表单验证规则
const addDeptRules = reactive({
  name: [
    { required: true, message: '请输入科室名称', trigger: 'blur' },
    { min: 2, max: 20, message: '科室名称长度需在2-20位之间', trigger: 'blur' },
  ]
});

// 表单引用
// const addDeptFormRef = ref<InstanceType<typeof ElForm>>();

// 科室名称查重验证
// async function validateDeptName(rule: any, value: string, callback: any) {
//   if (!value) {
//     callback();
//     return;
//   }
//   try {
//     const res: any = await checkDeptName({
//       id: addDeptForm.value.id,
//       name: value
//     });
//     if (res.code === 200) {
//       if (res.data) {
//         callback(new Error('科室名称已存在'));
//       } else {
//         callback();
//       }
//     } else {
//       ElMessage.error(res.message);
//       callback(new Error('验证失败'));
//     }
//   } catch (e) {
//     console.log(e);
//     callback(new Error('验证失败'));
//   }
// }

// 获取科室列表
async function getDeptList() {
  try {
    const res: any = await getDeptByInfo({
      currentPage: currentPage.value,
      pageSize: pageSize.value,
      name: deptName.value
    });
    if (res.code == 200) {
      // 处理后端返回的数据，确保projectList字段存在
      deptData.value = res.data.list.map((dept: any) => ({
        ...dept,
        projectList: dept.projectList || []
      }));
      total.value = res.data.total;
    } else {
      ElMessage.error(res.message);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('获取科室列表失败');
    // 模拟数据（仅在API调用失败时使用）
    deptData.value = [
      { 
        id: 1, 
        name: '内科',
        projectList: [
          { id: 1, name: '常规检查', price: 50 },
          { id: 2, name: '血常规', price: 80 }
        ] 
      },
      { 
        id: 2, 
        name: '外科',
        projectList: [
          { id: 3, name: '外科检查', price: 60 }
        ] 
      },
      { 
        id: 3, 
        name: '儿科',
        projectList: [] 
      },
      { 
        id: 4, 
        name: '妇产科',
        projectList: [
          { id: 4, name: '妇科检查', price: 100 },
          { id: 5, name: 'B超检查', price: 150 }
        ] 
      }
    ];
    total.value = 4;
  }
}

// 重置查询条件
async function loadData() {
  try {
    deptName.value = '';
    currentPage.value = 1;
    getDeptList();
  } catch (e) {
    console.log(e);
    ElMessage.error('重置失败');
  }
}

// 分页相关方法
function handleSizeChange(val: number) {
  pageSize.value = val;
  getDeptList();
}

function handleCurrentChange(val: number) {
  currentPage.value = val;
  getDeptList();
}

// 打开删除对话框
function openDeleteDialog(row: any) {
  currentData.value = row;
  dialogVisibleDelete.value = true;
}

// 删除科室
async function deleteDeptById() {
  try {
    // 检查科室是否有关联数据
    // const relationRes: any = await checkDeptRelation(currentData.value.id);
    // if (relationRes.code ==200) {
    //   if (relationRes.data.hasDoctor || relationRes.data.hasProject) {
    //     let message = '该科室下';
    //     if (relationRes.data.hasDoctor) message += '有医生';
    //     if (relationRes.data.hasDoctor && relationRes.data.hasProject) message += '和';
    //     if (relationRes.data.hasProject) message += '项目';
    //     message += '，无法删除';
    //     ElMessage.warning(message);
    //     return;
    //   }
    // } else {
    //   ElMessage.error(relationRes.message);
    //   return;
    // }
    
    // 调用后端API删除科室
    const res: any = await deleteDept(currentData.value.id);
    if (res.code == 200) {
      ElMessage.success('删除成功');
      getDeptList();
    } else {
      ElMessage.error(res.massage);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('删除失败');
  } finally {
    dialogVisibleDelete.value = false;
    currentData.value = null;
  }
}

// 打开添加科室对话框
function openAddDeptDialog() {
  optiontype.value = 'add';
  // 重置表单
  addDeptForm.value = {
    id: 0,
    name: ''
  };
  dialogAddDept.value = true;
}

// 打开修改科室对话框
function openUpdateDeptDialog(row: any) {
  optiontype.value = 'update';
  addDeptForm.value = { ...row };
  dialogAddDept.value = true;
}

// 添加/修改科室
async function addOrUpdateDeptHandler() {
  try {
    // 表单验证

    
    // 调用后端API添加/修改科室
    const res: any = await addOrUpdateDept({
      id: addDeptForm.value.id,
      name: addDeptForm.value.name
    });
    if (res.code == 200) {
      ElMessage.success(addDeptForm.value.id ? '修改成功' : '添加成功');
      dialogAddDept.value = false;
      getDeptList();
    } else {
      ElMessage.error(res.message);
    }
  } catch (e: any) {
    if (e.message != 'Validation failed') {
      console.log(e);
      ElMessage.error(addDeptForm.value.id ? '修改失败' : '添加失败');
    }
  }
}



// 初始化数据
onMounted(() => {
  getDeptList();
});
</script>

<template>
<div class="dept-management">
  <h2>科室管理</h2>
  
  <!-- 条件查询 -->
  <el-form>
    <el-row>
      <el-col :span="6">
        <el-form-item label="科室名称">
          <el-input v-model="deptName" style="width: 240px;" placeholder="请输入科室名称进行模糊搜索"></el-input>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item>
          <el-button type="primary" @click="getDeptList">查询</el-button>
          <el-button type="default" @click="loadData">重置</el-button>
          <el-button type="success" @click="openAddDeptDialog">添加科室</el-button>
        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
  
  <!-- 数据展示 -->
  <el-table :data="deptData" stripe style="width: 100%">
    <el-table-column prop="id" label="ID" width="75" />
    <el-table-column prop="name" label="科室名称" width="150" />
    <!-- 展开行：展示科室拥有的项目 -->
    <el-table-column type="expand" width="200">
      <template #default="scope">
        <div v-if="scope.row.projectList && scope.row.projectList.length > 0">
          <h4 style="margin-bottom: 10px;">{{ scope.row.name }} 科室的项目列表：</h4>
          <el-tag
            v-for="project in scope.row.projectList"
            :key="project.id"
            style="margin-right: 10px; margin-bottom: 10px;"
            size="large"
          >
            {{ project.name }} - {{ project.price }}元
          </el-tag>
        </div>
        <div v-else-if="scope.row.projectList && scope.row.projectList.length == 0">
          <p>该科室下没有项目</p>
        </div>
        <div v-else>
          <p>该科室下没有项目</p>
        </div>
      </template>
    </el-table-column>
    <!-- 操作按钮 -->
    <el-table-column label="操作">
      <template v-slot="scope">
        <el-button link type="primary" size="small" @click="openUpdateDeptDialog(scope.row)">修改</el-button>
        <el-button link type="primary" size="small" @click="openDeleteDialog(scope.row)">删除</el-button>
      </template>
    </el-table-column>
  </el-table>
  
  <!-- 分页 -->
  <div class="demo-pagination-block">
    <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[10, 20, 30, 40]"
        :size="size"
        :disabled="disabled"
        :background="background"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
    />
  </div>
  
  <!-- 删除科室对话框 -->
  <el-dialog
      v-model="dialogVisibleDelete"
      title="删除科室"
      width="500"
  >
    <div class="dialog-content">
      <p>确定要删除 <span class="text-primary">{{ currentData?.name }}</span> 吗？</p>
      <p class="text-gray">删除后将不可见</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibleDelete=false">取消</el-button>
        <el-button type="primary" @click="deleteDeptById">确认</el-button>
      </div>
    </template>
  </el-dialog>
  
  <!-- 新增/修改科室对话框 -->
  <el-dialog v-model="dialogAddDept" :title="optiontype=='add'?'新增科室':'修改科室'" width="600">
    <el-form :model="addDeptForm" :rules="addDeptRules" ref="addDeptFormRef">
      <el-form-item label="科室名称" prop="name" label-width="120px">
        <el-input v-model="addDeptForm.name" autocomplete="off" placeholder="请输入科室名称" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogAddDept=false">取消</el-button>
        <el-button type="primary" @click="addOrUpdateDeptHandler">确认</el-button>
      </div>
    </template>
  </el-dialog>
</div>
</template>

<style scoped>
.dept-management {
  padding: 20px;
}

h2 {
  margin-bottom: 20px;
  color: #333;
}

.demo-pagination-block {
  margin-top: 20px;
  text-align: right;
}

.dialog-footer {
  text-align: right;
}

.dialog-content {
  line-height: 1.8;
  margin-bottom: 10px;
}

.text-primary {
  color: #409eff;
  font-weight: 500;
}

.text-gray {
  color: #909399;
  font-size: 14px;
  margin-top: 8px;
}
</style>