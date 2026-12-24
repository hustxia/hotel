<template>
  <div class="home">
    <div class="head">
      <div>
        <h2>今日营业概览</h2>
        <p class="sub">云栖国际酒店 · {{ today }} · 数据来自营业日报与实时房态</p>
      </div>
      <div class="head-actions">
        <el-button size="small" @click="loadAll" :loading="loading">刷新</el-button>
        <el-button size="small" type="primary" @click="go('hotel/room/list')">房态管理</el-button>
        <el-button size="small" @click="go('frontdesk/check_in/list')">在住接待</el-button>
      </div>
    </div>

    <div class="cards">
      <div class="card" v-for="c in cards" :key="c.label">
        <div class="card-label">{{ c.label }}</div>
        <div class="card-value">{{ c.value }}<span class="unit">{{ c.unit }}</span></div>
        <div class="card-extra">{{ c.extra }}</div>
      </div>
    </div>

    <div class="grid">
      <el-card shadow="never" class="panel">
        <template #header>
          <div class="panel-head">
            <span>实时房态分布</span>
            <span class="muted">共 {{ rooms.length }} 间客房</span>
          </div>
        </template>
        <div class="status-list">
          <div class="status-row" v-for="s in roomStatusList" :key="s.label">
            <span class="status-name">{{ s.label }}</span>
            <div class="status-bar">
              <div class="status-fill" :style="{ width: s.percent + '%', background: s.color }"></div>
            </div>
            <span class="status-count">{{ s.count }} 间 / {{ s.percent }}%</span>
          </div>
        </div>
      </el-card>

      <el-card shadow="never" class="panel">
        <template #header>
          <div class="panel-head">
            <span>近 7 日出租率与营收</span>
            <span class="muted">ADR 均价 {{ latest.adr || 0 }} 元</span>
          </div>
        </template>
        <div class="trend">
          <div class="trend-col" v-for="d in trend" :key="d.date">
            <div class="trend-bar-wrap">
              <div class="trend-bar" :style="{ height: d.occHeight + '%' }" :title="d.date + ' 出租率 ' + d.occupancy + '%'"></div>
            </div>
            <div class="trend-occ">{{ d.occupancy }}%</div>
            <div class="trend-date">{{ d.short }}</div>
          </div>
        </div>
        <div class="trend-legend">柱高表示出租率，最新一日房费收入 {{ latest.roomRevenue || 0 }} 元</div>
      </el-card>
    </div>

    <div class="grid">
      <el-card shadow="never" class="panel">
        <template #header>
          <div class="panel-head">
            <span>在住客人</span>
            <span class="muted">{{ inHouse.length }} 间在住</span>
          </div>
        </template>
        <el-table :data="inHouse" size="small" height="260" v-loading="loading">
          <el-table-column prop="checkinNo" label="入住单号" width="140" />
          <el-table-column label="房号" width="90">
            <template #default="{ row }">{{ roomNo(row.roomId) }}</template>
          </el-table-column>
          <el-table-column label="客人" width="100">
            <template #default="{ row }">{{ guestName(row.guestId) }}</template>
          </el-table-column>
          <el-table-column prop="arriveTime" label="入住时间" min-width="150" />
          <el-table-column label="房价" width="90">
            <template #default="{ row }">{{ row.dailyPrice }} 元</template>
          </el-table-column>
        </el-table>
      </el-card>

      <el-card shadow="never" class="panel">
        <template #header>
          <div class="panel-head">
            <span>今日预抵与待办</span>
            <span class="muted">待结账 {{ pendingBills.length }} 单</span>
          </div>
        </template>
        <el-table :data="arrivals" size="small" height="260" v-loading="loading">
          <el-table-column prop="reservationNo" label="预订号" width="140" />
          <el-table-column label="客人" width="100">
            <template #default="{ row }">{{ guestName(row.guestId) }}</template>
          </el-table-column>
          <el-table-column label="房型" width="120">
            <template #default="{ row }">{{ roomTypeName(row.roomTypeId) }}</template>
          </el-table-column>
          <el-table-column label="预抵日期" width="110">
            <template #default="{ row }">{{ row.arriveDate }}</template>
          </el-table-column>
          <el-table-column label="状态" width="90">
            <template #default="{ row }">
              <el-tag size="small" :type="row.reserveStatus === '2' ? 'success' : 'warning'">
                {{ row.reserveStatus === '2' ? '已确认' : '待确认' }}
              </el-tag>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>
  </div>
</template>

<script>
import request from '@/utils/request'

const ROOM_STATUS = {
  1: { label: '空净可售', color: '#67c23a' },
  2: { label: '已住', color: '#409eff' },
  3: { label: '待清洁', color: '#e6a23c' },
  4: { label: '维修中', color: '#f56c6c' },
  5: { label: '自用房', color: '#909399' }
}

