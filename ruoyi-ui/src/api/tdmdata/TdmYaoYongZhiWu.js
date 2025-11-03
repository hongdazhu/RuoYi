import request from '@/utils/request'

// 查询药用植物列表
export function listTdmYaoYongZhiWu(query) {
  return request({
    url: '/tdmdata/TdmYaoYongZhiWu/list',
    method: 'get',
    params: query
  })
}

// 查询药用植物详细
export function getTdmYaoYongZhiWu(id) {
  return request({
    url: '/tdmdata/TdmYaoYongZhiWu/' + id,
    method: 'get'
  })
}

// 新增药用植物
export function addTdmYaoYongZhiWu(data) {
  return request({
    url: '/tdmdata/TdmYaoYongZhiWu',
    method: 'post',
    data: data
  })
}

// 修改药用植物
export function updateTdmYaoYongZhiWu(data) {
  return request({
    url: '/tdmdata/TdmYaoYongZhiWu',
    method: 'put',
    data: data
  })
}

// 删除药用植物
export function delTdmYaoYongZhiWu(id) {
  return request({
    url: '/tdmdata/TdmYaoYongZhiWu/' + id,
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
