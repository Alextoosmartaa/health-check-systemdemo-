<script setup lang="ts">
import {onMounted, ref, reactive} from "vue";
import {type ComponentSize, ElForm, ElMessage} from 'element-plus';
import {findAllDept} from "@/api/dept.ts";
// 导入管理员相关的API
import {getAdminList, updateAdminStatus, resetAdminPwd, deleteAdmin, addOrUpdateAdmin, getRoleList} from "@/api/admin.ts";

// 定义数据类型
interface DeptItem {
  id: number;
  name: string;
}

interface RoleItem {
  id: number;
  rname: string;
}

interface Admin {
  id: number;
  account: string;
  pwd: string;
  role_id: number;
  name: string;
  dept_id: number;
  status: number;
}

// 分页和查询参数
const currentPage = ref(1);
const pageSize = ref(10);
const size = ref<ComponentSize>('default');
const background = ref(false);
const disabled = ref(false);
const total = ref(0);

// 查询条件
const account = ref('');
const name = ref('');
const deptId = ref('');
const roleId = ref('');
const status = ref('');

// 数据列表
const adminData = ref<Admin[]>([]);
const deptList = ref<DeptItem[]>([]);
const roleList = ref<RoleItem[]>([]);

// 对话框控制
const dialogVisibleResetPwd = ref(false);
const dialogVisibleDelete = ref(false);
const dialogAddAdmin = ref(false);
const dialogVisibleStatus = ref(false);

// 表单数据
const addAdminForm = ref<Admin>({
  id: 0,
  account: '',
  pwd: '',
  role_id: 0,
  name: '',
  dept_id: 0,
  status: 1
});

// 表单引用
const addAdminFormRef = ref<InstanceType<typeof ElForm>>();

// 操作类型
const optiontype = ref('add');
const currentData = ref<any>(null);

// 表单验证规则
const addAdminRules = reactive({
  account: [
    { required: true, message: '请输入账号', trigger: 'blur' },
    { min: 4, max: 20, message: '账号长度需在4-20位之间', trigger: 'blur' }
  ],
  pwd: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度需在6位以上', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入管理员姓名', trigger: 'blur' },
    { min: 2, max: 10, message: '姓名长度需在2-10位之间', trigger: 'blur' }
  ],
  role_id: [
    { required: true, message: '请选择角色', trigger: 'change' }
  ],
  dept_id: [
    { required: true, message: '请选择科室', trigger: 'change' }
  ],
  status: [
    { required: true, message: '请选择状态', trigger: 'change' }
  ]
});

