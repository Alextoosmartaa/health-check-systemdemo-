<script setup lang="ts">
import {onMounted, ref, watch} from "vue";
import {findAllDept, findAllItem} from "@/api/dept.ts";
import {addProject, deleteProject, getProjectByInfo} from "@/api/project.ts";
import {type ComponentSize, ElMessage} from "element-plus";
let dialogVisibledelProject = ref(false)
let dialogAddproject=ref(false)
let currentData=ref()
const currentPage= ref(1)
const pageSize = ref(10)
const size = ref<ComponentSize>('default')
const background = ref(false)
const disabled = ref(false)
const total=ref(0)
let deptId=ref()
let maxprice=ref(0)
let minprice=ref(0)
let projectName=ref('')
let optiontype=ref('add')
interface DeptItem {
  id: number;
  name: string;
}
interface Item {
  id: number;
  name: string;
}
let addProjectForm=ref({
  id:0,
  name:"",
  price:0,
  deptId:0,
  itemList:[] as number[],
  status:"1",
})
let deptList=ref<DeptItem[]>([])
let leftform=ref<{label: string; key: number}[]>([])
let projectData=ref()

async function deleteProjectById() {
  try {
    const res: any = await deleteProject(currentData?.value?.id)
    if (res.code == 200) {
      ElMessage.success("删除成功")
      getProjectByInfoloacl()
    } else {
      ElMessage.error(res.message || "删除失败")
    }
  } catch (e) {
    ElMessage.error("删除失败")
    console.log(e)
  } finally {
    dialogVisibledelProject.value = false
    currentData.value = null
  }
}
function handleSizeChange (val: number) {
  getProjectByInfoloacl()
}
function handleCurrentChange (val: number)  {
  getProjectByInfoloacl()
}
async function getProjectByInfoloacl(){
  try{
    let res:any=await getProjectByInfo({
      projectName:projectName.value,
      deptId:deptId.value,
      minprice:minprice.value,
      maxprice:maxprice.value,
      currentPage:currentPage.value,
      pageSize:pageSize.value})
    if(res.code==200){
      projectData.value=res.data.list
      total.value=res.data.total
    }else{

      ElMessage.error(res.massage)
    }
  }catch (e) {

  }
}
async function getAllDept(){
  try{
    let res:any=await findAllDept()
    if(res.code==200){
      deptList.value=res.data
    }else{
      console.log(res)
      ElMessage.error(res.massage)
    }
  }catch (e) {
    console.log(e)
  }
}
async function getAllItem(){
  try{
    let res:any=await findAllItem()
    if(res.code==200){
      leftform.value=res.data.map((item: Item) => ({
        label: item.name,
        key: item.id
      }))
    }
  }catch (e) {
    console.log(e)
  }
}
async function addproject(){
  try{
    const res:any=await addProject(addProjectForm.value)
    if(res.code==200){
      ElMessage.success(optiontype.value == 'add' ? "添加成功" : "修改成功")
      dialogAddproject.value=false
      addProjectForm.value={
        id:0,
        name:"",
        price:0,
        deptId:0,
        itemList:[] as number[],
        status:"1",
      }
      getAllItem()
      getProjectByInfoloacl()
    }else{
      ElMessage.error(optiontype.value == 'add' ? "添加失败" : "修改失败1")
      console.log(res);
      
    }
  }catch (e) {
    console.log(e)
    ElMessage.error(optiontype.value == 'add' ? "添加失败2" : "修改失败2")
  }
}
async function loadData(){
  deptId.value=0
  maxprice.value=0
  minprice.value=0
  projectName.value=''
  getProjectByInfoloacl()
}

function getDeptNameById(deptId: number) {
  const dept = deptList.value.find(item => item.id == deptId);
  return dept ? dept.name : '未知科室';
}
function openDeleteDialog(row: any) {
  currentData.value = row
  dialogVisibledelProject.value = true
}
async function addprojectdialog (){
  optiontype.value='add'
  resetProjectForm()
  dialogAddproject.value=true
}

