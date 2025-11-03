import request from '@/utils/request'

// 查询ID-04 -21 -31 药典收录列表
export function listTdmYaoDianShouLu(query) {
  return request({
    url: '/tdmdata/TdmYaoDianShouLu/list',
    method: 'get',
    params: query
  })
}

// 查询ID-04 -21 -31 药典收录详细
export function getTdmYaoDianShouLu(id) {
  return request({
    url: '/tdmdata/TdmYaoDianShouLu/' + id,
    method: 'get'
  })
}

// 新增ID-04 -21 -31 药典收录
export function addTdmYaoDianShouLu(data) {
  return request({
    url: '/tdmdata/TdmYaoDianShouLu',
    method: 'post',
    data: data
  })
}

// 修改ID-04 -21 -31 药典收录
export function updateTdmYaoDianShouLu(data) {
  return request({
    url: '/tdmdata/TdmYaoDianShouLu',
    method: 'put',
    data: data
  })
}

// 删除ID-04 -21 -31 药典收录
export function delTdmYaoDianShouLu(id) {
  return request({
    url: '/tdmdata/TdmYaoDianShouLu/' + id,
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
