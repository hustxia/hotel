import request, { toPageData } from '@/utils/request'

// 员工排班接口：shift_schedule（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getShiftScheduleList(params) {
  return request({
    url: '/api/demo/shift_schedule/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getShiftScheduleOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/shift_schedule/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportShiftSchedule(params) {
  return request({
    url: '/api/demo/shift_schedule/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getShiftScheduleDetail(id) {
  return request({
    url: `/api/demo/shift_schedule/${id}`,
    method: 'get'
  })
}
export function createShiftSchedule(data) {
  return request({
    url: '/api/demo/shift_schedule',
    method: 'post',
    data
  })
}
export function updateShiftSchedule(id, data) {
  return request({
    url: '/api/demo/shift_schedule',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteShiftSchedule(id) {
  return request({
    url: `/api/demo/shift_schedule/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====