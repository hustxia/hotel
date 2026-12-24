<template>
  <div class="login-page">
    <section class="brand-side">
      <div class="brand-top">
        <img class="brand-mark" src="/branding/qiyun-hotel-symbol-reverse.svg" alt="栖云酒店标识" />
        <div class="brand-name">
          <strong>栖云酒店</strong>
          <span>QIYUN HOTEL</span>
        </div>
      </div>

      <div class="brand-story">
        <p class="eyebrow">HOSPITALITY OPERATIONS</p>
        <h1>把每一次入住<br />都照顾得恰到好处</h1>
        <p class="lead">从预订、接待到收银与房务，让前台少一点重复录入，让管理多一分实时清晰。</p>
        <div class="brand-rule"></div>
        <div class="highlights">
          <div><span>01</span> 实时房态与经营指标同屏掌握</div>
          <div><span>02</span> 预订到结账的业务链路一体贯通</div>
          <div><span>03</span> 角色权限与操作留痕清晰可控</div>
        </div>
      </div>

      <div class="brand-foot">
        <span>栖于云间 · 安心归处</span>
        <span>QIYUN HOTEL MANAGEMENT</span>
      </div>
      <div class="arch-line" aria-hidden="true"></div>
    </section>

    <section class="form-side">
      <div class="form-wrap">
        <div class="form-head">
          <img class="form-mark" src="/branding/qiyun-hotel-symbol.svg" alt="" />
          <div>
            <h2>欢迎回来</h2>
            <p>登录栖云酒店管理系统</p>
          </div>
        </div>

        <el-form class="login-form" @submit.prevent="doLogin">
          <el-form-item>
            <label>员工账号</label>
            <el-input v-model="form.username" size="large" placeholder="请输入用户名" autocomplete="username" clearable>
              <template #prefix><el-icon><User /></el-icon></template>
            </el-input>
          </el-form-item>
          <el-form-item>
            <label>登录密码</label>
            <el-input v-model="form.password" size="large" type="password" placeholder="请输入密码" show-password autocomplete="current-password">
              <template #prefix><el-icon><Lock /></el-icon></template>
            </el-input>
          </el-form-item>
          <el-form-item>
            <label>计算验证码</label>
            <div class="captcha-row">
              <el-input v-model="form.captchaAnswer" size="large" placeholder="请输入右侧计算结果" @keyup.enter="doLogin">
                <template #prefix><el-icon><Key /></el-icon></template>
              </el-input>
              <button type="button" class="captcha-box" title="点击刷新验证码" @click="loadCaptcha">
                <img v-if="captchaImage" :src="captchaImage" alt="验证码" />
              </button>
            </div>
          </el-form-item>
          <el-button class="submit-btn" type="primary" size="large" native-type="submit" :loading="loading">
            {{ loading ? '正在验证身份…' : '登 录 系 统' }}
          </el-button>
        </el-form>

        <div class="form-foot">
          <span>演示账号：admin / admin123</span>
          <button type="button" class="text-link" @click="quickDemo">免输验证码进入</button>
        </div>
      </div>
      <p class="copyright">© 2026 栖云酒店 · 酒店业务管理原型</p>
    </section>
  </div>
</template>

<script>
import request from '@/utils/request'

