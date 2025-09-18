<script setup lang="ts">
import { ref, onMounted, onUnmounted } from "vue";
import { invoke } from "@tauri-apps/api/core";

const greetMsg = ref("");
const name = ref("");
const error = ref("");
const logs = ref<string[]>([]);

// 添加示例数据用于滚动效果
const sampleData = ref(Array.from({ length: 100 }, (_, i) => ({
  id: i + 1,
  title: `示例项目 ${i + 1}`,
  description: `这是示例项目 ${i + 1} 的详细描述。这是一个较长的描述文本，用于展示页面滚动效果。我们可以在这里添加更多的内容来确保页面有足够的高度来产生滚动条。`
})));

// 添加日志函数
const addLog = (message: string) => {
  const timestamp = new Date().toISOString();
  const logMessage = `[${timestamp}] ${message}`;
  logs.value.push(logMessage);
  console.log(logMessage);

  // 限制日志数量，避免占用过多内存
  if (logs.value.length > 100) {
    logs.value.shift();
  }

  // 强制滚动到底部
  setTimeout(() => {
    const logsElement = document.getElementById('debug-logs');
    if (logsElement) {
      logsElement.scrollTop = logsElement.scrollHeight;
    }
  }, 100);
};

// 添加错误处理
async function greet() {
  try {
    addLog("调用greet函数开始");
    // Learn more about Tauri commands at https://tauri.app/develop/calling-rust/
    greetMsg.value = await invoke("greet", { name: name.value });
    error.value = "";
    addLog("调用greet函数成功");
  } catch (err) {
    error.value = "调用Rust函数时出错: " + err;
    addLog("调用Rust函数时出错: " + err);
    console.error("调用Rust函数时出错:", err);
  }
};

// 电视盒子环境检查
const checkTVEnvironment = () => {
  try {
    // 检查是否为电视环境
    const isTV = /TV|Android TV|Google TV|SmartTV/i.test(navigator.userAgent);
    addLog("是否为电视环境: " + isTV);

    // 检查屏幕方向API
    if (screen.orientation) {
      addLog("屏幕方向: " + screen.orientation.type);
    }

    // 检查触摸支持
    const hasTouch = 'ontouchstart' in window || navigator.maxTouchPoints > 0;
    addLog("是否支持触摸: " + hasTouch);

    // 检查遥控器按键事件支持
    addLog("遥控器支持检查完成");
  } catch (error) {
    addLog("电视环境检查出错: " + error.message);
  }
};

// 添加组件挂载时的调试信息
onMounted(() => {
  addLog("App组件已挂载");
  addLog("用户代理: " + navigator.userAgent);
  addLog("屏幕尺寸: " + screen.width + "x" + screen.height);
  addLog("窗口尺寸: " + window.innerWidth + "x" + window.innerHeight);
  addLog("设备像素比: " + window.devicePixelRatio);

  // 检查是否在Android环境中
  if (typeof window !== 'undefined' && (window as any).android) {
    addLog("检测到Android环境");
  }

  // 检查Vue是否正常工作
  addLog("Vue实例创建成功");

  // 检查DOM是否正常加载
  setTimeout(() => {
    const appElement = document.getElementById('app');
    if (appElement) {
      addLog("DOM元素#app找到，内容长度: " + appElement.innerHTML.length);
    } else {
      addLog("警告: DOM元素#app未找到");
    }
  }, 1000);

  // 电视盒子特定检查
  checkTVEnvironment();
});

onUnmounted(() => {
  addLog("App组件已卸载");
});
</script>

<template>
  <main class="container">
    <h1>Welcome to Tauri + Vue</h1>

    <div class="row">
      <a href="https://vite.dev" target="_blank">
        <img src="/vite.svg" class="logo vite" alt="Vite logo" />
      </a>
      <a href="https://tauri.app" target="_blank">
        <img src="/tauri.svg" class="logo tauri" alt="Tauri logo" />
      </a>
      <a href="https://vuejs.org/" target="_blank">
        <img src="./assets/vue.svg" class="logo vue" alt="Vue logo" />
      </a>
    </div>
    <p>Click on the Tauri, Vite, and Vue logos to learn more.</p>

    <!-- 显示错误信息 -->
    <div v-if="error" class="error">
      {{ error }}
    </div>

    <form class="row" @submit.prevent="greet">
      <input id="greet-input" v-model="name" placeholder="Enter a name..." />
      <button type="submit">Greet11</button>
    </form>
    <p>{{ greetMsg }}</p>

    <!-- 显示日志信息 -->
    <div class="logs" id="debug-logs">
      <h3>调试日志</h3>
      <div class="log-item" v-for="(log, index) in logs" :key="index">
        {{ log }}
      </div>
      <!-- 如果日志为空，显示提示信息 -->
      <div v-if="logs.length === 0" class="log-item">
        等待日志信息...
      </div>
    </div>

    <!-- 添加示例数据列表以产生滚动效果 -->
    <div class="sample-data-list">
      <h2>示例数据列表</h2>
      <div v-for="item in sampleData" :key="item.id" class="sample-item">
        <h3>{{ item.title }}</h3>
        <p>{{ item.description }}</p>
      </div>
    </div>
  </main>
