<script setup lang="ts">
import { House, User, Menu, Document, Setting, Avatar, UserFilled, SwitchButton } from '@element-plus/icons-vue'
import router from "@/router";
import {useAdminStore} from "@/stores/admins.ts";
import {ref} from "vue";
let dialoglogout =ref(false)
function handleUserCommand (command: string) {
  //编辑点击不同的按钮进行不同的操作
  if(command=='profile'){
    router.push('/profile')

  }if(command=='logout'){
    //清空store数据
    dialoglogout.value=true

  }if(command=='user-browse'){
    //跳转到用户浏览界面
    router.push('/user-browse')

  }
}
function logout(){
  adminStore.adminLogout()
  router.push('/login')
}
const adminStore = useAdminStore()
</script>
<template>
  <el-container >
    <el-header class="app-el-header">
      <div class="header-content">
        <h1 class="logo" @click="$router.push('/')">
          <el-icon size="20" class="logo-icon"><Heart/></el-icon>
          健康体检系统
        </h1>
        <div class="nav">
          <el-dropdown  @command="handleUserCommand">
            <el-avatar :size="40" >
              <el-icon><Avatar /></el-icon>
            </el-avatar>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile"><el-icon><User /></el-icon>个人中心</el-dropdown-item>
                <el-dropdown-item command="user-browse"><el-icon><UserFilled /></el-icon>返回用户浏览界面</el-dropdown-item>
                <el-dropdown-item command="logout"><el-icon><SwitchButton /></el-icon>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </el-header>
    <el-container style="height: 100vh">
    <el-aside width="200px" >
      <el-menu
          active-text-color="#ffd04b"
          background-color="#545c64"
          class="el-menu-vertical-demo"
          :default-active="$route.path"
          text-color="#fff"
          @open="handleOpen"
          @close="handleClose"
          router>
        <el-sub-menu index="1">
          <template #title>
            <el-icon><House /></el-icon>
            <span>人员管理</span>
          </template>
            <el-menu-item index="/user">
              <el-icon><User /></el-icon>用户管理</el-menu-item>
            <el-menu-item index="/admin"><el-icon><Key /></el-icon>管理员管理</el-menu-item>
            <el-menu-item index="/dept"><el-icon><More /></el-icon>科室管理</el-menu-item>
<!--          <el-sub-menu index="1-4">-->
<!--            <template #title>细项管理</template>-->
<!--            <el-menu-item index="1-4-1">item one</el-menu-item>-->
<!--          </el-sub-menu>-->
        </el-sub-menu>
        <el-sub-menu index="2">
          <template #title>
            <el-icon><Folder /></el-icon>
            <span>项目管理</span>
          </template>
          <el-menu-item index="/project">
            <el-icon><FolderOpened /></el-icon>项目管理</el-menu-item>
          <el-menu-item index="/item"><el-icon><Files /></el-icon>细项管理</el-menu-item>
        </el-sub-menu>
        <el-menu-item index="3" disabled>
          <el-icon><CopyDocument /></el-icon>
          <span>套餐管理</span>
        </el-menu-item>
        <el-menu-item index="4" disabled>
          <el-icon><document /></el-icon>
          <span>订单管理</span>
        </el-menu-item>
        <el-menu-item index="/pay">
          <el-icon><Shop /></el-icon>
          <span>充值</span>
        </el-menu-item>
        <el-menu-item index="5" disabled>
          <el-icon><setting /></el-icon>
          <span>设置</span>
        </el-menu-item>
      </el-menu>

    </el-aside>
    <el-container >

      <el-main>
        <router-view ></router-view>
      </el-main>
      <el-footer class="app-el-footer"><div class="footer-container">
        <!-- 左侧：系统标识 + 技术栈 -->
        <div class="footer-left">
          <div class="system-name">健康体检系统（期末实训项目）</div>
          <div class="tech-stack">
            <el-icon size="14"><Monitor /></el-icon> 后端：Spring Boot
            <span class="separator">|</span>
            <el-icon size="14"><MonitorPhone /></el-icon> 前端：Vue3 + Element Plus
          </div>
        </div>

        <!-- 右侧：联系信息 + 健康小贴士 + 版权 -->
        <div class="footer-right">
          <div class="contact-info">
            <el-icon size="14"><Phone /></el-icon> 模拟客服：400-820-8820
            <span class="separator">|</span>
            <el-icon size="14"><Message /></el-icon> 健康小贴士：定期体检，守护身心安康
          </div>
          <div class="copyright">
            <el-icon size="14"><Copyright /></el-icon>
            Copyright © 2026 实训项目组. 仅供实训学习使用，支付宝沙箱支付不涉及真实资金交易。
          </div>
        </div>
      </div></el-footer>
    </el-container>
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

