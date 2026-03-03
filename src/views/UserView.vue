<script setup lang="ts">
import {onMounted, ref, watch} from "vue";
import {getUserByInfo, resetStatus, resetPwd, deleteUser, addUsers, updateusersbyid} from "@/api/user.ts";
import {type ComponentSize, ElMessage} from 'element-plus'
let status =ref('')
let account = ref('')
let name = ref('')
let tableData = ref([])
let currentData=ref()
const currentPage= ref(1)
const pageSize = ref(10)
const size = ref<ComponentSize>('default')
const background = ref(false)
const disabled = ref(false)
const total=ref(0)
let dialogVisible=ref(false)
let dialogVisibledelete=ref(false)
let dialogAddUser=ref(false)
let addUserFormref=ref(null)
let addUserForm=ref({
  id:0,
  account:'',
  name:'',
  phone:'',
  idcard:'',
  sex:'',
  pwd:''
})
let optiontype=ref('')


function handleSizeChange (val: number) {
  getuserbyinfo()
}
function handleCurrentChange (val: number)  {
  getuserbyinfo()
}
async function getuserbyinfo(){
  try{
    const res:any=await getUserByInfo({
      currentPage: currentPage.value,
      pageSize: pageSize.value,
      account:account.value,
      name:name.value,
      status:status.value})
    if(res.code==200){
      tableData.value=res.data.list
      total.value=res.data.total
    }else{
      ElMessage.error(res.message)
    }
  }catch (e) {
    console.log(e)
  }
}
async function loadData(){
  try{
     status.value =''
    account.value =''
    name.value =''
    currentPage.value=1

    const res: any = await getUserByInfo({currentPage: 1, pageSize: 10,account:account.value,name:name.value,status:status.value})
    if (res.code == 200) {

      tableData.value=res.data.list
      total.value=res.data.total
    }else{
      ElMessage.error(res.message)
    }
  }catch (e) {
    console.log(e)
  }
}
function opendialog(row:any){
  currentData.value=row
  dialogVisible.value=true
}
function opendialogdelete(row:any){
  currentData.value=row
  dialogVisibledelete.value=true
}
async function resetpwd(){
  try{
    const res:any=await  resetPwd(currentData?.value?.account)
    if(res.code==200){
      ElMessage.success("密码重置成功")
    }else{
      ElMessage.error(res.message)
      console.log(res)
    }
  }catch (e) {
    ElMessage.error("重置密码失败")
  }finally {
    dialogVisible.value=false
    currentData.value=null
  }}
  async function deletebyid(){
    try{
      const res:any=await  deleteUser(currentData?.value?.id)
      if(res.code==200){
        ElMessage.success("删除成功")
        getuserbyinfo()

      }else{
        ElMessage.error(res.message)
        console.log(res)
      }
    }catch (e) {
      ElMessage.error("删除失败")
    }finally {
      dialogVisibledelete.value=false
      currentData.value=null
    }
}
async function resetStatu(row:any){
  try{
    const res: any =  await resetStatus(row.id)
    if (res.code == 200) {
      ElMessage({
        type: 'success',
        message: row.status == 0 ? "禁用成功" :"启用成功"
      })
      getuserbyinfo()
    } else {
      ElMessage.error("失败")
      console.log("+++++++++++++++++",res)
    }
  }catch (e) {
    console.log(e)
  }
}
const addUserRules = {
  // 账号校验：必填 + 长度4-20位
  account: [
    { required: true, message: '请输入账号', trigger: 'blur' },
    { min: 4, max: 20, message: '账号长度需在4-20位之间', trigger: 'blur' }
  ],
  pwd: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 4,  message: '密码长度需在4以上', trigger: 'blur' }
  ],
  // 姓名校验：必填 + 长度2-10位
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 10, message: '姓名长度需在2-10位之间', trigger: 'blur' }
  ],
  // 手机号校验：必填 + 正则匹配
  phone: [
    { required: true, message: '请输入手机号码', trigger: 'blur' },
    {
      pattern: /^1[3-9]\d{9}$/,
      message: '请输入正确的11位手机号码',
      trigger: 'blur'
    }
  ],
  // 性别校验：可选，但输入则必须是男/女
