import request, { toPageData } from '@/utils/request'

// 客房预订接口：reservation（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getReservationList(params) {
  return request({
    url: '/api/demo/reservation/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getReservationOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/reservation/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportReservation(params) {
  return request({
    url: '/api/demo/reservation/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getReservationDetail(id) {
  return request({
    url: `/api/demo/reservation/${id}`,
    method: 'get'
  })
}
export function createReservation(data) {
  return request({
    url: '/api/demo/reservation',
    method: 'post',
    data
  })
}
export function updateReservation(id, data) {
  return request({
    url: '/api/demo/reservation',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteReservation(id) {
  return request({
    url: `/api/demo/reservation/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====