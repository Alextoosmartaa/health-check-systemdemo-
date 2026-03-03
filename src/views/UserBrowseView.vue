<script setup lang="ts">
import {ref, reactive, onMounted} from "vue";
import {Search, User, SwitchButton, Setting} from "@element-plus/icons-vue";
import {useRouter} from "vue-router";
import {ElMessage} from "element-plus";
import {getUserByInfo} from "@/api/user.ts";
import {useAdminStore} from "@/stores/admins.ts";
import {getProjectByInfo} from "@/api/project.ts";

const router = useRouter();
const adminStore = useAdminStore();
const dialoglogout = ref(false);

// 搜索表单
const searchForm = reactive({
  keyword: ""
});

// 搜索结果
let searchResults = ref([]);

// 模拟搜索数据
const mockResults = [
  {
    id: 1,
    name: "血常规检查",
    description: "检查血液中的红细胞、白细胞、血小板等指标，了解身体基本健康状况。",
    price: 50
  },
  {
    id: 2,
    name: "肝功能检查",
    description: "检查肝脏的功能，包括转氨酶、胆红素等指标。",
    price: 80
  },
  {
    id: 3,
    name: "肾功能检查",
    description: "检查肾脏的功能，包括肌酐、尿素氮等指标。",
    price: 60
  },
  {
    id: 4,
    name: "心电图检查",
    description: "检查心脏的电活动，了解心脏的功能和节律。",
    price: 100
  },
  {
    id: 5,
    name: "胸部X光检查",
    description: "检查胸部的结构，包括心脏、肺部等。",
    price: 120
  }
];

// 搜索功能
const handleSearch = async () => {
  try {
    // 这里可以替换为实际的API调用
    const res: any = await getProjectByInfo({projectName: searchForm.keyword});
    searchResults.value = res.data.list;
    
    // 模拟搜索结果
    // if (searchForm.keyword.trim()) {
    //   searchResults.value = mockResults.filter(item =>
    //     item.name.includes(searchForm.keyword) ||
    //     item.description.includes(searchForm.keyword)
    //   );
    // } else {
    //   searchResults.value = mockResults;
    // }
    //
    ElMessage.success("搜索成功");
  } catch (e: any) {
    console.log(e);
    ElMessage.error(e.message || "搜索失败");
  }
};

// 跳转到管理员登录页面
const toAdminLogin = () => {
  router.push("/login");
};

// 退出登录
const handleUserCommand = (command: string) => {
  if (command == 'logout') {
    dialoglogout.value = true;
  }
};

const logout = () => {

  router.push('/userlogin');
};

// 页面加载时显示所有数据
onMounted
(()=>{
  handleSearch()
})
</script>

<template>
  <el-container>
    <el-header class="header">
      <div class="header-content">
        <h1 class="logo" @click="$router.push('/user-browse')">健康体检系统</h1>
        <div class="nav">
          <el-button type="primary" @click="toAdminLogin" :icon="Setting" class="admin-login-btn">
            管理员登录
          </el-button>
          <el-dropdown @command="handleUserCommand">
            <el-avatar :size="40">
              <el-icon><User /></el-icon>
            </el-avatar>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="logout"><el-icon><SwitchButton /></el-icon>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </el-header>
    <el-container>
      <el-main>
        <div class="browse-container">
          <div class="search-section">
            <h2 class="section-title">欢迎使用健康体检系统</h2>
            <div class="search-form">
              <el-form :model="searchForm" inline>
                <el-form-item>
                  <el-input
                    v-model="searchForm.keyword"
                    placeholder="请输入搜索关键词（如：血常规、肝功能）"
                    :prefix-icon="Search"
                    clearable
                    style="width: 300px"
                  />
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" @click="handleSearch" :icon="Search">
                    搜索
                  </el-button>
                </el-form-item>
              </el-form>
            </div>
          </div>
          
          <div class="results-section">
            <h3 class="section-subtitle">搜索结果</h3>
            <div class="results-grid">
              <el-card v-for="item in searchResults" :key="item.id" class="result-card">
                <template #header>
                  <div class="card-header">
                    <h4>{{ item.name }}</h4>
                    <span class="price">¥{{ item.price }}</span>
                  </div>
                </template>
                <div class="card-content">
                  <p>{{ item.description }}</p>
                </div>
              </el-card>
            </div>
            
            <div v-if="searchResults.length == 0" class="no-results">
              <el-empty description="暂无搜索结果" />
            </div>
          </div>
        </div>
      </el-main>
    </el-container>
  </el-container>
  
  <el-dialog
    v-model="dialoglogout"
    title="退出登录"
    width="500"
  >
    <div class="dialog-content">
      <p>确定要退出登录吗？</p>
    </div>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialoglogout=false">取消</el-button>
        <el-button type="primary" @click="logout">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<style scoped>
/* 基础样式 */
.el-header {
  background-color: #fff;
  color: #333;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  padding: 0;
  z-index: 100;
}

.el-main {
  background-color: #E9EEF3;
  color: #333;
  padding: 20px;
}

/* 头部样式 */
.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  height: 100%;
}

.logo {
  margin: 0;
  color: #409eff;
  cursor: pointer;
  font-size: 24px;
}

.nav {
  display: flex;
  align-items: center;
  gap: 15px;
}

.admin-login-btn {
  background: linear-gradient(90deg, #67c23a, #529b2e);
  border: none;
  transition: all 0.3s;
}

.admin-login-btn:hover {
  opacity: 0.9;
  transform: translateY(-2px);
}

/* 浏览页面样式 */
.browse-container {
  max-width: 1200px;
  margin: 0 auto;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  padding: 30px;
}

.search-section {
  text-align: center;
  margin-bottom: 40px;
}

.section-title {
  font-size: 28px;
  color: #303133;
  margin-bottom: 20px;
  font-weight: 500;
}

.search-form {
  display: flex;
  justify-content: center;
  align-items: center;
}

/* 搜索结果样式 */
.results-section {
  margin-top: 30px;
}

.section-subtitle {
  font-size: 20px;
  color: #303133;
  margin-bottom: 20px;
  font-weight: 500;
}

.results-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.result-card {
  transition: all 0.3s ease;
}

.result-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-header h4 {
  margin: 0;
  color: #303133;
  font-weight: 500;
}

.price {
  color: #f56c6c;
  font-size: 18px;
  font-weight: bold;
}

.card-content {
  margin-top: 10px;
  color: #606266;
  line-height: 1.6;
}

/* 无结果样式 */
.no-results {
  text-align: center;
  padding: 60px 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .header-content {
    padding: 0 10px;
  }
  
  .logo {
    font-size: 20px;
  }
  
  .nav {
    gap: 10px;
  }
  
  .admin-login-btn {
    font-size: 14px;
    padding: 8px 12px;
  }
  
  .browse-container {
    padding: 20px;
  }
  
  .section-title {
    font-size: 24px;
  }
  
  .search-form .el-input {
    width: 250px !important;
  }
  
  .results-grid {
    grid-template-columns: 1fr;
  }
}
</style>