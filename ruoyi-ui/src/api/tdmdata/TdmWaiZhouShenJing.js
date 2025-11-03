import request from '@/utils/request'

// 查询ID-05 -21 -32 外周神经系统药物列表
export function listTdmWaiZhouShenJing(query) {
  return request({
    url: '/tdmdata/TdmWaiZhouShenJing/list',
    method: 'get',
    params: query
  })
}

// 查询ID-05 -21 -32 外周神经系统药物详细
export function getTdmWaiZhouShenJing(id) {
  return request({
    url: '/tdmdata/TdmWaiZhouShenJing/' + id,
    method: 'get'
  })
}

// 新增ID-05 -21 -32 外周神经系统药物
export function addTdmWaiZhouShenJing(data) {
  return request({
    url: '/tdmdata/TdmWaiZhouShenJing',
    method: 'post',
    data: data
  })
}

// 修改ID-05 -21 -32 外周神经系统药物
export function updateTdmWaiZhouShenJing(data) {
  return request({
    url: '/tdmdata/TdmWaiZhouShenJing',
    method: 'put',
    data: data
  })
}

// 删除ID-05 -21 -32 外周神经系统药物
export function delTdmWaiZhouShenJing(id) {
  return request({
    url: '/tdmdata/TdmWaiZhouShenJing/' + id,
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
