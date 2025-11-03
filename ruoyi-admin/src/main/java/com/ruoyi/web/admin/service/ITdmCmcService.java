package com.ruoyi.web.admin.service;

import java.util.List;
import  com.ruoyi.web.admin.domain.TdmCmc;

/**
 * CMCService接口
 * 
 * @author ruoyi
 * @date 2022-03-10
 */
public interface ITdmCmcService 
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
     * 批量删除CMC
     * 
     * @param ids 需要删除的CMC主键集合
     * @return 结果
     */
    public int deleteTdmCmcByIds(Long[] ids);

    /**
     * 删除CMC信息
     * 
     * @param id CMC主键
     * @return 结果
     */
    public int deleteTdmCmcById(Long id);
}
