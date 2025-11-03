package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmKdZhiShuJuMapper;
import com.ruoyi.web.tdm.domain.TdmKdZhiShuJu;
import com.ruoyi.web.tdm.service.ITdmKdZhiShuJuService;

/**
 * 值数据库管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmKdZhiShuJuServiceImpl implements ITdmKdZhiShuJuService 
{
    @Autowired
    private TdmKdZhiShuJuMapper tdmKdZhiShuJuMapper;

    /**
     * 查询值数据库管理
     * 
     * @param id 值数据库管理主键
     * @return 值数据库管理
     */
    @Override
    public TdmKdZhiShuJu selectTdmKdZhiShuJuById(Long id)
    {
        return tdmKdZhiShuJuMapper.selectTdmKdZhiShuJuById(id);
    }

    /**
     * 查询值数据库管理列表
     * 
     * @param tdmKdZhiShuJu 值数据库管理
     * @return 值数据库管理
     */
    @Override
    public List<TdmKdZhiShuJu> selectTdmKdZhiShuJuList(TdmKdZhiShuJu tdmKdZhiShuJu)
    {
        return tdmKdZhiShuJuMapper.selectTdmKdZhiShuJuList(tdmKdZhiShuJu);
    }

    /**
     * 新增值数据库管理
     * 
     * @param tdmKdZhiShuJu 值数据库管理
     * @return 结果
     */
    @Override
    public int insertTdmKdZhiShuJu(TdmKdZhiShuJu tdmKdZhiShuJu)
    {
        tdmKdZhiShuJu.setCreateTime(DateUtils.getNowDate());
        return tdmKdZhiShuJuMapper.insertTdmKdZhiShuJu(tdmKdZhiShuJu);
    }

    /**
     * 修改值数据库管理
     * 
     * @param tdmKdZhiShuJu 值数据库管理
     * @return 结果
     */
    @Override
    public int updateTdmKdZhiShuJu(TdmKdZhiShuJu tdmKdZhiShuJu)
    {
        tdmKdZhiShuJu.setUpdateTime(DateUtils.getNowDate());
        return tdmKdZhiShuJuMapper.updateTdmKdZhiShuJu(tdmKdZhiShuJu);
    }

    /**
     * 批量删除值数据库管理
     * 
     * @param ids 需要删除的值数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiShuJuByIds(Long[] ids)
    {
        return tdmKdZhiShuJuMapper.deleteTdmKdZhiShuJuByIds(ids);
    }

    /**
     * 删除值数据库管理信息
     * 
     * @param id 值数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiShuJuById(Long id)
    {
        return tdmKdZhiShuJuMapper.deleteTdmKdZhiShuJuById(id);
    }
}
