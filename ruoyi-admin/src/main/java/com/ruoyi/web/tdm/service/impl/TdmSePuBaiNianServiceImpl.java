package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmSePuBaiNianMapper;
import com.ruoyi.web.tdm.domain.TdmSePuBaiNian;
import com.ruoyi.web.tdm.service.ITdmSePuBaiNianService;

/**
 * 色谱百年Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmSePuBaiNianServiceImpl implements ITdmSePuBaiNianService 
{
    @Autowired
    private TdmSePuBaiNianMapper tdmSePuBaiNianMapper;

    /**
     * 查询色谱百年
     * 
     * @param id 色谱百年主键
     * @return 色谱百年
     */
    @Override
    public TdmSePuBaiNian selectTdmSePuBaiNianById(Long id)
    {
        return tdmSePuBaiNianMapper.selectTdmSePuBaiNianById(id);
    }

    /**
     * 查询色谱百年列表
     * 
     * @param tdmSePuBaiNian 色谱百年
     * @return 色谱百年
     */
    @Override
    public List<TdmSePuBaiNian> selectTdmSePuBaiNianList(TdmSePuBaiNian tdmSePuBaiNian)
    {
        return tdmSePuBaiNianMapper.selectTdmSePuBaiNianList(tdmSePuBaiNian);
    }

    /**
     * 新增色谱百年
     * 
     * @param tdmSePuBaiNian 色谱百年
     * @return 结果
     */
    @Override
    public int insertTdmSePuBaiNian(TdmSePuBaiNian tdmSePuBaiNian)
    {
        tdmSePuBaiNian.setCreateTime(DateUtils.getNowDate());
        return tdmSePuBaiNianMapper.insertTdmSePuBaiNian(tdmSePuBaiNian);
    }

    /**
     * 修改色谱百年
     * 
     * @param tdmSePuBaiNian 色谱百年
     * @return 结果
     */
    @Override
    public int updateTdmSePuBaiNian(TdmSePuBaiNian tdmSePuBaiNian)
    {
        tdmSePuBaiNian.setUpdateTime(DateUtils.getNowDate());
        return tdmSePuBaiNianMapper.updateTdmSePuBaiNian(tdmSePuBaiNian);
    }

    /**
     * 批量删除色谱百年
     * 
     * @param ids 需要删除的色谱百年主键
     * @return 结果
     */
    @Override
    public int deleteTdmSePuBaiNianByIds(Long[] ids)
    {
        return tdmSePuBaiNianMapper.deleteTdmSePuBaiNianByIds(ids);
    }

    /**
     * 删除色谱百年信息
     * 
     * @param id 色谱百年主键
     * @return 结果
     */
    @Override
    public int deleteTdmSePuBaiNianById(Long id)
    {
        return tdmSePuBaiNianMapper.deleteTdmSePuBaiNianById(id);
    }
}
