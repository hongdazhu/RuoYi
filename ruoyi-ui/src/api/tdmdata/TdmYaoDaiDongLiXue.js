import request from '@/utils/request'

// 查询药代动力学管理列表
export function listTdmYaoDaiDongLiXue(query) {
  return request({
    url: '/tdmdata/TdmYaoDaiDongLiXue/list',
    method: 'get',
    params: query
  })
}

// 查询药代动力学管理详细
export function getTdmYaoDaiDongLiXue(id) {
  return request({
    url: '/tdmdata/TdmYaoDaiDongLiXue/' + id,
    method: 'get'
  })
}

// 新增药代动力学管理
export function addTdmYaoDaiDongLiXue(data) {
  return request({
    url: '/tdmdata/TdmYaoDaiDongLiXue',
    method: 'post',
    data: data
  })
}

// 修改药代动力学管理
export function updateTdmYaoDaiDongLiXue(data) {
  return request({
    url: '/tdmdata/TdmYaoDaiDongLiXue',
    method: 'put',
    data: data
  })
}

// 删除药代动力学管理
export function delTdmYaoDaiDongLiXue(id) {
  return request({
    url: '/tdmdata/TdmYaoDaiDongLiXue/' + id,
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
