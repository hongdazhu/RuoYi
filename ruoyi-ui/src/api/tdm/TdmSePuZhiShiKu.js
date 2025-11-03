import request from '@/utils/request'

// 查询色谱知识库管理列表
export function listTdmSePuZhiShiKu(query) {
  return request({
    url: '/tdm/TdmSePuZhiShiKu/list',
    method: 'get',
    params: query
  })
}

// 查询色谱知识库管理详细
export function getTdmSePuZhiShiKu(id) {
  return request({
    url: '/tdm/TdmSePuZhiShiKu/' + id,
    method: 'get'
  })
}

// 新增色谱知识库管理
export function addTdmSePuZhiShiKu(data) {
  return request({
    url: '/tdm/TdmSePuZhiShiKu',
    method: 'post',
    data: data
  })
}

// 修改色谱知识库管理
export function updateTdmSePuZhiShiKu(data) {
  return request({
    url: '/tdm/TdmSePuZhiShiKu',
    method: 'put',
    data: data
  })
}

// 删除色谱知识库管理
export function delTdmSePuZhiShiKu(id) {
  return request({
    url: '/tdm/TdmSePuZhiShiKu/' + id,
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
