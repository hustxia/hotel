import request, { toPageData } from '@/utils/request'

// 退款单接口：refund（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRefundList(params) {
  return request({
    url: '/api/demo/refund/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getRefundOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/refund/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportRefund(params) {
  return request({
    url: '/api/demo/refund/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRefundDetail(id) {
  return request({
    url: `/api/demo/refund/${id}`,
    method: 'get'
  })
}
export function createRefund(data) {
  return request({
    url: '/api/demo/refund',
    method: 'post',
    data
  })
}
export function updateRefund(id, data) {
  return request({
    url: '/api/demo/refund',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRefund(id) {
  return request({
    url: `/api/demo/refund/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====