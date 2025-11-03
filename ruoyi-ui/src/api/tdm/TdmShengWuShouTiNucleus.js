import request from '@/utils/request'

// 查询ID-09 -21 生物受体列表
export function listTdmShengWuShouTi(query) {
  return request({
    url: '/tdm/TdmShengWuShouTiNucleus/list',
    method: 'get',
    params: query
  })
}

// 查询ID-09 -21 生物受体详细
export function getTdmShengWuShouTi(id) {
  return request({
    url: '/tdm/TdmShengWuShouTiNucleus/' + id,
    method: 'get'
  })
}

// 新增ID-09 -21 生物受体
export function addTdmShengWuShouTi(data) {
  return request({
    url: '/tdm/TdmShengWuShouTiNucleus',
    method: 'post',
    data: data
  })
}

// 修改ID-09 -21 生物受体
export function updateTdmShengWuShouTi(data) {
  return request({
    url: '/tdm/TdmShengWuShouTiNucleus',
    method: 'put',
    data: data
  })
}

// 删除ID-09 -21 生物受体
export function delTdmShengWuShouTi(id) {
  return request({
    url: '/tdm/TdmShengWuShouTiNucleus/' + id,
    method: 'delete'
  })
}
// 审核
export function to_examine(id,shenHe,pinZhong) {
  const data = {id, shenHe,pinZhong}
  return request({
    url: '/admin/examine',
    method: 'put',
    data:data
  })
}
