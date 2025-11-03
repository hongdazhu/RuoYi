package com.ruoyi.web.admin.mapper;

import java.util.List;
import  com.ruoyi.web.admin.domain.TdmCmc;

/**
 * CMCMapper接口
 * 
 * @author ruoyi
 * @date 2022-03-10
 */
public interface TdmCmcMapper 
{
    /**
     * 查询CMC
     * 
     * @param id CMC主键
     * @return CMC
     */
    public TdmCmc selectTdmCmcById(Long id);

    /**
     * 查询CMC列表
     * 
     * @param tdmCmc CMC
     * @return CMC集合
     */
    public List<TdmCmc> selectTdmCmcList(TdmCmc tdmCmc);

    /**
     * 新增CMC
     * 
     * @param tdmCmc CMC
     * @return 结果
     */
    public int insertTdmCmc(TdmCmc tdmCmc);

    /**
     * 修改CMC
     * 
     * @param tdmCmc CMC
     * @return 结果
     */
    public int updateTdmCmc(TdmCmc tdmCmc);

    /**
     * 删除CMC
     * 
     * @param id CMC主键
     * @return 结果
     */
    public int deleteTdmCmcById(Long id);

    /**
     * 批量删除CMC
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmCmcByIds(Long[] ids);
}
