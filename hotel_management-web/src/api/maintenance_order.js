import request, { toPageData } from '@/utils/request'

// 维修工单接口：maintenance_order（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getMaintenanceOrderList(params) {
  return request({
    url: '/api/demo/maintenance_order/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getMaintenanceOrderOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/maintenance_order/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportMaintenanceOrder(params) {
  return request({
    url: '/api/demo/maintenance_order/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getMaintenanceOrderDetail(id) {
  return request({
    url: `/api/demo/maintenance_order/${id}`,
    method: 'get'
  })
}
export function createMaintenanceOrder(data) {
  return request({
    url: '/api/demo/maintenance_order',
    method: 'post',
    data
  })
}
export function updateMaintenanceOrder(id, data) {
  return request({
    url: '/api/demo/maintenance_order',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteMaintenanceOrder(id) {
  return request({
    url: `/api/demo/maintenance_order/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====