<script setup lang="ts">
import { onMounted, ref, reactive } from "vue";
import { type ComponentSize, ElMessage } from 'element-plus';
import { getItemByInfo, addOrUpdateItem, deleteItem, checkItemName, checkItemRelation } from "@/api/item.ts";

// 定义数据类型
interface Item {
  id: number;
  name: string;
  unit: string;
  lowerLimit: number;
  upperLimit: number;
}

// 分页和查询参数
const currentPage = ref(1);
const pageSize = ref(10);
const size = ref<ComponentSize>('default');
const background = ref(false);
const total = ref(0);

// 查询条件
const itemName = ref('');

// 数据列表
const itemData = ref<Item[]>([]);

// 对话框控制
const dialogVisibleDelete = ref(false);
const dialogAddItem = ref(false);

// 表单数据
const addItemForm = ref<Item>({
  id: 0,
  name: '',
  unit: '',
  lowerLimit: 0,
  upperLimit: 100
});

// 操作类型
const optiontype = ref('add');
const currentData = ref<any>(null);

// 表单验证规则
const addItemRules = reactive({
  name: [
    { required: true, message: '请输入细项名称', trigger: 'blur' },
    { min: 2, max: 50, message: '细项名称长度需在2-50位之间', trigger: 'blur' },
    // { validator: validateItemName, trigger: 'blur' }
  ],
  unit: [
    { required: true, message: '请输入单位', trigger: 'blur' },
    { min: 1, max: 10, message: '单位长度需在1-10位之间', trigger: 'blur' }
  ],
  lowerLimit: [
    { required: true, message: '请输入下限值', trigger: 'blur' },
    { type: 'number', message: '下限值必须为数字', trigger: 'blur' }
  ],
  upperLimit: [
    { required: true, message: '请输入上限值', trigger: 'blur' },
    { type: 'number', message: '上限值必须为数字', trigger: 'blur' },

  ]
});

// 表单引用
const addItemFormRef = ref<InstanceType<typeof import('element-plus').ElForm>>();



// 获取细项列表
async function getItemList() {
  try {
    const res: any = await getItemByInfo({
      currentPage: currentPage.value,
      pageSize: pageSize.value,
      name: itemName.value
    });
    if (res.code ==200) {
      itemData.value = res.data.list;
      total.value = res.data.total;
    } else {
      ElMessage.error(res.message);
    }
  } catch (e) {
    console.log(e);
    ElMessage.error('获取细项列表失败');
    // 模拟数据
    itemData.value = [
      { id: 1, name: '血常规', unit: '项', lowerLimit: 0, upperLimit: 20 },
      { id: 2, name: '尿常规', unit: '项', lowerLimit: 0, upperLimit: 15 },
      { id: 3, name: '肝功能', unit: '项', lowerLimit: 0, upperLimit: 10 },
      { id: 4, name: '肾功能', unit: '项', lowerLimit: 0, upperLimit: 12 }
    ];
    total.value = 4;
  }
}

// 细项名称查重验证
// async function validateItemName(rule: any, value: string, callback: any) {
//   if (!value) {
//     callback();
//     return;
//   }
//   try {
//     const res: any = await checkItemName({
//       id: addItemForm.value.id,
//       name: value
//     });
//     if (res.code === 200) {
//       if (res.data) {
//         callback(new Error('细项名称已存在'));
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

// 重置查询条件
function loadData() {
  itemName.value = '';
  currentPage.value = 1;
  getItemList();
}

// 分页相关方法
function handleSizeChange(val: number) {
  pageSize.value = val;
  getItemList();
}

function handleCurrentChange(val: number) {
  currentPage.value = val;
  getItemList();
}

// 打开删除对话框
function openDeleteDialog(row: Item) {
  currentData.value = row;
  dialogVisibleDelete.value = true;
}

