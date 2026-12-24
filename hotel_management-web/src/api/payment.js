import request, { toPageData } from '@/utils/request'

// 收款单接口：payment（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getPaymentList(params) {
  return request({
    url: '/api/demo/payment/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getPaymentOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/payment/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportPayment(params) {
  return request({
    url: '/api/demo/payment/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getPaymentDetail(id) {
  return request({
    url: `/api/demo/payment/${id}`,
    method: 'get'
  })
}
export function createPayment(data) {
  return request({
    url: '/api/demo/payment',
    method: 'post',
    data
  })
}
export function updatePayment(id, data) {
  return request({
    url: '/api/demo/payment',
    method: 'put',
    data: { ...data, id }
  })
}
export function deletePayment(id) {
  return request({
    url: `/api/demo/payment/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====