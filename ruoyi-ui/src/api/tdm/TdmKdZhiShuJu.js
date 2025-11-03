import request from '@/utils/request'

// 查询值数据库管理列表
export function listTdmKdZhiShuJu(query) {
  return request({
    url: '/tdm/TdmKdZhiShuJu/list',
    method: 'get',
    params: query
  })
}

// 查询值数据库管理详细
export function getTdmKdZhiShuJu(id) {
  return request({
    url: '/tdm/TdmKdZhiShuJu/' + id,
    method: 'get'
  })
}

// 新增值数据库管理
export function addTdmKdZhiShuJu(data) {
  return request({
    url: '/tdm/TdmKdZhiShuJu',
    method: 'post',
    data: data
  })
}

// 修改值数据库管理
export function updateTdmKdZhiShuJu(data) {
  return request({
    url: '/tdm/TdmKdZhiShuJu',
    method: 'put',
    data: data
  })
}

// 删除值数据库管理
export function delTdmKdZhiShuJu(id) {
  return request({
    url: '/tdm/TdmKdZhiShuJu/' + id,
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
