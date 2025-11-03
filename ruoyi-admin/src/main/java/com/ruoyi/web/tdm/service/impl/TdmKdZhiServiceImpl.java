package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmKdZhiMapper;
import com.ruoyi.web.tdm.domain.TdmKdZhi;
import com.ruoyi.web.tdm.service.ITdmKdZhiService;

/**
 * KD值数据库Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmKdZhiServiceImpl implements ITdmKdZhiService 
{
    @Autowired
    private TdmKdZhiMapper tdmKdZhiMapper;

    /**
     * 查询KD值数据库
     * 
     * @param id KD值数据库主键
     * @return KD值数据库
     */
    @Override
    public TdmKdZhi selectTdmKdZhiById(Long id)
    {
        return tdmKdZhiMapper.selectTdmKdZhiById(id);
    }

    /**
     * 查询KD值数据库列表
     * 
     * @param tdmKdZhi KD值数据库
     * @return KD值数据库
     */
    @Override
    public List<TdmKdZhi> selectTdmKdZhiList(TdmKdZhi tdmKdZhi)
    {
        return tdmKdZhiMapper.selectTdmKdZhiList(tdmKdZhi);
    }

    /**
     * 新增KD值数据库
     * 
     * @param tdmKdZhi KD值数据库
     * @return 结果
     */
    @Override
    public int insertTdmKdZhi(TdmKdZhi tdmKdZhi)
    {
        tdmKdZhi.setCreateTime(DateUtils.getNowDate());
        return tdmKdZhiMapper.insertTdmKdZhi(tdmKdZhi);
    }

    /**
     * 修改KD值数据库
     * 
     * @param tdmKdZhi KD值数据库
     * @return 结果
     */
    @Override
    public int updateTdmKdZhi(TdmKdZhi tdmKdZhi)
    {
        tdmKdZhi.setUpdateTime(DateUtils.getNowDate());
        return tdmKdZhiMapper.updateTdmKdZhi(tdmKdZhi);
    }

    /**
     * 批量删除KD值数据库
     * 
     * @param ids 需要删除的KD值数据库主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiByIds(Long[] ids)
    {
        return tdmKdZhiMapper.deleteTdmKdZhiByIds(ids);
    }

    /**
     * 删除KD值数据库信息
     * 
     * @param id KD值数据库主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiById(Long id)
    {
        return tdmKdZhiMapper.deleteTdmKdZhiById(id);
    }
}
