<script setup lang="ts">
import {reactive, ref} from 'vue'
import {Avatar, Phone, User, Document, UserFilled} from '@element-plus/icons-vue'
import {useRouter} from "vue-router";
import {ElMessage} from "element-plus";
import {addUsers} from "@/api/user.ts";

const router = useRouter();
const registerFormRef = ref();

const form = ref({
  account: '',
  name: '',
  phone: '',
  idcard: '',
  sex: '0'
})

const rules = reactive({
  account: [
    {required: true, message: '请输入账号', trigger: 'blur'},
    {min: 3, max: 15, message: '账号长度在 3 到 15 个字符之间', trigger: 'blur'}
  ],
  name: [
    {required: true, message: '请输入姓名', trigger: 'blur'},
    {min: 2, max: 10, message: '姓名长度在 2 到 10 个字符之间', trigger: 'blur'}
  ],
  phone: [
    {required: true, message: '请输入手机号', trigger: 'blur'},
    {pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号格式', trigger: 'blur'}
  ],
  idcard: [
    {required: true, message: '请输入身份证号', trigger: 'blur'},
    {pattern: /^\d{17}[\dXx]$/, message: '请输入正确的身份证号格式', trigger: 'blur'}
  ],
  sex: [
    {required: true, message: '请选择性别', trigger: 'change'}
  ]
})

const handleRegister = async () => {
  try {
    if (!registerFormRef.value) return;
    await registerFormRef.value.validate();
    
    const res: any = await addUsers({
      account: form.value.account,
      name: form.value.name,
      phone: form.value.phone,
      idcard: form.value.idcard,
      sex: form.value.sex
    });
    
    if(res.code == 200) {
      ElMessage.success("注册成功");
      router.push('/userlogin');
    } else {
      ElMessage.error(res.message || "注册失败");
    }
  } catch (e: any) {
    console.log(e);
    ElMessage.error(e.message || "注册失败");
  }
}
</script>

<template>
  <div class="register-wrapper">
    <div class="register-card">
      <div class="register-header">
        <h1 class="register-title">用户注册</h1>
        <div class="register-subtitle">欢迎使用健康体检系统</div>
      </div>

      <el-form
          ref="registerFormRef"
          :rules="rules"
          :model="form"
          class="register-form"
          @submit.prevent="handleRegister"
      >
        <el-form-item prop="account">
          <el-input
              v-model="form.account"
              placeholder="请输入账号"
              :prefix-icon="Avatar"
              clearable
          />
        </el-form-item>
        <br>
        <el-form-item prop="name">
          <el-input
              v-model="form.name"
              placeholder="请输入姓名"
              :prefix-icon="User"
              clearable
          />
        </el-form-item>
        <br>
        <el-form-item prop="phone">
          <el-input
              v-model="form.phone"
              placeholder="请输入手机号"
              :prefix-icon="Phone"
              clearable
          />
        </el-form-item>
        <br>
        <el-form-item prop="idcard">
          <el-input
              v-model="form.idcard"
              placeholder="请输入身份证号"
              :prefix-icon="Document"
              clearable
          />
        </el-form-item>
        <br>
        <el-form-item prop="sex">
          <el-select
              v-model="form.sex"
              placeholder="请选择性别"
              style="width: 100%;"
          >
            <el-option label="男" value="0" />
            <el-option label="女" value="1" />
          </el-select>
        </el-form-item>
        <br>
        <el-form-item>
          <el-button
              native-type="submit"
              type="primary"
              class="register-btn"
          >
            注 册
          </el-button>
        </el-form-item>
        
        <div class="login-link">
          <span>已有账号？</span>
          <el-link type="primary" @click="router.push('/userlogin')">立即登录</el-link>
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
.register-wrapper {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;

  background: linear-gradient(135deg, #6e8efb, #76fbbe);
  padding: 20px;
}

/* 注册卡片样式 */
.register-card {
  width: 100%;
  max-width: 420px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  padding: 30px 40px;
  transition: all 0.3s ease;
}

.register-card:hover {
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.15);
}

/* 头部样式 */
.register-header {
  margin-bottom: 30px;
  text-align: center;
}

.register-title {
  font-size: 24px;
  color: #303133;
  margin-bottom: 8px;
  font-weight: 500;
}

.register-subtitle {
  font-size: 14px;
  color: #909399;
}

/* 表单样式 */
.register-form {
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
.register-btn {
  width: 100%;
  height: 44px;
  font-size: 16px;
  border-radius: 8px;
  margin-top: 10px;
  background: linear-gradient(90deg, #67c23a, #529b2e);
  border: none;
  transition: all 0.3s;
}

.register-btn:hover {
  opacity: 0.9;
  transform: translateY(-2px);
}

/* 登录链接样式 */
.login-link {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #606266;
}

/* 响应式设计 */
@media (max-width: 480px) {
  .register-card {
    padding: 30px 20px;
  }

  .register-title {
    font-size: 22px;
  }
}
</style>