sex:[
    { required: true, message: '请选择性别', trigger: 'change' }
],
  // 身份证校验：必填 + 18位身份证正则（兼容最后一位X/x）
  idcard: [
    { required: true, message: '请输入身份证号码', trigger: 'blur' },
    {
      pattern: /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/,
      message: '请输入正确的18位身份证号码',
      trigger: 'blur'
    }
  ]
}
async function addUser(){
  if (!addUserFormref.value) return;
  try{
    await (addUserFormref.value as any).validate()
    const res:any=await addUsers(addUserForm.value)
    if(res.code==200){
      console.log(addUserForm.value)
      ElMessage.success("添加成功")
      addUserForm.value={
        id:0,
        account:'',
        name:'',
        phone:'',
        idcard:'',
        sex:'',
        pwd:''
      }
      dialogAddUser.value=false
      getuserbyinfo()
    }else{
      console.log(res)
      if(res.massage=="账号已存在,请更换账号"){
        ElMessage.error("账号已存在,请更换账号")
      }
    }
  }
  catch (e) {
    if((e as any).account[0].message=="请输入账号"){
      ElMessage.error("请输入完整信息")
    }else{
    ElMessage.error("添加失败")}
    console.log(e)
  }
}
function usedialogAddUser(){
  optiontype.value='add'
  dialogAddUser.value=true
}
function opendialogupdate(row:any){
  optiontype.value='update'
  addUserForm.value=row
  dialogAddUser.value=true
}


async function updateuser(){
  if (!addUserFormref.value) return;
  try{
    await (addUserFormref.value as any).validate()
    const res:any=await updateusersbyid(addUserForm.value)
    if(res.code==200){
      ElMessage.success("修改成功")
      addUserForm.value={
        id:0,
        account:'',
        name:'',
        phone:'',
        idcard:'',
        sex:'',
        pwd:''
      }
      getuserbyinfo()
      dialogAddUser.value=false
    }
  }catch (e){
    console.log(e)
  }
}
watch(dialogAddUser,(newValue,oldValue)=>{
  if(newValue==false){
  if(optiontype.value=='update'){
    addUserForm.value={
      id:0,
      account:'',
      name:'',
      phone:'',
      idcard:'',
      sex:'',
      pwd:''
    }
  }}
})
onMounted(  ()=>{
loadData()
})
</script>

<template>
<div>
<!--  条件查询-->
  <el-form>
    <el-row>
      <el-col :span="8">
        <el-form-item label="账号">
          <el-input v-model="account" style="width: 240px;" placeholder="请输入账号"></el-input>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="用户名">
          <el-input v-model="name" style="width: 240px;" placeholder="请输入用户名"></el-input>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="用户状态">
          <el-select v-model="status" placeholder="请选择用户状态" style="width: 240px">
            <el-option label="禁用" value="0"/>
            <el-option label="启用" value="1"/>
          </el-select>
        </el-form-item>
      </el-col>
<!--      查询，重置，添加用户-->
      <el-col :span="8">
        <el-form-item>
          <el-button type="primary" @click="getuserbyinfo">查询</el-button>
          <el-button type="default" @click="loadData">重置</el-button>
          <el-button type="success" @click=" usedialogAddUser ">添加用户</el-button>
        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
<!--  数据展示-->
  <el-table :data="tableData" stripe style="width: 100%">
    <el-table-column prop="id" label="ID"  width="75"/>
    <el-table-column prop="account" label="账号"  />
    <el-table-column prop="name" label="姓名" width="150"/>
    <el-table-column prop="phone" label="手机号码" />
    <el-table-column prop="idcard" label="身份证" width="200"/>
    <el-table-column prop="sex" label="性别"  width="75">
      <template #default="scope">
        <el-tag v-if="scope.row.sex==0" type="primary">男</el-tag>
        <el-tag v-else type="primary">女</el-tag>
      </template>
    </el-table-column>
<!--    状态-->
    <el-table-column prop="status" label="状态" width="100">
      <template #default="scope">
        <el-tag v-if="scope.row.status==1" type="success">启用</el-tag>
        <el-tag v-else type="danger">禁用</el-tag>
      </template>
    </el-table-column>
