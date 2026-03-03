import { createRouter, createWebHistory } from 'vue-router'

import LoginView from "@/views/LoginView.vue";
import UserLoginView from "@/views/UserLoginView.vue";
import UserBrowseView from "@/views/UserBrowseView.vue";
import AdminView from "@/views/AdminView.vue";
import UserView from "@/views/UserView.vue";
import MainView from "@/views/MainView.vue";
import RegisterView from "@/views/RegisterView.vue";
import ProjectView from "@/views/ProjectView.vue";
import ItemView from "@/views/ItemView.vue";
import {useAdminStore} from "@/stores/admins.ts";
import DeptView from "@/views/DeptView.vue";
import AlipayView from "@/views/AlipayView.vue";
import ShowView from "@/views/ShowView.vue";

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/login',
      name: 'login',
      component: LoginView,
    },
    {
      path: '/userlogin',
      name: 'userlogin',
      component: UserLoginView,
    },
    {
      path: '/register',
      name: 'register',
      component: RegisterView,
    },
    {
      path: '/',
      name: 'main',
      component: MainView,
      children: [
        {
          path: '',
          name: 'show',
          component: ShowView,
        },
        {
          path: '/user',
          name: 'use',
          component: UserView,
        },
        {
          path: '/admin',
          name: 'admin',
          component: AdminView,
        },
        {
          path: '/project',
          name: 'project',
          component: ProjectView,
        },
        {
          path: '/item',
          name: 'item',
          component: ItemView,
        },
        {
          path: '/dept',
          name: 'dept',
          component: DeptView,
        },
        {
          path: '/pay',
          name: 'pay',
          component: AlipayView,
        }
      ]
    },
    {
      path: '/user-browse',
      name: 'user-browse',
      component: UserBrowseView,
    }
  ]
})

router.beforeEach(async (to:any, from:any, next:any) => {
  const useStore = useAdminStore()
  const list = ['/login', '/register', '/userlogin']
  await useStore.initAdminState()
  if(from.path=='/userlogin'&& to.path=='/user-browse'){
    next()
  }
  if (list.indexOf(to.path) != -1) {
    next()
  } else {
    if (useStore.isLoggedIn) {
      next()
    } else {
      next('/login')
    }
  }
})

export default router
