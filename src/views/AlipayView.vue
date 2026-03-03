<template>
    <div class="alipay-container">
        <h1>支付宝沙箱支付</h1>
        
        <div class="form-group">
            <el-input style="width: 300px;" placeholder="请输入要支付的金额" v-model="pay.totalAmount">
                <template #prepend>支付金额</template>
            </el-input>
        </div>

        <div class="form-group">
            <el-input style="width: 300px;" placeholder="请输入支付主题" v-model="pay.subject">
                <template #prepend>支付主题</template>
            </el-input>
        </div>

        <el-button type="primary" @click="payHandler" class="pay-button">点击支付</el-button>

        <div v-html="alipayForm" class="alipay-form"></div>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';
import { ElMessage } from 'element-plus';
import request from '@/api/request.ts';

// 支付表单数据
const pay = reactive({
    totalAmount: 100,               //总金额
    subject: "XIAOMI SU7",          //主题
    returnUrl: location.href        //回调地址 , 当前的地址
});

// 调用成功支付表的回调表单
const alipayForm = ref<string | null>(null);

// 支付的接口
async function payHandler() {
    try {
        // 验证输入
        if (!pay.totalAmount || pay.totalAmount <= 0) {
            ElMessage.error('请输入有效的支付金额');
            return;
        }
        
        if (!pay.subject) {
            ElMessage.error('请输入支付主题');
            return;
        }
        
        // 调用后端支付接口
        const res:any = await request({
            url: '/alipay/pay',
            method: 'post',
            data: pay
        });
        
        // 用户跳转到支付宝支付页面或显示支付二维码
        if (res.code == 200) {
            console.log('支付表单:', res.data);
            
            // 创建一个窗口提交支付表单
            const newWin = window.open("", "_blank");
            if (newWin) {
                newWin.document.write(res.data);
                newWin.document.close();
            } else {
                ElMessage.error('无法打开新窗口，请检查浏览器弹窗设置');
            }
        } else {
            ElMessage.error(res.massage || '支付请求失败');
        }
    } catch (error) {
        console.error('支付请求异常:', error);
        ElMessage.error('支付请求异常，请稍后重试');
    }
}
</script>

<style scoped>
.alipay-container {
    max-width: 500px;
    margin: 50px auto;
    padding: 30px;
    border: 1px solid #e6e6e6;
    border-radius: 8px;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

h1 {
    text-align: center;
    color: #1890ff;
    margin-bottom: 30px;
}

.form-group {
    margin-bottom: 20px;
}

.pay-button {
    display: block;
    margin: 20px 0;
}

.alipay-form {
    margin-top: 20px;
}
</style>