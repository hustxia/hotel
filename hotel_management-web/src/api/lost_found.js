import request, { toPageData } from '@/utils/request'

// 失物招领接口：lost_found（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getLostFoundList(params) {
  return request({
    url: '/api/demo/lost_found/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getLostFoundOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/lost_found/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportLostFound(params) {
  return request({
    url: '/api/demo/lost_found/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getLostFoundDetail(id) {
  return request({
    url: `/api/demo/lost_found/${id}`,
    method: 'get'
  })
}
export function createLostFound(data) {
  return request({
    url: '/api/demo/lost_found',
    method: 'post',
    data
  })
}
export function updateLostFound(id, data) {
  return request({
    url: '/api/demo/lost_found',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteLostFound(id) {
  return request({
    url: `/api/demo/lost_found/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====