</template>

<style scoped>
.logo.vite:hover {
  filter: drop-shadow(0 0 2em #747bff);
}

.logo.vue:hover {
  filter: drop-shadow(0 0 2em #249b73);
}

.error {
  color: red;
  background-color: #ffe6e6;
  padding: 10px;
  border-radius: 5px;
  margin: 10px 0;
}

.logs {
  margin: 20px 0;
  padding: 10px;
  background-color: #f0f0f0;
  border-radius: 5px;
  max-height: 300px;
  /* 增加高度 */
  overflow-y: auto;
  /* 为电视环境添加特殊样式 */
  font-size: 18px;
  /* 增大字体 */
}

.log-item {
  font-family: monospace;
  font-size: 16px;
  /* 增大字体 */
  margin: 4px 0;
  /* 增加间距 */
  word-break: break-all;
  /* 自动换行 */
}
</style>
<style>
:root {
  font-family: Inter, Avenir, Helvetica, Arial, sans-serif;
  font-size: 16px;
  line-height: 24px;
  font-weight: 400;

  color: #0f0f0f;
  background-color: #f6f6f6;

  font-synthesis: none;
  text-rendering: optimizeLegibility;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  -webkit-text-size-adjust: 100%;
}

.container {
  margin: 0;
  padding-top: 10vh;
  display: flex;
  flex-direction: column;
  justify-content: center;
  text-align: center;
}

.logo {
  height: 6em;
  padding: 1.5em;
  will-change: filter;
  transition: 0.75s;
}

.logo.tauri:hover {
  filter: drop-shadow(0 0 2em #24c8db);
}

.row {
  display: flex;
  justify-content: center;
}

a {
  font-weight: 500;
  color: #646cff;
  text-decoration: inherit;
}

a:hover {
  color: #535bf2;
}

h1 {
  text-align: center;
}

input,
button {
  border-radius: 8px;
  border: 1px solid transparent;
  padding: 0.6em 1.2em;
  font-size: 1em;
  font-weight: 500;
  font-family: inherit;
  color: #0f0f0f;
  background-color: #ffffff;
  transition: border-color 0.25s;
  box-shadow: 0 2px 2px rgba(0, 0, 0, 0.2);
}

button {
  cursor: pointer;
}

button:hover {
  border-color: #396cd8;
}

button:active {
  border-color: #396cd8;
  background-color: #e8e8e8;
}

input,
button {
  outline: none;
}

#greet-input {
  margin-right: 5px;
}

.sample-data-list {
  margin-top: 2rem;
}

.sample-item {
  padding: 1rem;
  margin: 1rem 0;
  border: 1px solid #ccc;
  border-radius: 8px;
  background-color: #f9f9f9;
}

.sample-item h3 {
  margin-top: 0;
}

@media (prefers-color-scheme: dark) {
  :root {
    color: #f6f6f6;
    background-color: #2f2f2f;
  }

  a:hover {
    color: #24c8db;
  }

  input,
  button {
    color: #ffffff;
    background-color: #0f0f0f98;
  }

  button:active {
    background-color: #0f0f0f69;
  }

  .sample-item {
    background-color: #333;
    border-color: #555;
  }
}

/* 电视盒子特殊适配 */
@media screen and (min-width: 1920px) {
  :root {
    font-size: 20px;
  }

  .logs {
    max-height: 400px;
    font-size: 20px;
  }

  .log-item {
    font-size: 18px;
  }
}

/* 电视环境特殊适配 */
@media (orientation: landscape) and (min-height: 1080px) {
  .logs {
    max-height: 500px;
    font-size: 22px;
  }

  .log-item {
    font-size: 20px;
    margin: 6px 0;
  }
}
</style>