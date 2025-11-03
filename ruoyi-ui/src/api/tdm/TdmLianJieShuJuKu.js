import request from '@/utils/request'

// 查询ID-12 -21 -31 链接数据库列表
export function listTdmLianJieShuJuKu(query) {
  return request({
    url: '/tdm/TdmLianJieShuJuKu/list',
    method: 'get',
    params: query
  })
}

// 查询ID-12 -21 -31 链接数据库详细
export function getTdmLianJieShuJuKu(id) {
  return request({
    url: '/tdm/TdmLianJieShuJuKu/' + id,
    method: 'get'
  })
}

// 新增ID-12 -21 -31 链接数据库
export function addTdmLianJieShuJuKu(data) {
  return request({
    url: '/tdm/TdmLianJieShuJuKu',
    method: 'post',
    data: data
  })
}

// 修改ID-12 -21 -31 链接数据库
export function updateTdmLianJieShuJuKu(data) {
  return request({
    url: '/tdm/TdmLianJieShuJuKu',
    method: 'put',
    data: data
  })
}

// 删除ID-12 -21 -31 链接数据库
export function delTdmLianJieShuJuKu(id) {
  return request({
    url: '/tdm/TdmLianJieShuJuKu/' + id,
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
