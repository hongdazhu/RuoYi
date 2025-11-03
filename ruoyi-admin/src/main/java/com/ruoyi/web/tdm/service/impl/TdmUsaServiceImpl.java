package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmUsaMapper;
import com.ruoyi.web.tdm.domain.TdmUsa;
import com.ruoyi.web.tdm.service.ITdmUsaService;

/**
 * -31美国化学文摘网络版Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmUsaServiceImpl implements ITdmUsaService 
{
    @Autowired
    private TdmUsaMapper tdmUsaMapper;

    /**
     * 查询-31美国化学文摘网络版
     * 
     * @param id -31美国化学文摘网络版主键
     * @return -31美国化学文摘网络版
     */
    @Override
    public TdmUsa selectTdmUsaById(Long id)
    {
        return tdmUsaMapper.selectTdmUsaById(id);
    }

    /**
     * 查询-31美国化学文摘网络版列表
     * 
     * @param tdmUsa -31美国化学文摘网络版
     * @return -31美国化学文摘网络版
     */
    @Override
    public List<TdmUsa> selectTdmUsaList(TdmUsa tdmUsa)
    {
        return tdmUsaMapper.selectTdmUsaList(tdmUsa);
    }

    /**
     * 新增-31美国化学文摘网络版
     * 
     * @param tdmUsa -31美国化学文摘网络版
     * @return 结果
     */
    @Override
    public int insertTdmUsa(TdmUsa tdmUsa)
    {
        return tdmUsaMapper.insertTdmUsa(tdmUsa);
    }

    /**
     * 修改-31美国化学文摘网络版
     * 
     * @param tdmUsa -31美国化学文摘网络版
     * @return 结果
     */
    @Override
    public int updateTdmUsa(TdmUsa tdmUsa)
    {
        return tdmUsaMapper.updateTdmUsa(tdmUsa);
    }

    /**
     * 批量删除-31美国化学文摘网络版
     * 
     * @param ids 需要删除的-31美国化学文摘网络版主键
     * @return 结果
     */
    @Override
    public int deleteTdmUsaByIds(Long[] ids)
    {
        return tdmUsaMapper.deleteTdmUsaByIds(ids);
    }

    /**
     * 删除-31美国化学文摘网络版信息
     * 
     * @param id -31美国化学文摘网络版主键
     * @return 结果
     */
    @Override
    public int deleteTdmUsaById(Long id)
    {
        return tdmUsaMapper.deleteTdmUsaById(id);
    }
}
