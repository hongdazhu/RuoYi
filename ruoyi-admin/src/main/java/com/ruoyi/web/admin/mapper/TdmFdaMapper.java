package com.ruoyi.web.admin.mapper;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmFda;

/**
 * FDA数据库管理Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmFdaMapper 
{
    /**
     * 查询FDA数据库管理
     * 
     * @param id FDA数据库管理主键
     * @return FDA数据库管理
     */
    public TdmFda selectTdmFdaById(Long id);

    /**
     * 查询FDA数据库管理列表
     * 
     * @param tdmFda FDA数据库管理
     * @return FDA数据库管理集合
     */
    public List<TdmFda> selectTdmFdaList(TdmFda tdmFda);

    /**
     * 新增FDA数据库管理
     * 
     * @param tdmFda FDA数据库管理
     * @return 结果
     */
    public int insertTdmFda(TdmFda tdmFda);

    /**
     * 修改FDA数据库管理
     * 
     * @param tdmFda FDA数据库管理
     * @return 结果
     */
    public int updateTdmFda(TdmFda tdmFda);

    /**
     * 删除FDA数据库管理
     * 
     * @param id FDA数据库管理主键
     * @return 结果
     */
    public int deleteTdmFdaById(Long id);

    /**
     * 批量删除FDA数据库管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmFdaByIds(Long[] ids);
}
