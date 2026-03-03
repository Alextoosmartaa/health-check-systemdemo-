<script setup lang="ts">
import {onMounted, reactive, ref} from 'vue'
import {Avatar, Lock} from '@element-plus/icons-vue'
import {useRouter} from "vue-router";
import {ElMessage, type FormInstance} from "element-plus";
import {userLogin, getUserLoginCode} from "@/api/user.ts";

const router = useRouter();
const loginref = ref<FormInstance | null>(null);

const form = ref({
  account: '',
  pwd: ''
})

let randomCodeImage=ref('')
let code=ref('')
let unique=ref('')

const rules = reactive({
  account: [
    {required: true, message: '请输入手机或身份证号', trigger: 'blur'},
    {
      pattern: /^(13[0-9]|14[01456879]|15[0-35-9]|16[2567]|17[0-8]|18[0-9]|19[0-35-9])\d{8}$|^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}[0-9Xx]$/,
      message: '请输入有效的手机或身份证号',
      trigger: 'blur'
    }
  ],
  pwd: [
    {required: true, message: '请输入密码', trigger: 'blur'},
    {min: 3, max: 18, message: '长度在 3 到 18 个字符', trigger: 'blur'}
  ]
})

const handleLogin = async () => {
  try {
    if (!loginref.value) return;
    await loginref.value.validate();
    
    const res: any = await userLogin({account:form.value.account,pwd:form.value.pwd,code:code.value,unique:unique.value});
    if(res.code == 200) {
      ElMessage.success("登录成功");
      router.push('/user-browse');
    } else {
      ElMessage.error(res.message || "登录失败");
    }
  } catch (e: any) {
    console.log(e);
    ElMessage.error(e.message || "登录失败");
  }
}

async function getlogincodeview() {
  try {
    const res: any = await getUserLoginCode();
    if(res.code == 200) {
      randomCodeImage.value = res.data.randomCodeImage;
      unique.value = res.data.unique;
    }
  } catch (e) {
    ElMessage.error("获取验证码失败");
    console.log(e);
  }
}

onMounted(() => {
  getlogincodeview();
})
</script>

<template>
  <div class="login-wrapper">
    <div class="login-card">
      <div class="login-header">
        <h1 class="login-title">用户登录</h1>
        <div class="login-subtitle">欢迎使用健康体检系统</div>
      </div>

      <el-form
          ref="loginref"
          :rules="rules"
          :model="form"
          class="login-form"
          @submit.prevent="handleLogin"
      >
        <el-form-item prop="account">
          <el-input
              v-model="form.account"
              placeholder="请输入手机或身份证号"
              :prefix-icon="Avatar"
              clearable
          />
        </el-form-item>
        <br>
        <el-form-item prop="pwd">
          <el-input
              v-model="form.pwd"
              type="password"
              placeholder="请输入密码"
              :prefix-icon="Lock"
              show-password
          />
        </el-form-item>
        <br>
        <el-form-item>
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
        
        <div class="register-link">
          <span>还没有账号？</span>
          <el-link type="primary" @click="router.push('/register')">立即注册</el-link>
        </div>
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

/* 注册链接样式 */
.register-link {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #606266;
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