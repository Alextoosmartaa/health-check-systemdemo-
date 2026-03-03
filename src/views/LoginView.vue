<script setup lang="ts">
import {onMounted, reactive, ref} from 'vue'
import {Avatar, Lock} from '@element-plus/icons-vue'
import {useRouter} from "vue-router";
import {ElMessage, type FormInstance} from "element-plus";
import {login,getlogincode} from "@/api/admin.ts";
import {useAdminStore} from "@/stores/admins.ts";
const router = useRouter();
const adminStore=useAdminStore()
const form = ref({
  account: '',
  pwd: ''
})
let randomCodeImage=ref('')
let code=ref('')
let unique=ref('')
const rules = reactive({
  account: [
    {required: true, message: '请输入账号', trigger: 'blur'},
    {min: 2, max: 15, message: '长度在 3 到 15 个字符', trigger: 'blur'}
  ],
  pwd: [
    {required: true, message: '请输入密码', trigger: 'blur'},
    {min: 6, max: 18, message: '长度在 6 到 18 个字符', trigger: 'blur'}
  ]
})

const handleLogin = async () => {
  // 这里添加实际的登录逻辑
  // router.replace('/home')

  try{
    const res: any = await adminStore.adminLogin({account:form.value.account,pwd:form.value.pwd,code:code.value,unique:unique.value})
    if(res.code==200){
      ElMessage.success("登录成功")
      router.push('/')
    }else{
      console.log(res)
      ElMessage.error(res.data)
    }
  }catch (e) {
    console.log(e)
    ElMessage.error("登录失败")
  }

}
async  function getlogincodeview(){
  try{
    const res:any=await getlogincode()
    if(res.code==200){
      randomCodeImage.value=res.data.randomCodeImage
      unique.value=res.data.unique
      
    }
  }catch (e) {
    ElMessage.error("获取验证码失败")
    console.log(e)
  }
}
onMounted(()=>{
  getlogincodeview()
})
</script>

<template>
  <div class="login-wrapper">
    <div class="login-card">
      <div class="login-header">
        <h1 class="login-title">管理员登录</h1>
        <div class="login-subtitle">欢迎使用健康体检系统</div>
        <div class="user-browse-link">
          <el-button type="info" @click="$router.push('/user-browse')">
            进入用户浏览界面
          </el-button>
        </div>
      </div>

      <el-form
          ref="loginref"
          :rules="rules"
          :model="form"
          class="login-form"
          @submit.prevent="handleLogin"
      >
        <el-form-item prop="userName">
          <el-input
              v-model="form.account"
              placeholder="请输入账号"
              :prefix-icon="Avatar"
              clearable
          />
        </el-form-item>
        <br>
        <el-form-item prop="passWord">
          <el-input
              v-model="form.pwd"
              type="password"
              placeholder="请输入密码"
              :prefix-icon="Lock"
              show-password
          />
        </el-form-item>
        <br>
        <el-form-item    >
          <el-input
              style="width: 150px"
              v-model="code"
              placeholder="请输入验证码"
              clearable
          />
          <el-image :src="`data:image/png;base64,`+randomCodeImage" @click="getlogincodeview"/>
        </el-form-item>

        <br>

        <el-form-item>
          <el-button
              native-type="submit"
              type="primary"
              class="login-btn"
              :loading="false"
          >
            登 录
          </el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<style scoped>
/* 基础样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

/* 页面背景和布局 */
.login-wrapper {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;

  background: linear-gradient(135deg, #6e8efb, #76fbbe);
  padding: 20px;
}

/* 登录卡片样式 */
.login-card {
  width: 100%;
  max-width: 420px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  padding: 30px 40px;
  transition: all 0.3s ease;
}

.login-card:hover {
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.15);
}

/* 头部样式 */
.login-header {
  margin-bottom: 30px;
  text-align: center;
}

.login-title {
  font-size: 24px;
  color: #303133;
  margin-bottom: 8px;
  font-weight: 500;
}

.login-subtitle {
  font-size: 14px;
  color: #909399;
}

.user-browse-link {
  margin-top: 15px;
  text-align: center;
}

/* 表单样式 */
.login-form {
  margin-top: 10px;
}

/* 输入框样式 */
.el-input {
  height: 44px;
}

.el-input :deep(.el-input__wrapper) {
  padding: 10px 15px;
  border-radius: 8px;
}

/* 按钮样式 */
.login-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  border-radius: 8px;
  margin-top: 10px;
  background: linear-gradient(90deg, #409EFF, #337ecc);
  border: none;
  transition: all 0.3s;
}

.login-btn:hover {
  opacity: 0.9;
  transform: translateY(-2px);
}

/* 响应式设计 */
@media (max-width: 480px) {
  .login-card {
    padding: 30px 20px;
  }

  .login-title {
    font-size: 22px;
  }
}
</style>