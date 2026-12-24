import request, { toPageData } from '@/utils/request'

// 账单消费明细接口：bill_item（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getBillItemList(params) {
  return request({
    url: '/api/demo/bill_item/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getBillItemOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/bill_item/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportBillItem(params) {
  return request({
    url: '/api/demo/bill_item/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getBillItemDetail(id) {
  return request({
    url: `/api/demo/bill_item/${id}`,
    method: 'get'
  })
}
export function createBillItem(data) {
  return request({
    url: '/api/demo/bill_item',
    method: 'post',
    data
  })
}
export function updateBillItem(id, data) {
  return request({
    url: '/api/demo/bill_item',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteBillItem(id) {
  return request({
    url: `/api/demo/bill_item/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====