import request, { toPageData } from '@/utils/request'

// 营业日报接口：daily_report（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getDailyReportList(params) {
  return request({
    url: '/api/demo/daily_report/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportDailyReport(params) {
  return request({
    url: '/api/demo/daily_report/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getDailyReportDetail(id) {
  return request({
    url: `/api/demo/daily_report/${id}`,
    method: 'get'
  })
}
export function createDailyReport(data) {
  return request({
    url: '/api/demo/daily_report',
    method: 'post',
    data
  })
}
export function updateDailyReport(id, data) {
  return request({
    url: '/api/demo/daily_report',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteDailyReport(id) {
  return request({
    url: `/api/demo/daily_report/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====