<style>
.app-el-header {
  background-color: #ffffff; /* 纯白背景，简洁干净 */
  border-bottom: 1px solid #e2e8f0; /* 底部浅边框，和 footer 顶部边框呼应 */
  padding: 0 !important; /* 覆盖 el-header 默认内边距，自定义间距 */
  height: 60px !important; /* 固定高度，适配后台系统常见尺寸 */
  line-height: 60px; /* 文字垂直居中 */
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05); /* 轻微阴影，提升层次感 */
}

/* 内部容器：限制最大宽度，左侧对齐 */
.header-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
  display: flex;
  align-items: center;
}

/* 左侧 logo 核心样式（只动这里） */
.logo {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #2563eb; /* 主题蓝色，突出品牌感 */
  cursor: pointer; /* 鼠标悬停变手型，提示可点击跳转 */
  display: flex;
  align-items: center;
  gap: 8px; /* 图标与文字间距 */
  transition: all 0.3s ease;
}

/* 图标样式 */
.logo-icon {
  color: #ef4444; /* 爱心用红色，贴合健康体检主题 */
}

/* 鼠标悬停效果（可选） */
.logo:hover {
  color: #1d4ed8; /* 加深蓝色，增强交互反馈 */
  transform: scale(1.02); /* 轻微放大，提升体验 */
}

/* 响应式适配：小屏幕下缩小字体 */
@media (max-width: 768px) {
  .logo {
    font-size: 16px;
  }
  .logo-icon {
    size: 18px;
  }
}
.el-header, .el-footer {
  background-color: #B3C0D1;
  color: #333;

}

.el-aside {
  background-color: #D3DCE6;
  color: #333;
  height: 100vh;
}

.el-main {
  background-color: #E9EEF3;
  color: #333;

}

body > .el-container {
  margin-bottom: 40px;
}

.el-container:nth-child(5) .el-aside,
.el-container:nth-child(6) .el-aside {

}

.el-container:nth-child(7) .el-aside {
}
.el-menu-vertical-demo {
  height: 100vh;
  min-width: 200px;
}
.header {
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  padding: 0;
  z-index: 100;
}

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
.app-el-footer {
  background-color: #f8fafc; /* 浅灰背景，与Element Plus风格兼容 */
  border-top: 1px solid #e2e8f0; /* 顶部浅边框，增加层次感 */
  color: #64748b; /* 正文浅灰蓝，提升可读性 */
  font-size: 12px; /* 小号字体，不抢占视觉焦点 */
  padding: 16px 0 !important; /* 覆盖 el-footer 默认内边距，优化上下间距 */
  margin: 0;
}

/* 内部容器：居中对齐，限制最大宽度，Flex布局实现左右分栏 */
.footer-container {
  max-width: 1200px; /* 限制宽屏下内容拉伸，保持整洁 */
  margin: 0 auto; /* 水平居中 */
  padding: 0 24px; /* 左右内边距，适配小屏幕 */
  display: flex;
  justify-content: space-between; /* 大屏左右分栏 */
  align-items: flex-start;
  flex-wrap: wrap; /* 小屏幕自动换行，响应式适配 */
  gap: 16px; /* 换行后上下部分间距 */
}

/* 左侧内容：垂直排列，突出系统名称 */
.footer-left {
  display: flex;
  flex-direction: column;
  gap: 8px; /* 行间距，提升呼吸感 */
}

/* 系统名称样式：加粗，稍深颜色，突出标识 */
.system-name {
  font-weight: 500;
  color: #334155; /* 稍深文字色，区分于辅助信息 */
  font-size: 13px;
}

/* 技术栈样式：图标与文字垂直对齐，柔和配色 */
.tech-stack {
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 右侧内容：垂直排列，大屏右对齐，小屏居中 */
.footer-right {
  display: flex;
  flex-direction: column;
  gap: 8px;
  text-align: right;
}

/* 联系信息与版权：统一排版，大屏右对齐 */
.contact-info, .copyright {
  display: flex;
  align-items: center;
  gap: 4px;
  flex-wrap: wrap;
  justify-content: flex-end;
}

/* 分隔符：柔和浅灰，避免生硬 */
.separator {
  margin: 0 8px;
  color: #cbd5e1;
}

/* 响应式适配：小屏幕（768px以下）调整布局 */
@media (max-width: 768px) {
  .footer-container {
    flex-direction: column;
    align-items: center;
    text-align: center;
  }

  .footer-right {
    text-align: center;
  }

  .contact-info, .copyright {
    justify-content: center;
  }
}

/* 轻微hover过渡：提升交互感，不夸张 */
.app-el-footer:hover {
  background-color: #f1f5f9;
  transition: background-color 0.3s ease-in-out;
}
</style>