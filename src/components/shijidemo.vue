<script setup lang="ts">
import {ref} from "vue";
const msg='这是一个用户名'
const baidu='https://www.baidu.com/index.php?tn=75144485_1_dg&ch=9'
let account=''
let flag=true
function handle(){
  alert(11)
}
const list=[1,2,3,4,5]
</script>

<template>
<div>
  <div>
    展示内容：{{ msg }}
  </div>
  <a :href=baidu>去百度</a>
  <br>
  <input type="text" v-model="account" placeholder="输入账号">
  <hr>
  <div v-show="flag">v-show展示的内容</div>
  <br>
  <button @click="handle"> 点击弹窗</button>
  <br>
  <div v-for="item in list">
    {{item}}
  </div>
</div>
</template>

<style scoped>

</style>