// 获取管理员列表
async function getAdminByInfo() {
  try {
    // 调用后端API获取管理员列表
    const res: any = await getAdminList({
      currentPage: currentPage.value,
      pageSize: pageSize.value,
      account: account.value,
      name: name.value,
      deptId: Number(deptId.value),
      roleId: Number(roleId.value),
      status: status.value
    });
    if (res.code == 200) {
      adminData.value = res.data.list;
       total.value = res.data.total;
    } else {
      ElMessage.error(res.message);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('获取管理员列表失败');
    // 模拟数据（仅在API调用失败时使用）
    adminData.value = [
      { id: 1, account: 'admin', pwd: '123456', role_id: 1, name: '管理员1', dept_id: 1, status: 1 },
      { id: 2, account: 'admin2', pwd: '123456', role_id: 2, name: '管理员2', dept_id: 2, status: 1 }
    ];
    total.value = 2;
  }
}

// 获取科室列表
async function getAllDept() {
  try {
    const res: any = await findAllDept();
    if (res.code == 200) {
      // 确保数据结构与DeptItem接口匹配
      deptList.value = res.data.map((item: any) => ({
        id: item.id,
        name: item.name || '未命名科室'
      }));
    } else {
      console.log(res);
      ElMessage.error(res.massage);
    }
  } catch (e) {
    console.log(e);
    // 模拟数据
    deptList.value = [
      { id: 1, name: '内科' },
      { id: 2, name: '外科' },
      { id: 3, name: '儿科' },
      { id: 4, name: '妇产科' }
    ];
  }
}

// 获取角色列表
async function getAllRoles() {
  try {
    // 调用后端API获取角色列表
    const res: any = await getRoleList();
    if (res.code == 200) {
      // 确保数据结构与RoleItem接口匹配
      roleList.value = res.data.map((item: any) => ({
        id: item.id,
        rname: item.rname || item.name || '未命名角色'
      }));
    } else {
      console.log(res);
      ElMessage.error(res.massage);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('获取角色列表失败');
    // 模拟数据（仅在API调用失败时使用）
    roleList.value = [
      { id: 1, rname: '超级管理员' },
      { id: 2, rname: '普通管理员' },
      { id: 3, rname: '科室管理员' }
    ];
  }
}

// 重置查询条件
async function loadData() {
  try {
    // 重置查询条件
    account.value = '';
    name.value = '';
    deptId.value = '';
    roleId.value = '';
    status.value = '';
    currentPage.value = 1;
    
    // 重新获取数据
    getAdminByInfo();
  } catch (e) {
    console.log(e);
    ElMessage.error('重置失败');
  }
}

// 分页相关方法
function handleSizeChange(val: number) {
  getAdminByInfo();
}

function handleCurrentChange(val: number) {
  getAdminByInfo();
}

// 打开重置密码对话框
function openResetPwdDialog(row: any) {
  currentData.value = row;
  dialogVisibleResetPwd.value = true;
}

// 重置密码
async function resetPwd() {
  try {
    // 调用后端API重置密码
    const res: any = await resetAdminPwd(currentData.value.account);
    if (res.code == 200) {
      ElMessage.success('密码重置成功');
    } else {
      ElMessage.error(res.message);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('密码重置失败');
  } finally {
    dialogVisibleResetPwd.value = false;
    currentData.value = null;
  }
}

// 打开删除对话框
function openDeleteDialog(row: any) {
  currentData.value = row;
  dialogVisibleDelete.value = true;
}

// 删除管理员
async function deleteAdminById() {
  try {
    // 调用后端API删除管理员
    const res: any = await deleteAdmin(currentData.value.id);
    if (res.code == 200) {
      ElMessage.success('删除成功');
      getAdminByInfo();
    } else {
      ElMessage.error(res.message);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('删除失败');
  } finally {
    dialogVisibleDelete.value = false;
    currentData.value = null;
  }
}

// 打开状态修改对话框
function openStatusDialog(row: any) {
  currentData.value = row;
  dialogVisibleStatus.value = true;
}

// 修改管理员状态
async function updateStatus() {
  try {
    // 调用后端API修改状态
    const res: any = await updateAdminStatus(currentData.value.id);
    if (res.code == 200) {
      ElMessage.success(currentData.value.status == 1 ? '禁用成功' : '启用成功');
      getAdminByInfo();
    } else {
      ElMessage.error(res.message);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('修改状态失败');
  } finally {
    dialogVisibleStatus.value = false;
    currentData.value = null;
  }
}

// 打开添加管理员对话框
function openAddAdminDialog() {
  optiontype.value = 'add';
  // 重置表单
  addAdminForm.value = {
    id: 0,
    account: '',
    pwd: '',
    role_id: 0,
    name: '',
    dept_id: 0,
    status: 1
  };
  dialogAddAdmin.value = true;
}

// 打开修改管理员对话框
function openUpdateAdminDialog(row: any) {
  optiontype.value = 'update';
  addAdminForm.value = { ...row };
  dialogAddAdmin.value = true;
}

// 添加/修改管理员
async function addOrUpdateAdminHandler() {
  try {
    // 表单验证
    if (!addAdminFormRef.value) return;
    await addAdminFormRef.value.validate();
    
    // 调用后端API添加/修改管理员
    const res: any = await addOrUpdateAdmin({
      id: addAdminForm.value.id,
      account: addAdminForm.value.account,
      name: addAdminForm.value.name,
      phone: addAdminForm.value.phone || '',
      deptId: addAdminForm.value.dept_id,
      roleId: addAdminForm.value.role_id,
      status: addAdminForm.value.status.toString(),
      pwd: addAdminForm.value.pwd
    });
    if (res.code == 200) {
      ElMessage.success(addAdminForm.value.id ? '修改成功' : '添加成功');
      dialogAddAdmin.value = false;
      getAdminByInfo();
    } else {
      ElMessage.error(res.message);
    }
  } catch (e: any) {
    if (e.message !== 'Validation failed') {
      console.log(e);
      ElMessage.error(addAdminForm.value.id ? '修改失败' : '添加失败');
    }
  }
}

// 获取角色名称
function getRoleNameById(roleId: number) {
  const role = roleList.value.find(item => item.id == roleId);
  return role ? role.rname : '未知角色';
}

// 获取科室名称
function getDeptNameById(deptId: number) {
  const dept = deptList.value.find(item => item.id == deptId);
  return dept ? dept.name : '未知科室';
}

// 初始化数据
onMounted(() => {
  getAllDept();
  getAllRoles();
  getAdminByInfo();
});
</script>

<template>
<div class="admin-management">
  <!-- 条件查询 -->
  <el-form>
    <el-row>
      <el-col :span="6">
        <el-form-item label="账号">
          <el-input v-model="account" style="width: 200px;" placeholder="请输入账号"></el-input>
        </el-form-item>
      </el-col>
      <el-col :span="6">
        <el-form-item label="管理员姓名">
          <el-input v-model="name" style="width: 200px;" placeholder="请输入管理员姓名"></el-input>
        </el-form-item>
      </el-col>
      <el-col :span="6">
        <el-form-item label="所属科室">
          <el-select v-model="deptId" placeholder="请选择科室" style="width: 200px">
            <el-option label="全部" value="" />
            <el-option v-for="item in deptList" :label="item.name" :value="item.id" :key="item.id" />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="6">
        <el-form-item label="角色类型">
          <el-select v-model="roleId" placeholder="请选择角色" style="width: 200px">
            <el-option label="全部" value="" />
            <el-option v-for="item in roleList" :label="item.rname" :value="item.id" :key="item.id" />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="6">
        <el-form-item label="状态">
          <el-select v-model="status" placeholder="请选择状态" style="width: 200px">
            <el-option label="全部" value="" />
            <el-option label="启用" value="1" />
            <el-option label="禁用" value="0" />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item>
          <el-button type="primary" @click="getAdminByInfo">查询</el-button>
          <el-button type="default" @click="loadData">重置</el-button>
          <el-button type="success" @click="openAddAdminDialog">添加管理员</el-button>
        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
  
  <!-- 数据展示 -->
  <el-table :data="adminData" stripe style="width: 100%">
    <el-table-column prop="id" label="ID" width="75" />
    <el-table-column prop="account" label="账号" width="150" />
    <el-table-column prop="name" label="管理员姓名" width="150" />
    <el-table-column prop="dept_id" label="所属科室" width="150">
      <template #default="scope">
        <el-tag>{{ getDeptNameById(scope.row.deptId) }}</el-tag>
      </template>
    </el-table-column>
    <el-table-column prop="role_id" label="角色类型" width="150">
      <template #default="scope">
        <el-tag>{{ getRoleNameById(scope.row.roleId) }}</el-tag>
      </template>
    </el-table-column>
    <el-table-column prop="status" label="状态" width="100">
      <template #default="scope">
        <el-tag v-if="scope.row.status == 0" type="success">启用</el-tag>
        <el-tag v-else type="danger">禁用</el-tag>
      </template>
    </el-table-column>
    <el-table-column label="操作">
      <template v-slot="scope">
        <el-button link type="primary" size="small" @click="openResetPwdDialog(scope.row)">重置密码</el-button>
        <el-button link type="primary" size="small" @click="openStatusDialog(scope.row)">
          {{ scope.row.status == 0 ? '禁用' : '启用' }}
        </el-button>
        <el-button link type="primary" size="small" @click="openDeleteDialog(scope.row)">删除</el-button>
        <el-button link type="primary" size="small" @click="openUpdateAdminDialog(scope.row)">修改</el-button>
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
  
  <!-- 重置密码对话框 -->
  <el-dialog
      v-model="dialogVisibleResetPwd"
      title="重置密码"
      width="500"
  >
    <div class="dialog-content">
      <p>确定要重置 <span class="text-primary">{{ currentData?.name }}</span> 的密码吗？</p>
      <p class="text-gray">重置后密码将恢复为初始值</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibleResetPwd=false">取消</el-button>
        <el-button type="primary" @click="resetPwd">确认</el-button>
      </div>
    </template>
  </el-dialog>
  
  <!-- 删除管理员对话框 -->
  <el-dialog
      v-model="dialogVisibleDelete"
      title="删除管理员"
      width="500"
  >
    <div class="dialog-content">
      <p>确定要删除 <span class="text-primary">{{ currentData?.name }}</span> 吗？</p>
      <p class="text-gray">删除后将不可见</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibleDelete=false">取消</el-button>
        <el-button type="primary" @click="deleteAdminById">确认</el-button>
      </div>
    </template>
  </el-dialog>
  
  <!-- 修改状态对话框 -->
  <el-dialog
      v-model="dialogVisibleStatus"
      :title="currentData?.status == 0 ? '禁用管理员' : '启用管理员'"
      width="500"
  >
    <div class="dialog-content">
      <p>确定要{{ currentData?.status == 0? '禁用' : '启用' }} <span class="text-primary">{{ currentData?.name }}</span> 吗？</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibleStatus=false">取消</el-button>
        <el-button type="primary" @click="updateStatus">确认</el-button>
      </div>
    </template>
  </el-dialog>
  
  <!-- 新增/修改管理员对话框 -->
  <el-dialog v-model="dialogAddAdmin" :title="optiontype=='add'?'新增管理员':'修改管理员'" width="600">
    <el-form :model="addAdminForm" :rules="addAdminRules" ref="addAdminFormRef">
      <el-form-item label="账号" prop="account" label-width="120px">
        <el-input v-model="addAdminForm.account" autocomplete="off" placeholder="账号一经确认无法修改" :disabled="optiontype=='update'" />
      </el-form-item>
      <el-form-item label="密码" prop="pwd" label-width="120px">
        <el-input v-model="addAdminForm.pwd" autocomplete="off" type="password" />
      </el-form-item>
      <el-form-item label="管理员姓名" prop="name" label-width="120px">
        <el-input v-model="addAdminForm.name" autocomplete="off" />
      </el-form-item>
      <el-form-item label="所属科室" prop="dept_id" label-width="120px">
        <el-select v-model="addAdminForm.dept_id" placeholder="请选择科室">
          <el-option v-for="item in deptList" :label="item.name" :value="item.id" :key="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="角色类型" prop="role_id" label-width="120px">
        <el-select v-model="addAdminForm.role_id" placeholder="请选择角色">
          <el-option v-for="item in roleList" :label="item.rname" :value="item.id" :key="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status" label-width="120px">
        <el-radio-group v-model="addAdminForm.status">
          <el-radio label="0">启用</el-radio>
          <el-radio label="1">禁用</el-radio>
        </el-radio-group>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogAddAdmin=false">取消</el-button>
        <el-button type="primary" @click="addOrUpdateAdminHandler">确认</el-button>
      </div>
    </template>
  </el-dialog>
</div>
</template>

<style scoped>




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