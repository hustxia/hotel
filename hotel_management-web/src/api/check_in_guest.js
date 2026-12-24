import request, { toPageData } from '@/utils/request'

// 同住人登记接口：check_in_guest（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCheckInGuestList(params) {
  return request({
    url: '/api/demo/check_in_guest/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getCheckInGuestOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/check_in_guest/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportCheckInGuest(params) {
  return request({
    url: '/api/demo/check_in_guest/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCheckInGuestDetail(id) {
  return request({
    url: `/api/demo/check_in_guest/${id}`,
    method: 'get'
  })
}
export function createCheckInGuest(data) {
  return request({
    url: '/api/demo/check_in_guest',
    method: 'post',
    data
  })
}
export function updateCheckInGuest(id, data) {
  return request({
    url: '/api/demo/check_in_guest',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCheckInGuest(id) {
  return request({
    url: `/api/demo/check_in_guest/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====