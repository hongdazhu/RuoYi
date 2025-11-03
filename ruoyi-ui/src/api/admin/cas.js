import request from '@/utils/request'

// 查询CAS数据库管理列表
export function listCas(query) {
  return request({
    url: '/admin/cas/list',
    method: 'get',
    params: query
  })
}

// 查询CAS数据库管理详细
export function getCas(id) {
  return request({
    url: '/admin/cas/' + id,
    method: 'get'
  })
}

// 新增CAS数据库管理
export function addCas(data) {
  return request({
    url: '/admin/cas',
    method: 'post',
    data: data
  })
}

// 修改CAS数据库管理
export function updateCas(data) {
  return request({
    url: '/admin/cas',
    method: 'put',
    data: data
  })
}

// 删除CAS数据库管理
export function delCas(id) {
  return request({
    url: '/admin/cas/' + id,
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
