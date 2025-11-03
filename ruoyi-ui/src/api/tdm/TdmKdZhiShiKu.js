import request from '@/utils/request'

// 查询KD值知识库管理列表
export function listTdmKdZhiShiKu(query) {
  return request({
    url: '/tdm/TdmKdZhiShiKu/list',
    method: 'get',
    params: query
  })
}

// 查询KD值知识库管理详细
export function getTdmKdZhiShiKu(id) {
  return request({
    url: '/tdm/TdmKdZhiShiKu/' + id,
    method: 'get'
  })
}

// 新增KD值知识库管理
export function addTdmKdZhiShiKu(data) {
  return request({
    url: '/tdm/TdmKdZhiShiKu',
    method: 'post',
    data: data
  })
}

// 修改KD值知识库管理
export function updateTdmKdZhiShiKu(data) {
  return request({
    url: '/tdm/TdmKdZhiShiKu',
    method: 'put',
    data: data
  })
}

// 删除KD值知识库管理
export function delTdmKdZhiShiKu(id) {
  return request({
    url: '/tdm/TdmKdZhiShiKu/' + id,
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
