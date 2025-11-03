import request from '@/utils/request'

// 查询过敏物数据库管理列表
export function listTdmGuoMinWuShuJu(query) {
  return request({
    url: '/admin/TdmGuoMinWuShuJu/list',
    method: 'get',
    params: query
  })
}

// 查询过敏物数据库管理详细
export function getTdmGuoMinWuShuJu(id) {
  return request({
    url: '/admin/TdmGuoMinWuShuJu/' + id,
    method: 'get'
  })
}

// 新增过敏物数据库管理
export function addTdmGuoMinWuShuJu(data) {
  return request({
    url: '/admin/TdmGuoMinWuShuJu',
    method: 'post',
    data: data
  })
}

// 修改过敏物数据库管理
export function updateTdmGuoMinWuShuJu(data) {
  return request({
    url: '/admin/TdmGuoMinWuShuJu',
    method: 'put',
    data: data
  })
}

// 删除过敏物数据库管理
export function delTdmGuoMinWuShuJu(id) {
  return request({
    url: '/admin/TdmGuoMinWuShuJu/' + id,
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
