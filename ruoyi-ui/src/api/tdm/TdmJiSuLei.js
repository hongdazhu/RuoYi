import request from '@/utils/request'

// 查询ID-05 -21 -310 激素类药物列表
export function listTdmJiSuLei(query) {
  return request({
    url: '/tdm/TdmJiSuLei/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -310 激素类药物详细
export function getTdmJiSuLei(id) {
  return request({
    url: '/tdm/TdmJiSuLei/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -310 激素类药物
export function addTdmJiSuLei(data) {
  return request({
    url: '/tdm/TdmJiSuLei',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -310 激素类药物
export function updateTdmJiSuLei(data) {
  return request({
    url: '/tdm/TdmJiSuLei',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -310 激素类药物
export function delTdmJiSuLei(id) {
  return request({
    url: '/tdm/TdmJiSuLei/' + id,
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
