package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmCmsp;

/**
 * CMSPService接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface ITdmCmspService 
{
    /**
     * 查询CMSP
     * 
     * @param id CMSP主键
     * @return CMSP
     */
    public TdmCmsp selectTdmCmspById(Long id);

    /**
     * 查询CMSP列表
     * 
     * @param tdmCmsp CMSP
     * @return CMSP集合
     */
    public List<TdmCmsp> selectTdmCmspList(TdmCmsp tdmCmsp);

    /**
     * 新增CMSP
     * 
     * @param tdmCmsp CMSP
     * @return 结果
     */
    public int insertTdmCmsp(TdmCmsp tdmCmsp);

    /**
     * 修改CMSP
     * 
     * @param tdmCmsp CMSP
     * @return 结果
     */
    public int updateTdmCmsp(TdmCmsp tdmCmsp);

    /**
     * 批量删除CMSP
     * 
     * @param ids 需要删除的CMSP主键集合
     * @return 结果
     */
    public int deleteTdmCmspByIds(Long[] ids);

    /**
     * 删除CMSP信息
     * 
     * @param id CMSP主键
     * @return 结果
     */
    public int deleteTdmCmspById(Long id);
}
