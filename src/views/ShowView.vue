<script setup lang="ts">
import {Calendar, CaretBottom, CaretTop, Warning} from "@element-plus/icons-vue";
import {ref, onMounted} from "vue";
import {dayjs} from "element-plus";
import * as echarts from 'echarts/core';
import {getUserAgeData} from "@/api/user.ts";
// import type { ECOption } from '@/main';

const value2 = ref(dayjs().add(1, 'month').startOf('month'));
const agePieRef = ref<HTMLDivElement | null>(null);
const amountPieRef = ref<HTMLDivElement | null>(null);
let agePieChart: echarts.ECharts | null = null;
let amountPieChart: echarts.ECharts | null = null;

// 模拟获取用户年龄段数据的接口
const fetchAgeData = async () => {
  // 这里预留接口，实际项目中应该调用后端API
  const res = await getUserAgeData();
  return res.data;
  
  // 模拟数据
  return [
    { name: '18岁以下', value: 1200 },
    { name: '18-30岁', value: 5600 },
    { name: '31-45岁', value: 8900 },
    { name: '46-60岁', value: 4300 },
    { name: '60岁以上', value: 2100 }
  ];
};

// 初始化用户年龄段统计饼图
const initAgePieChart = async () => {
  if (!agePieRef.value) return;
  
  agePieChart = echarts.init(agePieRef.value);
  
  const ageData = await fetchAgeData();
  
  const option: ECOption = {
    title: {
      text: '用户年龄段统计',
      left: 'center'
    },
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'lef  t'
    },
    series: [
      {
        name: '用户年龄段',
        type: 'pie',
        radius: '50%',
        data: ageData,
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  };
  
  agePieChart.setOption(option);
};

// 初始化用户体检成交额统计饼图
const initAmountPieChart = () => {
  if (!amountPieRef.value) return;
  
  amountPieChart = echarts.init(amountPieRef.value);
  
  // 写死的数据
  const amountData = [
    { name: '基础体检', value: 120000 },
    { name: '全面体检', value: 280000 },
    { name: '专项体检', value: 150000 },
    { name: 'VIP体检', value: 350000 }
  ];
  
  const option: ECOption = {
    title: {
      text: '用户体检成交额统计',
      left: 'center'
    },
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: '体检成交额',
        type: 'pie',
        radius: ['40%', '70%'], // 空心饼图
        data: amountData,
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  };
  
  amountPieChart.setOption(option);
};

// 监听窗口大小变化，重新渲染图表
const handleResize = () => {
  agePieChart?.resize();
  amountPieChart?.resize();
};

onMounted(() => {
  initAgePieChart();
  initAmountPieChart();
  window.addEventListener('resize', handleResize);
});

// 组件卸载时销毁图表
import { onUnmounted } from 'vue';
onUnmounted(() => {
  agePieChart?.dispose();
  amountPieChart?.dispose();
  window.removeEventListener('resize', handleResize);
});
</script>

<template>
<div>
  <div class="block text-center">
    <span class="demonstration">欢迎回来，管理员</span>
<!--    <el-carousel height="200px" motion-blur>-->
<!--      <el-carousel-item v-for="item in 4" :key="item">-->
<!--        <h3 class="small justify-center" text="2xl">{{ item }}</h3>-->
<!--      </el-carousel-item>-->
<!--    </el-carousel>-->
    <el-row :gutter="16" class="mt-4">
      <el-col :xs="24" :sm="12" class="mb-5">
        <div class="chart-card">
          <div ref="agePieRef" class="pie-chart"></div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" class="mb-5">
        <div class="chart-card">
          <div ref="amountPieRef" class="pie-chart"></div>
        </div>
      </el-col>
    </el-row>
  </div>
</div>
  <br>
  <el-row :gutter="16">
    <el-col :xs="24" :sm="12" :md="8" class="mb-4">
      <div class="statistic-card">
        <el-statistic :value="985">
          <template #title>
            <div style="display: inline-flex; align-items: center">
              日活跃用户
              <el-tooltip
                  effect="dark"
                  content="Number of users who logged into the product in one day"
                  placement="top"
              >
                <el-icon style="margin-left: 4px" :size="12">
                  <Warning />
                </el-icon>
              </el-tooltip>
            </div>
          </template>
        </el-statistic>
        <div class="statistic-footer">
          <div class="footer-item">
            <span>同比</span>
            <span class="green">
              24%
              <el-icon>
                <CaretTop />
              </el-icon>
            </span>
          </div>
        </div>
      </div>
    </el-col>
    <el-col :xs="24" :sm="12" :md="8" class="mb-4">
      <div class="statistic-card">
        <el-statistic :value="6937">
          <template #title>
            <div style="display: inline-flex; align-items: center">
              月活跃用户
              <el-tooltip
                  effect="dark"
                  content="Number of users who logged into the product in one month"
                  placement="top"
              >
                <el-icon style="margin-left: 4px" :size="12">
                  <Warning />
                </el-icon>
              </el-tooltip>
            </div>
          </template>
        </el-statistic>
        <div class="statistic-footer">
          <div class="footer-item">
            <span>环比</span>
            <span class="red">
              12%
              <el-icon>
                <CaretBottom />
              </el-icon>
            </span>
          </div>
        </div>
      </div>
    </el-col>
<!--    <el-col :xs="24" :sm="12" :md="8" class="mb-4">-->
<!--      <div class="statistic-card">-->
<!--        <el-statistic :value="72000" title="New transactions today">-->
<!--          <template #title>-->
<!--            <div style="display: inline-flex; align-items: center">-->
<!--              New transactions today-->
<!--            </div>-->
<!--          </template>-->
<!--        </el-statistic>-->
<!--        <div class="statistic-footer">-->
<!--          <div class="footer-item">-->
<!--            <span>than yesterday</span>-->
<!--            <span class="green">-->
<!--              16%-->
<!--              <el-icon>-->
<!--                <CaretTop />-->
<!--              </el-icon>-->
<!--            </span>-->
<!--          </div>-->
<!--          <div class="footer-item">-->
<!--            <el-icon :size="14">-->
<!--              <ArrowRight />-->
<!--            </el-icon>-->
<!--          </div>-->
<!--        </div>-->
<!--      </div>-->
<!--    </el-col>-->
    <el-col :xs="24" :sm="12" :md="8" class="text-center mb-4">
      <div class="statistic-card">
      <el-countdown format="DD [days] HH:mm:ss" :value="value2">
        <template #title>
          <div style="display: inline-flex; align-items: center">
            <el-icon style="margin-right: 4px" :size="12">
              <Calendar />
            </el-icon>
            到下个月还有
          </div>
        </template>
      </el-countdown>
      <div class="countdown-footer">{{ value2.format('YYYY-MM-DD') }}</div>
      </div>
    </el-col>
  </el-row>
  

</template>

<style scoped>
.demonstration {
  color: #409eff;
}

.el-carousel__item h3 {
  color: #475669;
  opacity: 0.75;
  line-height: 200px;
  margin: 0;
  text-align: center;
}

.el-carousel__item:nth-child(2n) {
  background-color: #99a9bf;
}

.el-carousel__item:nth-child(2n + 1) {
  background-color: #d3dce6;
}
:global(h2#card-usage ~ .example .example-showcase) {
  background-color: var(--el-fill-color) !important;
}

.el-statistic {
  --el-statistic-content-font-size: 28px;
}

.statistic-card {
  height: 100%;
  padding: 20px;
  border-radius: 20px;
  background: linear-gradient(135deg, #e0e6ff, #def4e8);
  margin-top: 16px;
}

.statistic-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  font-size: 12px;
  color: var(--el-text-color-regular);
  margin-top:50px;
}

.statistic-footer .footer-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.statistic-footer .footer-item span:last-child {
  display: inline-flex;
  align-items: center;
  margin-left: 4px;

}

.green {
  color: var(--el-color-success);
}
.red {
  color: var(--el-color-error);
}
.countdown-footer {
  margin-top: 8px;
}

.chart-card {
  height: 100%;
  border-radius: 40px;
  background: linear-gradient(135deg, #e0e6ff, #def4e8);
}

.pie-chart {
  height: 300px;
  width: 100%;
  background: linear-gradient(135deg, #e7f6ee, #ffe9e0);
  border-radius: 25px;
}

.mb-4 {
  margin-top: 16px;
}

</style>