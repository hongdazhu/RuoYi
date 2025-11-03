import request from '@/utils/request'

// 查询HPLC-其他列表
export function listTdmHplcQiTe(query) {
  return request({
    url: '/tdm/TdmHplcQiTe/list',
    method: 'get',
    params: query
  })
}

// 查询HPLC-其他详细
export function getTdmHplcQiTe(id) {
  return request({
    url: '/tdm/TdmHplcQiTe/' + id,
    method: 'get'
  })
}

// 新增HPLC-其他
export function addTdmHplcQiTe(data) {
  return request({
    url: '/tdm/TdmHplcQiTe',
    method: 'post',
    data: data
  })
}

// 修改HPLC-其他
export function updateTdmHplcQiTe(data) {
  return request({
    url: '/tdm/TdmHplcQiTe',
    method: 'put',
    data: data
  })
}

// 删除HPLC-其他
export function delTdmHplcQiTe(id) {
  return request({
    url: '/tdm/TdmHplcQiTe/' + id,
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
