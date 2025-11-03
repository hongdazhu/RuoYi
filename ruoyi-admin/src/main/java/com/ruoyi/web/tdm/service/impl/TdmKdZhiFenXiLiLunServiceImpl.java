package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmKdZhiFenXiLiLunMapper;
import com.ruoyi.web.tdm.domain.TdmKdZhiFenXiLiLun;
import com.ruoyi.web.tdm.service.ITdmKdZhiFenXiLiLunService;

/**
 * KD值分析理论Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmKdZhiFenXiLiLunServiceImpl implements ITdmKdZhiFenXiLiLunService 
{
    @Autowired
    private TdmKdZhiFenXiLiLunMapper tdmKdZhiFenXiLiLunMapper;

    /**
     * 查询KD值分析理论
     * 
     * @param id KD值分析理论主键
     * @return KD值分析理论
     */
    @Override
    public TdmKdZhiFenXiLiLun selectTdmKdZhiFenXiLiLunById(Long id)
    {
        return tdmKdZhiFenXiLiLunMapper.selectTdmKdZhiFenXiLiLunById(id);
    }

    /**
     * 查询KD值分析理论列表
     * 
     * @param tdmKdZhiFenXiLiLun KD值分析理论
     * @return KD值分析理论
     */
    @Override
    public List<TdmKdZhiFenXiLiLun> selectTdmKdZhiFenXiLiLunList(TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun)
    {
        return tdmKdZhiFenXiLiLunMapper.selectTdmKdZhiFenXiLiLunList(tdmKdZhiFenXiLiLun);
    }

    /**
     * 新增KD值分析理论
     * 
     * @param tdmKdZhiFenXiLiLun KD值分析理论
     * @return 结果
     */
    @Override
    public int insertTdmKdZhiFenXiLiLun(TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun)
    {
        tdmKdZhiFenXiLiLun.setCreateTime(DateUtils.getNowDate());
        return tdmKdZhiFenXiLiLunMapper.insertTdmKdZhiFenXiLiLun(tdmKdZhiFenXiLiLun);
    }

    /**
     * 修改KD值分析理论
     * 
     * @param tdmKdZhiFenXiLiLun KD值分析理论
     * @return 结果
     */
    @Override
    public int updateTdmKdZhiFenXiLiLun(TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun)
    {
        tdmKdZhiFenXiLiLun.setUpdateTime(DateUtils.getNowDate());
        return tdmKdZhiFenXiLiLunMapper.updateTdmKdZhiFenXiLiLun(tdmKdZhiFenXiLiLun);
    }

    /**
     * 批量删除KD值分析理论
     * 
     * @param ids 需要删除的KD值分析理论主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiFenXiLiLunByIds(Long[] ids)
    {
        return tdmKdZhiFenXiLiLunMapper.deleteTdmKdZhiFenXiLiLunByIds(ids);
    }

    /**
     * 删除KD值分析理论信息
     * 
     * @param id KD值分析理论主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiFenXiLiLunById(Long id)
    {
        return tdmKdZhiFenXiLiLunMapper.deleteTdmKdZhiFenXiLiLunById(id);
    }
}