export default {
  name: 'Login',
  data() {
    return {
      form: { username: 'admin', password: '', captchaId: '', captchaAnswer: '' },
      captchaImage: '',
      loading: false
    }
  },
  created() {
    this.loadCaptcha()
  },
  methods: {
    async loadCaptcha() {
      try {
        const res = await request.get('/auth/captcha')
        this.captchaImage = res.data.image
        this.form.captchaId = res.data.captchaId
        this.form.captchaAnswer = ''
      } catch (e) {
        this.$message.error('验证码加载失败，请检查后端服务')
      }
    },
    saveSession(data) {
      localStorage.setItem('token', data.token)
      localStorage.setItem('username', data.username || this.form.username)
      localStorage.setItem('perms', JSON.stringify(data.perms || ['*:*:*']))
      this.$router.push('/home')
    },
    async doLogin() {
      if (!this.form.username || !this.form.password) {
        this.$message.warning('请输入员工账号和密码')
        return
      }
      if (!this.form.captchaAnswer) {
        this.$message.warning('请输入验证码计算结果')
        return
      }
      this.loading = true
      try {
        const res = await request.post('/auth/login', this.form)
        this.saveSession(res.data)
      } catch (e) {
        this.loadCaptcha()
      } finally {
        this.loading = false
      }
    },
    async quickDemo() {
      this.loading = true
      try {
        const res = await request.post('/auth/demo-login', {})
        this.saveSession(res.data)
      } catch (e) {
        this.$message.error('演示会话签发失败，请稍后重试')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.login-page { min-height: 100vh; display: grid; grid-template-columns: minmax(420px, 1.05fr) minmax(420px, .95fr); background: #F7F4EE; }
.brand-side { position: relative; overflow: hidden; background: #176B5B; color: #F7F4EE; padding: clamp(32px, 5vw, 72px); display: flex; flex-direction: column; justify-content: space-between; }
.brand-top { display: flex; align-items: center; gap: 16px; position: relative; z-index: 2; }
.brand-mark { width: 56px; height: 56px; }
.brand-name { display: flex; flex-direction: column; gap: 2px; }
.brand-name strong { font-family: 'Noto Serif SC','Source Han Serif SC','Songti SC',serif; font-size: 24px; font-weight: 600; letter-spacing: 4px; }
.brand-name span { font-size: 10px; letter-spacing: 4px; color: #D8BD84; }
.brand-story { position: relative; z-index: 2; max-width: 520px; margin: 40px 0; }
.eyebrow { font-size: 11px; letter-spacing: 4px; color: #D8BD84; margin: 0 0 18px; }
.brand-story h1 { font-family: 'Noto Serif SC','Source Han Serif SC','Songti SC',serif; font-size: clamp(32px, 3.2vw, 48px); font-weight: 600; line-height: 1.35; letter-spacing: 2px; margin: 0; }
.lead { font-size: 15px; line-height: 1.9; color: rgba(247,244,238,.82); margin: 22px 0 0; }
.brand-rule { width: 64px; height: 2px; background: #D8BD84; margin: 32px 0 24px; }
.highlights { display: flex; flex-direction: column; gap: 14px; font-size: 13px; color: rgba(247,244,238,.9); }
.highlights span { display: inline-block; width: 32px; color: #D8BD84; font-size: 11px; letter-spacing: 1px; }
.brand-foot { position: relative; z-index: 2; display: flex; justify-content: space-between; gap: 16px; font-size: 11px; letter-spacing: 2px; color: rgba(247,244,238,.62); }
.arch-line { position: absolute; width: 520px; height: 520px; right: -190px; top: 12%; border: 1px solid rgba(216,189,132,.28); border-radius: 50%; pointer-events: none; }
.arch-line::after { content: ''; position: absolute; inset: 64px; border: 1px solid rgba(216,189,132,.18); border-radius: 50%; }
.form-side { display: flex; flex-direction: column; align-items: center; justify-content: center; padding: 40px 24px; position: relative; }
.form-wrap { width: 100%; max-width: 382px; }
.form-head { display: flex; align-items: center; gap: 14px; margin-bottom: 34px; }
.form-mark { width: 46px; height: 46px; }
.form-head h2 { font-family: 'Noto Serif SC','Source Han Serif SC','Songti SC',serif; font-size: 26px; font-weight: 600; letter-spacing: 2px; color: #176B5B; margin: 0; }
.form-head p { font-size: 12px; color: #7A837D; margin: 4px 0 0; letter-spacing: 1px; }
.login-form :deep(.el-form-item) { margin-bottom: 22px; }
.login-form label { display: block; font-size: 12px; font-weight: 500; color: #3E4C46; margin-bottom: 8px; letter-spacing: 1px; }
.login-form :deep(.el-input__wrapper) { background: #FFFFFF; box-shadow: 0 0 0 1px #DCE3DE inset; border-radius: 8px; padding: 4px 12px; }
.login-form :deep(.el-input__wrapper:hover), .login-form :deep(.el-input__wrapper.is-focus) { box-shadow: 0 0 0 1px #176B5B inset; }
.login-form :deep(.el-input__inner) { color: #1F2D27; height: 40px; }
.captcha-row { display: flex; gap: 10px; width: 100%; }
.captcha-row .el-input { flex: 1; }
.captcha-box { width: 128px; height: 48px; border: 1px solid #DCE3DE; border-radius: 8px; background: #FFFFFF; overflow: hidden; cursor: pointer; padding: 0; }
.captcha-box img { width: 100%; height: 100%; object-fit: cover; display: block; }
.submit-btn { width: 100%; height: 48px; background: #176B5B; border-color: #176B5B; border-radius: 8px; font-size: 15px; letter-spacing: 3px; margin-top: 4px; }
.submit-btn:hover { background: #115648; border-color: #115648; }
.form-foot { display: flex; justify-content: space-between; align-items: center; margin-top: 20px; font-size: 12px; color: #7A837D; }
.text-link { border: 0; background: none; color: #176B5B; cursor: pointer; font-size: 12px; padding: 0; }
.text-link:hover { text-decoration: underline; }
.copyright { position: absolute; bottom: 24px; font-size: 11px; color: #A3AAA5; letter-spacing: .5px; }
@media (max-width: 900px) {
  .login-page { grid-template-columns: 1fr; }
  .brand-side { min-height: 250px; padding: 28px; }
  .brand-story { margin: 24px 0; }
  .brand-story h1 { font-size: 28px; }
  .lead, .highlights, .arch-line { display: none; }
  .copyright { position: static; margin-top: 28px; }
}
</style>
