import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import zhCn from 'element-plus/es/locale/lang/zh-cn'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import App from './App.vue'
import router from './router'
import store from './store'

const app = createApp(App)
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}
app.use(ElementPlus, { size: 'small', locale: zhCn })
// V6.4 按钮级权限：v-hasPermi="['demo_fee:add']"，命中任一即显示；超管 *:*:* 直通
app.directive('hasPermi', {
  mounted(el, binding) {
    let perms = []
    try { perms = JSON.parse(localStorage.getItem('perms') || '[]') } catch (e) { perms = [] }
    const need = binding.value || []
    const ok = perms.includes('*:*:*') || need.some(p => perms.includes(p)
      || perms.includes(p.replace(/:[^:]*$/, ':*')))
    if (!ok) {
      // Element Plus 固定列会克隆一份表格 DOM，克隆节点挂载时 parentNode 可能不是
      // 原父节点，removeChild 抛 NotFoundError 会中断整表渲染（表现为「暂无数据」）。
      try { el.parentNode && el.parentNode.removeChild(el) } catch (e) { el.style && (el.style.display = 'none') }
    }
  }
})

// 演示系统：启动即自动签发会话，打开页面不需要登录
async function ensureSession() {
  if (localStorage.getItem('token')) return
  const base = import.meta.env.VITE_APP_BASE_API || ''
  try {
    const res = await fetch(base + '/auth/demo-login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: '{}'
    })
    const json = await res.json()
    if (json.code === 200 && json.data && json.data.token) {
      localStorage.setItem('token', json.data.token)
      localStorage.setItem('username', json.data.username || 'admin')
      localStorage.setItem('perms', JSON.stringify(json.data.perms || ['*:*:*']))
    }
  } catch (e) {
    console.warn('[demo] 自动会话签发失败，页面仍可浏览：', e)
  }
}

ensureSession().finally(() => {
  app.use(router)
  app.use(store)
  app.mount('#app')
})
