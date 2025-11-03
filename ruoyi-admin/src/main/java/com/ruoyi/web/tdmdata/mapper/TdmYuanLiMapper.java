package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYuanLi;

/**
 * 理论知识  原理Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmYuanLiMapper 
{
    /**
     * 查询理论知识  原理
     * 
     * @param id 理论知识  原理主键
     * @return 理论知识  原理
     */
    public TdmYuanLi selectTdmYuanLiById(Long id);

    /**
     * 查询理论知识  原理列表
     * 
     * @param tdmYuanLi 理论知识  原理
     * @return 理论知识  原理集合
     */
    public List<TdmYuanLi> selectTdmYuanLiList(TdmYuanLi tdmYuanLi);

    /**
     * 新增理论知识  原理
     * 
     * @param tdmYuanLi 理论知识  原理
     * @return 结果
     */
    public int insertTdmYuanLi(TdmYuanLi tdmYuanLi);

    /**
     * 修改理论知识  原理
     * 
     * @param tdmYuanLi 理论知识  原理
     * @return 结果
     */
    public int updateTdmYuanLi(TdmYuanLi tdmYuanLi);

    /**
     * 删除理论知识  原理
     * 
     * @param id 理论知识  原理主键
     * @return 结果
     */
    public int deleteTdmYuanLiById(Long id);

    /**
     * 批量删除理论知识  原理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmYuanLiByIds(Long[] ids);
}
