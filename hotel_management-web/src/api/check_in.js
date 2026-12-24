import request, { toPageData } from '@/utils/request'

// 入住登记单接口：check_in（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCheckInList(params) {
  return request({
    url: '/api/demo/check_in/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getCheckInOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/check_in/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportCheckIn(params) {
  return request({
    url: '/api/demo/check_in/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCheckInDetail(id) {
  return request({
    url: `/api/demo/check_in/${id}`,
    method: 'get'
  })
}
export function createCheckIn(data) {
  return request({
    url: '/api/demo/check_in',
    method: 'post',
    data
  })
}
export function updateCheckIn(id, data) {
  return request({
    url: '/api/demo/check_in',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCheckIn(id) {
  return request({
    url: `/api/demo/check_in/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====