function resetProjectForm(){
  addProjectForm.value={
    id:0,
    name:"",
    price:0,
    deptId:0,
    itemList:[] as number[],
    status:"1",
  }
}
function updateprojectdialog(row:any){
  optiontype.value='update'
  // 调试：查看row对象的完整结构
  console.log('修改项目数据:', row);
  
  // 确保itemList是数字数组格式，与transfer组件的key匹配
  let itemList: number[] = [];
  
  // 1. 首先尝试从row.itemList获取
  if (Array.isArray(row.itemList) && row.itemList.length > 0) {
    itemList = row.itemList.map((item: any) => {
      return typeof item === 'object' ? Number(item.id) : Number(item);
    });
    console.log('从row.itemList获取到细项ID:', itemList);
  }
  // 2. 如果row.itemList为空，尝试从row.itemNameList映射获取
  else if (Array.isArray(row.itemNameList) && row.itemNameList.length > 0 && leftform.value.length > 0) {
    console.log('尝试从itemNameList映射ID:', row.itemNameList);
    // 创建一个name到id的映射表
    const nameToIdMap = new Map<string, number>();
    leftform.value.forEach(item => {
      nameToIdMap.set(item.label, item.key);
    });
    
    // 遍历itemNameList，根据名称查找对应的ID
    itemList = row.itemNameList.map((name: string) => {
      return nameToIdMap.get(name) || 0;
    }).filter(id => id > 0); // 过滤掉未找到的ID
    
    console.log('从itemNameList映射后的ID列表:', itemList);
  }
  // 3. 如果以上都失败，尝试从row.itemIds获取
  else if (Array.isArray(row.itemIds)) {
    itemList = row.itemIds.map((id: any) => Number(id));
    console.log('从row.itemIds获取到细项ID:', itemList);
  }
  
  addProjectForm.value= {
    id: row.id,
    name: row.name,
    price: row.price,
    deptId: row.deptId,
    itemList: itemList,
    status: row.status
  } 
  
  // 调试：查看leftform的数据结构和itemList的赋值情况
  console.log('leftform数据:', leftform.value);
  console.log('addProjectForm.itemList:', addProjectForm.value.itemList);
  
  dialogAddproject.value=true
}

onMounted(()=>{
  getAllDept()
  getAllItem()
  getProjectByInfoloacl()
})
</script>

<template>
<div><el-form>
  <el-row>
    <el-col :span="6">
      <el-form-item label="所属科室">
        <el-select placeholder="请选择科室" v-model="deptId" autocomplete="off" >
          <el-option v-for="item in deptList" :label="item.name" :value="item.id" :key="item.id"/>

        </el-select>
      </el-form-item>
    </el-col>
    <el-col :span="6">
      <el-form-item label="项目名">
        <el-input v-model="projectName" style="width: 240px;" placeholder="请输入项目名"></el-input>
      </el-form-item>
    </el-col>
    <el-col :span="6">
      <el-form-item label="价格区间 最低值">
        <el-input v-model="minprice" type="number" style="width: 100px;" placeholder="请输入项目名" ></el-input>
      </el-form-item>
    </el-col>
    <el-col :span="6">
      <el-form-item label="最高值">
        <el-input v-model="maxprice" type="number" style="width: 100px;" placeholder="请输入项目名"></el-input>
      </el-form-item>
    </el-col>

    <!--      查询，重置，添加用户-->
    <el-col :span="8">
      <el-form-item>
        <el-button @click="addprojectdialog" type="primary">添加项目</el-button>
        <el-button type="primary" @click="getProjectByInfoloacl">查询</el-button>
        <el-button type="default" @click="loadData">重置</el-button>
      </el-form-item>
    </el-col>
  </el-row>
</el-form>

