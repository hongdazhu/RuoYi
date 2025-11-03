import request from '@/utils/request'

// 查询候选药物库列表
export function listTdmHouXuanYaoWuKu(query) {
  return request({
    url: '/admin/TdmHouXuanYaoWuKu/list',
    method: 'get',
    params: query
  })
}

// 查询候选药物库详细
export function getTdmHouXuanYaoWuKu(id) {
  return request({
    url: '/admin/TdmHouXuanYaoWuKu/' + id,
    method: 'get'
  })
}

// 新增候选药物库
export function addTdmHouXuanYaoWuKu(data) {
  return request({
    url: '/admin/TdmHouXuanYaoWuKu',
    method: 'post',
    data: data
  })
}

// 修改候选药物库
export function updateTdmHouXuanYaoWuKu(data) {
  return request({
    url: '/admin/TdmHouXuanYaoWuKu',
    method: 'put',
    data: data
  })
}

// 删除候选药物库
export function delTdmHouXuanYaoWuKu(id) {
  return request({
    url: '/admin/TdmHouXuanYaoWuKu/' + id,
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
