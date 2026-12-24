import request, { toPageData } from '@/utils/request'

// 酒店楼栋接口：hotel_building（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getHotelBuildingList(params) {
  return request({
    url: '/api/demo/hotel_building/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportHotelBuilding(params) {
  return request({
    url: '/api/demo/hotel_building/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getHotelBuildingDetail(id) {
  return request({
    url: `/api/demo/hotel_building/${id}`,
    method: 'get'
  })
}
export function createHotelBuilding(data) {
  return request({
    url: '/api/demo/hotel_building',
    method: 'post',
    data
  })
}
export function updateHotelBuilding(id, data) {
  return request({
    url: '/api/demo/hotel_building',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteHotelBuilding(id) {
  return request({
    url: `/api/demo/hotel_building/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====