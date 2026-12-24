import request, { toPageData } from '@/utils/request'

// 员工信息接口：employee（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getEmployeeList(params) {
  return request({
    url: '/api/demo/employee/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportEmployee(params) {
  return request({
    url: '/api/demo/employee/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getEmployeeDetail(id) {
  return request({
    url: `/api/demo/employee/${id}`,
    method: 'get'
  })
}
export function createEmployee(data) {
  return request({
    url: '/api/demo/employee',
    method: 'post',
    data
  })
}
export function updateEmployee(id, data) {
  return request({
    url: '/api/demo/employee',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteEmployee(id) {
  return request({
    url: `/api/demo/employee/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====