export default {
  name: 'Home',
  data() {
    return {
      loading: false,
      today: '',
      rooms: [],
      roomTypes: [],
      guests: [],
      reports: [],
      checkIns: [],
      reservations: [],
      bills: []
    }
  },
  computed: {
    latest() {
      const sorted = [...this.reports].sort((a, b) => String(a.reportDate).localeCompare(String(b.reportDate)))
      const last = sorted[sorted.length - 1] || {}
      return {
        occupancy: last.occupancyRate || 0,
        roomRevenue: last.roomRevenue || 0,
        totalRevenue: last.totalRevenue || 0,
        adr: last.adr || 0,
        revpar: last.revpar || 0,
        arrivals: last.guestArrivals || 0,
        departures: last.guestDepartures || 0,
        roomSold: last.roomSold || 0
      }
    },
    cards() {
      const l = this.latest
      return [
        { label: '出租率', value: l.occupancy, unit: '%', extra: `已售 ${l.roomSold} 间 / 到店 ${l.arrivals} 人` },
        { label: '房费收入', value: l.roomRevenue, unit: '元', extra: `ADR ${l.adr} 元 · RevPAR ${l.revpar} 元` },
        { label: '营业总收入', value: l.totalRevenue, unit: '元', extra: `含餐饮、迷你吧等非房费收入` },
        { label: '在住 / 待结账', value: `${this.inHouse.length} / ${this.pendingBills.length}`, unit: '', extra: `今日离店 ${l.departures} 人` }
      ]
    },
    roomStatusList() {
      const total = this.rooms.length || 1
      return Object.keys(ROOM_STATUS).map(k => {
        const count = this.rooms.filter(r => String(r.roomStatus) === k).length
        return {
          label: ROOM_STATUS[k].label,
          color: ROOM_STATUS[k].color,
          count,
          percent: Math.round(count / total * 100)
        }
      })
    },
    trend() {
      const sorted = [...this.reports].sort((a, b) => String(a.reportDate).localeCompare(String(b.reportDate))).slice(-7)
      return sorted.map(r => {
        const occ = Number(r.occupancyRate || 0)
        return {
          date: r.reportDate,
          short: String(r.reportDate).slice(5),
          occupancy: occ,
          occHeight: Math.max(6, Math.min(100, occ))
        }
      })
    },
    inHouse() {
      return this.checkIns.filter(c => String(c.checkinStatus) === '1')
    },
    pendingBills() {
      return this.bills.filter(b => String(b.billStatus) === '1' || String(b.billStatus) === '3')
    },
    arrivals() {
      return this.reservations
        .filter(r => String(r.arriveDate) >= this.today && ['1', '2'].includes(String(r.reserveStatus)))
        .sort((a, b) => String(a.arriveDate).localeCompare(String(b.arriveDate)))
    }
  },
  created() {
    const d = new Date()
    this.today = `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
    this.loadAll()
  },
  methods: {
    go(path) {
      this.$router.push('/hotel_management/' + path)
    },
    roomNo(id) {
      const hit = this.rooms.find(r => r.id === id)
      return hit ? hit.roomNo : '-'
    },
    guestName(id) {
      const hit = this.guests.find(g => g.id === id)
      return hit ? hit.guestName : '-'
    },
    roomTypeName(id) {
      const hit = this.roomTypes.find(t => t.id === id)
      return hit ? hit.typeName : '-'
    },
    async page(url, size) {
      const res = await request({ url, method: 'post', data: { pageNum: 1, pageSize: size } })
      return (res && res.data && res.data.records) || []
    },
    async loadAll() {
      this.loading = true
      try {
        const [rooms, roomTypes, guests, reports, checkIns, reservations, bills] = await Promise.all([
          this.page('/room/page', 200),
          this.page('/room_type/page', 100),
          this.page('/guest/page', 200),
          this.page('/daily_report/page', 14),
          this.page('/check_in/page', 200),
          this.page('/reservation/page', 200),
          this.page('/bill/page', 200)
        ])
        this.rooms = rooms
        this.roomTypes = roomTypes
        this.guests = guests
        this.reports = reports
        this.checkIns = checkIns
        this.reservations = reservations
        this.bills = bills
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.home {
  padding: 8px 4px 24px;
}
.head {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  margin-bottom: 16px;
}
.head h2 {
  margin: 0;
  font-size: 20px;
  color: #1f2d3d;
}
.sub {
  margin: 6px 0 0;
  font-size: 13px;
  color: #909399;
}
.head-actions {
  display: flex;
  gap: 8px;
}
.cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
}
.card {
  background: #fff;
  border: 1px solid #ebeef5;
  border-radius: 8px;
  padding: 16px 18px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.03);
}
.card-label {
  font-size: 13px;
  color: #909399;
}
.card-value {
  margin-top: 8px;
  font-size: 26px;
  font-weight: 600;
  color: #1f2d3d;
}
.card-value .unit {
  margin-left: 4px;
  font-size: 13px;
  font-weight: 400;
  color: #909399;
}
.card-extra {
  margin-top: 6px;
  font-size: 12px;
  color: #a8abb2;
}
.grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
  margin-top: 16px;
}
.panel-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 14px;
  color: #303133;
}
.muted {
  font-size: 12px;
  color: #909399;
}
.status-list {
  padding: 4px 0;
}
.status-row {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 14px;
}
.status-name {
  width: 80px;
  font-size: 13px;
  color: #606266;
}
.status-bar {
  flex: 1;
  height: 10px;
  background: #f2f3f5;
  border-radius: 5px;
  overflow: hidden;
}
.status-fill {
  height: 100%;
  border-radius: 5px;
  transition: width 0.4s ease;
}
.status-count {
  width: 110px;
  text-align: right;
  font-size: 12px;
  color: #909399;
}
.trend {
  display: flex;
  align-items: flex-end;
  gap: 12px;
  height: 190px;
  padding-top: 8px;
}
.trend-col {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  height: 100%;
}
.trend-bar-wrap {
  flex: 1;
  width: 100%;
  display: flex;
  align-items: flex-end;
}
.trend-bar {
  width: 100%;
  border-radius: 4px 4px 0 0;
  background: linear-gradient(180deg, #79bbff, #409eff);
  transition: height 0.4s ease;
}
.trend-occ {
  margin-top: 6px;
  font-size: 12px;
  color: #409eff;
}
.trend-date {
  font-size: 12px;
  color: #909399;
}
.trend-legend {
  margin-top: 8px;
  font-size: 12px;
  color: #a8abb2;
}
@media (max-width: 1200px) {
  .cards {
    grid-template-columns: repeat(2, 1fr);
  }
  .grid {
    grid-template-columns: 1fr;
  }
}
</style>
