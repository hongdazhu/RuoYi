package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmHplcQiTeMapper;
import com.ruoyi.web.tdm.domain.TdmHplcQiTe;
import com.ruoyi.web.tdm.service.ITdmHplcQiTeService;

/**
 * HPLC-其他Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmHplcQiTeServiceImpl implements ITdmHplcQiTeService 
{
    @Autowired
    private TdmHplcQiTeMapper tdmHplcQiTeMapper;

    /**
     * 查询HPLC-其他
     * 
     * @param id HPLC-其他主键
     * @return HPLC-其他
     */
    @Override
    public TdmHplcQiTe selectTdmHplcQiTeById(Long id)
    {
        return tdmHplcQiTeMapper.selectTdmHplcQiTeById(id);
    }

    /**
     * 查询HPLC-其他列表
     * 
     * @param tdmHplcQiTe HPLC-其他
     * @return HPLC-其他
     */
    @Override
    public List<TdmHplcQiTe> selectTdmHplcQiTeList(TdmHplcQiTe tdmHplcQiTe)
    {
        return tdmHplcQiTeMapper.selectTdmHplcQiTeList(tdmHplcQiTe);
    }

    /**
     * 新增HPLC-其他
     * 
     * @param tdmHplcQiTe HPLC-其他
     * @return 结果
     */
    @Override
    public int insertTdmHplcQiTe(TdmHplcQiTe tdmHplcQiTe)
    {
        tdmHplcQiTe.setCreateTime(DateUtils.getNowDate());
        return tdmHplcQiTeMapper.insertTdmHplcQiTe(tdmHplcQiTe);
    }

    /**
     * 修改HPLC-其他
     * 
     * @param tdmHplcQiTe HPLC-其他
     * @return 结果
     */
    @Override
    public int updateTdmHplcQiTe(TdmHplcQiTe tdmHplcQiTe)
    {
        tdmHplcQiTe.setUpdateTime(DateUtils.getNowDate());
        return tdmHplcQiTeMapper.updateTdmHplcQiTe(tdmHplcQiTe);
    }

    /**
     * 批量删除HPLC-其他
     * 
     * @param ids 需要删除的HPLC-其他主键
     * @return 结果
     */
    @Override
    public int deleteTdmHplcQiTeByIds(Long[] ids)
    {
        return tdmHplcQiTeMapper.deleteTdmHplcQiTeByIds(ids);
    }

    /**
     * 删除HPLC-其他信息
     * 
     * @param id HPLC-其他主键
     * @return 结果
     */
    @Override
    public int deleteTdmHplcQiTeById(Long id)
    {
        return tdmHplcQiTeMapper.deleteTdmHplcQiTeById(id);
    }
}