<!--  数据展示-->
  <el-table :data="projectData" stripe style="width: 100%" >
    <el-table-column prop="id" label="ID"  width="75"/>
    <el-table-column prop="name" label="项目名称" width="150"/>
    <el-table-column prop="deptId" label="项目所属科室" >
      <template v-slot="scope">
        <el-tag>{{getDeptNameById(scope.row.deptId)}}</el-tag>
      </template>
    </el-table-column>
    <el-table-column prop="itemNameList" label="项目包含细项" type="expand" width="200">
      <template v-slot="scope">
        <el-tag v-for="item in scope.row.itemNameList" :key="item.id">{{ item }}</el-tag>
      </template>
    </el-table-column>
    <el-table-column prop="price" label="价格" width="200"/>
    <!--    操作按钮-->
    <el-table-column  label="操作" >
      <template v-slot="scope">
        <el-button link type="primary" size="small" @click="openDeleteDialog(scope.row)">删除</el-button>
        <el-button link type="primary" size="small" @click="updateprojectdialog(scope.row)">修改</el-button>
      </template>
    </el-table-column>
  </el-table>
<!--  分页-->
  <div class="demo-pagination-block">
    <div class="demonstration"></div>
    <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[10, 20, 30, 40]"
        size=default
        :disabled="disabled"
        :background="background"
        layout="total, sizes, prev, pager, next, jumper"
        :total=total
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
    />
  </div>
</div>
  <el-dialog v-model="dialogAddproject" :title="optiontype=='add'?'新增项目':'修改项目'" width="700px" @close="resetProjectForm">
    <el-form :model="addProjectForm"  >
      <el-form-item label="项目名称" prop="account" label-width="100px"  >
        <el-input v-model="addProjectForm.name" autocomplete="off"  />
      </el-form-item>

      <el-form-item label="价格" prop="price" label-width="100px"  >
        <el-input v-model="addProjectForm.price" autocomplete="off" type="number"/>
      </el-form-item>
      <el-form-item label="所属科室" prop="name" label-width="100px">
        <el-select placeholder="请选择科室" v-model="addProjectForm.deptId" autocomplete="off" >
          <el-option v-for="item in deptList" :label="item.name" :value="item.id" :key="item.id"/>
        </el-select>
      </el-form-item>
      <el-form-item label="细项" label-width="100px">
      <el-transfer
          v-model="addProjectForm.itemList"
          :data="leftform"
          :titles="['可选细项', '已选细项']"

      />
      </el-form-item>
      <el-form-item label="是否启用" prop="status" label-width="100px">
        <el-radio-group v-model="addProjectForm.status">
          <el-radio label="1">启用</el-radio>
          <el-radio label="0">禁用</el-radio>
        </el-radio-group>
      </el-form-item>
<!--      <el-form-item label="性别" prop="sex" label-width="120px">-->
<!--        <el-select v-model="addUserForm.sex" placeholder="请选择性别">-->
<!--          <el-option label="男" value="0" />-->
<!--          <el-option label="女" value="1" />-->
<!--        </el-select>-->
<!--      </el-form-item>-->
<!--      <el-form-item label="身份证号码"  prop="idcard" label-width="120px">-->
<!--        <el-input v-model="addUserForm.idcard" autocomplete="off" />-->
<!--      </el-form-item>-->
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogAddproject=false">取消</el-button>
        <!--        可以根据id是否存在判断是新增还是修改 后端可以写在一起-->
        <el-button type="primary" @click="addproject">
          确认
        </el-button>

      </div>
    </template>
  </el-dialog>
  <!-- 删除项目的对话框 -->
  <el-dialog
      v-model="dialogVisibledelProject"
      title="删除项目"
      width="500"
  >
    <div class="dialog-content">
      <p>确定要删除 <span class="text-primary">{{ currentData?.name }}</span> 吗？</p>
      <p class="text-gray">删除后将不可见</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibledelProject=false">取消</el-button>
        <el-button type="primary" @click="deleteProjectById">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>

</template>

<style scoped>
.demo-pagination-block + .demo-pagination-block {
  margin-top: 10px;
}
.demo-pagination-block .demonstration {
  margin-bottom: 16px;
}
</style>