// 删除细项
async function deleteItemById() {
  try {
    // 检查细项是否被使用
    // const relationRes: any = await checkItemRelation(currentData.value.id);
    // if (relationRes.code === 200) {
    //   if (relationRes.data.hasPackage || relationRes.data.hasProject) {
    //     let message = '该细项下';
    //     if (relationRes.data.hasPackage) message += '有套餐';
    //     if (relationRes.data.hasPackage && relationRes.data.hasProject) message += '和';
    //     if (relationRes.data.hasProject) message += '项目';
    //     message += '，无法删除';
    //     ElMessage.warning(message);
    //     return;
    //   }
    // } else {
    //   ElMessage.error(relationRes.message);
    //   return;
    // }
    
    // 调用后端API删除细项
    const res: any = await deleteItem(currentData.value.id);
    if (res.code == 200) {
      ElMessage.success('删除成功');
      getItemList();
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

// 打开添加细项对话框
function openAddItemDialog() {
  optiontype.value = 'add';
  // 重置表单
  addItemForm.value = {
    id: 0,
    name: '',
    unit: '',
    lowerLimit: 0,
    upperLimit: 100
  };
  dialogAddItem.value = true;
}

// 打开修改细项对话框
function openUpdateItemDialog(row: Item) {
  optiontype.value = 'update';
  addItemForm.value = { ...row };
  dialogAddItem.value = true;
}

// 添加/修改细项
async function addOrUpdateItemHandler() {
  try {
    // 表单验证
    // if (!addItemFormRef.value) return;
    // await addItemFormRef.value.validate();
    
    // 调用后端API添加/修改细项
    const res: any = await addOrUpdateItem({
      id: addItemForm.value.id,
      name: addItemForm.value.name,
      unit: addItemForm.value.unit,
      minValue: addItemForm.value.lowerLimit,
      maxValue: addItemForm.value.upperLimit
    })
    if (res.code == 200) {
      ElMessage.success(addItemForm.value.id ? '修改成功' : '添加成功');
      dialogAddItem.value = false;
      getItemList();
    } else {
      ElMessage.error(res.message);
    }
  } catch (e: any) {
    if (e.message != 'Validation failed') {
      console.log(e);
      ElMessage.error(addItemForm.value.id ? '修改失败' : '添加失败');
    }
  }
}

// 初始化数据
onMounted(() => {
  getItemList();
});
</script>

<template>
<div class="item-management">
  <h2>细项管理</h2>
  
  <!-- 条件查询 -->
  <el-form>
    <el-row>
      <el-col :span="6">
        <el-form-item label="细项名称">
          <el-input v-model="itemName" style="width: 240px;" placeholder="请输入细项名称进行模糊搜索"></el-input>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item>
          <el-button type="primary" @click="getItemList">查询</el-button>
          <el-button type="default" @click="loadData">重置</el-button>
          <el-button type="success" @click="openAddItemDialog">添加细项</el-button>
        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
  
  <!-- 数据展示 -->
  <el-table :data="itemData" stripe style="width: 100%">
    <el-table-column prop="id" label="ID" width="75" />
    <el-table-column prop="name" label="细项名称" width="150" />
    <el-table-column prop="unit" label="单位" width="100" />
    <el-table-column prop="minValue" label="下限值" width="100" />
    <el-table-column prop="maxValue" label="上限值" width="100" />
    <!-- 操作按钮 -->
    <el-table-column label="操作">
      <template v-slot="scope">
        <el-button link type="primary" size="small" @click="openUpdateItemDialog(scope.row)">修改</el-button>
        <el-button link type="danger" size="small" @click="openDeleteDialog(scope.row)">删除</el-button>
      </template>
    </el-table-column>
  </el-table>
  
  <!-- 分页 -->
  <div class="pagination">
    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :page-sizes="[5, 10, 20, 50]"
      :total="total"
      layout="total, sizes, prev, pager, next, jumper"
      :background="background"
      :page-size-options="['10', '20', '30', '40', '50']"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
  
  <!-- 删除确认对话框 -->
  <el-dialog
    v-model="dialogVisibleDelete"
    title="删除确认"
    width="30%"
  >
    <span>确定要删除该细项吗？</span>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogVisibleDelete = false">取消</el-button>
        <el-button type="danger" @click="deleteItemById">确定</el-button>
      </span>
    </template>
  </el-dialog>
  
  <!-- 添加/修改细项对话框 -->
  <el-dialog
    v-model="dialogAddItem"
    :title="optiontype == 'add' ? '添加细项' : '修改细项'"
    width="50%"
  >
    <el-form :model="addItemForm" :rules="addItemRules" ref="addItemFormRef" label-width="120px">
      <el-form-item label="细项名称" prop="name">
        <el-input v-model="addItemForm.name" placeholder="请输入细项名称"></el-input>
      </el-form-item>

      <el-form-item label="单位" prop="unit">
        <el-input v-model="addItemForm.unit" placeholder="请输入单位"></el-input>
      </el-form-item>
      <el-form-item label="下限值" prop="minValue">
        <el-input-number v-model="addItemForm.lowerLimit" :min="0" style="width: 100%;"></el-input-number>
      </el-form-item>
      <el-form-item label="上限值" prop="maxValue">
        <el-input-number v-model="addItemForm.upperLimit" :min="0" style="width: 100%;"></el-input-number>
      </el-form-item>
    </el-form>
    <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogAddItem = false">取消</el-button>
        <el-button type="primary" @click="addOrUpdateItemHandler">{{ optiontype === 'add' ? '添加' : '修改' }}</el-button>
      </span>
    </template>
  </el-dialog>
</div>
</template>

<style scoped>
.item-management {
  padding: 20px;
}

h2 {
  margin-bottom: 20px;
  color: #333;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
}
</style>