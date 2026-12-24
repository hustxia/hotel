import request, { toPageData } from '@/utils/request'

// 客房清洁任务接口：housekeeping_task（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getHousekeepingTaskList(params) {
  return request({
    url: '/api/demo/housekeeping_task/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getHousekeepingTaskOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/housekeeping_task/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportHousekeepingTask(params) {
  return request({
    url: '/api/demo/housekeeping_task/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getHousekeepingTaskDetail(id) {
  return request({
    url: `/api/demo/housekeeping_task/${id}`,
    method: 'get'
  })
}
export function createHousekeepingTask(data) {
  return request({
    url: '/api/demo/housekeeping_task',
    method: 'post',
    data
  })
}
export function updateHousekeepingTask(id, data) {
  return request({
    url: '/api/demo/housekeeping_task',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteHousekeepingTask(id) {
  return request({
    url: `/api/demo/housekeeping_task/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====