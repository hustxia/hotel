import request, { toPageData } from '@/utils/request'

// 客人投诉接口：complaint（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getComplaintList(params) {
  return request({
    url: '/api/demo/complaint/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getComplaintOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/complaint/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportComplaint(params) {
  return request({
    url: '/api/demo/complaint/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getComplaintDetail(id) {
  return request({
    url: `/api/demo/complaint/${id}`,
    method: 'get'
  })
}
export function createComplaint(data) {
  return request({
    url: '/api/demo/complaint',
    method: 'post',
    data
  })
}
export function updateComplaint(id, data) {
  return request({
    url: '/api/demo/complaint',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteComplaint(id) {
  return request({
    url: `/api/demo/complaint/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====