package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmCmcWenXian;

/**
 * CMC文献分类Service接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface ITdmCmcWenXianService 
{
    /**
     * 查询CMC文献分类
     * 
     * @param id CMC文献分类主键
     * @return CMC文献分类
     */
    public TdmCmcWenXian selectTdmCmcWenXianById(Long id);

    /**
     * 查询CMC文献分类列表
     * 
     * @param tdmCmcWenXian CMC文献分类
     * @return CMC文献分类集合
     */
    public List<TdmCmcWenXian> selectTdmCmcWenXianList(TdmCmcWenXian tdmCmcWenXian);

    /**
     * 新增CMC文献分类
     * 
     * @param tdmCmcWenXian CMC文献分类
     * @return 结果
     */
    public int insertTdmCmcWenXian(TdmCmcWenXian tdmCmcWenXian);

    /**
     * 修改CMC文献分类
     * 
     * @param tdmCmcWenXian CMC文献分类
     * @return 结果
     */
    public int updateTdmCmcWenXian(TdmCmcWenXian tdmCmcWenXian);

    /**
     * 批量删除CMC文献分类
     * 
     * @param ids 需要删除的CMC文献分类主键集合
     * @return 结果
     */
    public int deleteTdmCmcWenXianByIds(Long[] ids);

    /**
     * 删除CMC文献分类信息
     * 
     * @param id CMC文献分类主键
     * @return 结果
     */
    public int deleteTdmCmcWenXianById(Long id);
}
