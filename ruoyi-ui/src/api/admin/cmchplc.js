import request from '@/utils/request'

// 查询cmc_hplc列表
export function listCmchplc(query) {
  return request({
    url: '/admin/cmchplc/list',
    method: 'get',
    params: query
  })
}

// 查询cmc_hplc详细
export function getCmchplc(id) {
  return request({
    url: '/admin/cmchplc/' + id,
    method: 'get'
  })
}

// 新增cmc_hplc
export function addCmchplc(data) {
  return request({
    url: '/admin/cmchplc',
    method: 'post',
    data: data
  })
}

// 修改cmc_hplc
export function updateCmchplc(data) {
  return request({
    url: '/admin/cmchplc',
    method: 'put',
    data: data
  })
}

// 删除cmc_hplc
export function delCmchplc(id) {
  return request({
    url: '/admin/cmchplc/' + id,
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