<!--    操作按钮-->
    <el-table-column  label="操作" >
      <template v-slot="scope">
        <el-button link type="primary" size="small" @click="opendialog(scope.row)">重置密码</el-button>
        <el-button link type="primary" size="small" @click="resetStatu(scope.row)">
          {{ scope.row.status == 0 ? '启用' : '禁用' }}
        </el-button>
        <el-button link type="primary" size="small" @click="opendialogdelete(scope.row)">删除</el-button>
        <el-button link type="primary" size="small" @click="opendialogupdate(scope.row)">修改</el-button>
      </template>
    </el-table-column>
  </el-table>
<!--  重置密码的对话框-->
  <el-dialog
      v-model="dialogVisible"
      title="重置密码"
      width="500"
  >
    <div class="dialog-content">
      <p>确定要重置 <span class="text-primary">{{ currentData?.name }}</span> 的密码吗？</p>
      <p class="text-gray">重置后密码将恢复为初始值</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="resetpwd">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>
<!--  删除的对话框-->
  <el-dialog
      v-model="dialogVisibledelete"
      title="删除用户"
      width="500"
  >
    <div class="dialog-content">
      <p>确定要删除 <span class="text-primary">{{ currentData?.name }}</span> 吗？</p>
      <p class="text-gray">删除后将不可见</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibledelete=false">取消</el-button>
        <el-button type="primary" @click="deletebyid">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>
<!--  新增用户的对话框-->
  <el-dialog v-model="dialogAddUser" :title="optiontype=='add'?'新增用户':'修改用户信息'" width="600">
    <el-form :model="addUserForm" :rules="addUserRules" ref="addUserFormref">
      <el-form-item label="账号" prop="account" label-width="120px"  >
        <el-input v-model="addUserForm.account" autocomplete="off" placeholder="账号一经确认无法修改" :disabled="optiontype=='update'"/>
      </el-form-item>
      <el-form-item label="密码" prop="pwd" label-width="120px" v-show="optiontype=='update'" >
        <el-input v-model="addUserForm.pwd" autocomplete="off" type="password"/>
      </el-form-item>
      <el-form-item label="姓名" prop="name" label-width="120px">
        <el-input v-model="addUserForm.name" autocomplete="off" />
      </el-form-item>
      <el-form-item label="手机号码" prop="phone" label-width="120px">
        <el-input v-model="addUserForm.phone" autocomplete="off" />
      </el-form-item>
      <el-form-item label="性别" prop="sex" label-width="120px">
        <el-select v-model="addUserForm.sex" placeholder="请选择性别">
          <el-option label="男" value="0" />
          <el-option label="女" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="身份证号码"  prop="idcard" label-width="120px">
        <el-input v-model="addUserForm.idcard" autocomplete="off" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogAddUser=false">取消</el-button>
<!--        可以根据id是否存在判断是新增还是修改 后端可以写在一起-->
        <el-button v-if="optiontype=='add'" type="primary" @click="addUser">
          确认新增
        </el-button>
        <el-button v-else type="primary" @click="updateuser">
          确认修改
        </el-button>
      </div>
    </template>
  </el-dialog>
<!--  分页展示-->

  <div class="demo-pagination-block">
    <div class="demonstration"></div>
    <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[10, 20, 30, 40]"
        :size="size"
        :disabled="disabled"
        :background="background"
        layout="total, sizes, prev, pager, next, jumper"
        :total=total
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
    />
  </div>
</div>
</template>

<style scoped>
.demo-pagination-block + .demo-pagination-block {
  margin-top: 10px;
}
.demo-pagination-block .demonstration {
  margin-bottom: 16px;
}
:deep(.my-dialog) {
  z-index: 9999 !important;
}
.popconfirm-base-box {
  width: 600px;
}

.popconfirm-base-box .row {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.popconfirm-base-box .center {
  justify-content: center;
}

.popconfirm-base-box .box-item {
  width: 110px;
  margin-top: 10px;
}
:deep(.el-input__inner) {
  text-align: left !important; /* right表示右对齐，left左对齐（默认），center居中 */
  padding-right: 15px; /* 可选：调整右侧内边距，避免文字贴边框 */
  width: 200px;
}

/* 可选：如果想让表单label也右对齐（比如“账号：”右对齐） */
.el-form-item__label {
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