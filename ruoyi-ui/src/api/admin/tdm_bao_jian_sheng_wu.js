import request from '@/utils/request'

// 查询保健生物制剂列表
export function listTdm_bao_jian_sheng_wu(query) {
  return request({
    url: '/admin/tdm_bao_jian_sheng_wu/list',
    method: 'get',
    params: query
  })
}

// 查询保健生物制剂详细
export function getTdm_bao_jian_sheng_wu(id) {
  return request({
    url: '/admin/tdm_bao_jian_sheng_wu/' + id,
    method: 'get'
  })
}

// 新增保健生物制剂
export function addTdm_bao_jian_sheng_wu(data) {
  return request({
    url: '/admin/tdm_bao_jian_sheng_wu',
    method: 'post',
    data: data
  })
}

// 修改保健生物制剂
export function updateTdm_bao_jian_sheng_wu(data) {
  return request({
    url: '/admin/tdm_bao_jian_sheng_wu',
    method: 'put',
    data: data
  })
}

// 删除保健生物制剂
export function delTdm_bao_jian_sheng_wu(id) {
  return request({
    url: '/admin/tdm_bao_jian_sheng_wu/' + id,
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
