import request, { toPageData } from '@/utils/request'

// 酒店信息接口：hotel_info（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getHotelInfoList(params) {
  return request({
    url: '/api/demo/hotel_info/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportHotelInfo(params) {
  return request({
    url: '/api/demo/hotel_info/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getHotelInfoDetail(id) {
  return request({
    url: `/api/demo/hotel_info/${id}`,
    method: 'get'
  })
}
export function createHotelInfo(data) {
  return request({
    url: '/api/demo/hotel_info',
    method: 'post',
    data
  })
}
export function updateHotelInfo(id, data) {
  return request({
    url: '/api/demo/hotel_info',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteHotelInfo(id) {
  return request({
    url: `/api/demo/hotel_info/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====