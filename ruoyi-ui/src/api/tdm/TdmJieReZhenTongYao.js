import request from '@/utils/request'

// 查询ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药列表
export function listTdmJieReZhenTongYao(query) {
  return request({
    url: '/tdm/TdmJieReZhenTongYao/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药详细
export function getTdmJieReZhenTongYao(id) {
  return request({
    url: '/tdm/TdmJieReZhenTongYao/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
export function addTdmJieReZhenTongYao(data) {
  return request({
    url: '/tdm/TdmJieReZhenTongYao',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
export function updateTdmJieReZhenTongYao(data) {
  return request({
    url: '/tdm/TdmJieReZhenTongYao',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
export function delTdmJieReZhenTongYao(id) {
  return request({
    url: '/tdm/TdmJieReZhenTongYao/' + id,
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
