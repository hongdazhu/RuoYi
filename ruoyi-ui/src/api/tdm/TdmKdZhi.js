import request from '@/utils/request'

// 查询KD值数据库列表
export function listTdmKdZhi(query) {
  return request({
    url: '/tdm/TdmKdZhi/list',
    method: 'get',
    params: query
  })
}

// 查询KD值数据库详细
export function getTdmKdZhi(id) {
  return request({
    url: '/tdm/TdmKdZhi/' + id,
    method: 'get'
  })
}

// 新增KD值数据库
export function addTdmKdZhi(data) {
  return request({
    url: '/tdm/TdmKdZhi',
    method: 'post',
    data: data
  })
}

// 修改KD值数据库
export function updateTdmKdZhi(data) {
  return request({
    url: '/tdm/TdmKdZhi',
    method: 'put',
    data: data
  })
}

// 删除KD值数据库
export function delTdmKdZhi(id) {
  return request({
    url: '/tdm/TdmKdZhi/' + id,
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
