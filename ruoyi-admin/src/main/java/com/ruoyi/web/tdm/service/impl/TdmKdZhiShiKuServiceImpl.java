package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmKdZhiShiKuMapper;
import com.ruoyi.web.tdm.domain.TdmKdZhiShiKu;
import com.ruoyi.web.tdm.service.ITdmKdZhiShiKuService;

/**
 * KD值知识库管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmKdZhiShiKuServiceImpl implements ITdmKdZhiShiKuService 
{
    @Autowired
    private TdmKdZhiShiKuMapper tdmKdZhiShiKuMapper;

    /**
     * 查询KD值知识库管理
     * 
     * @param id KD值知识库管理主键
     * @return KD值知识库管理
     */
    @Override
    public TdmKdZhiShiKu selectTdmKdZhiShiKuById(Long id)
    {
        return tdmKdZhiShiKuMapper.selectTdmKdZhiShiKuById(id);
    }

    /**
     * 查询KD值知识库管理列表
     * 
     * @param tdmKdZhiShiKu KD值知识库管理
     * @return KD值知识库管理
     */
    @Override
    public List<TdmKdZhiShiKu> selectTdmKdZhiShiKuList(TdmKdZhiShiKu tdmKdZhiShiKu)
    {
        return tdmKdZhiShiKuMapper.selectTdmKdZhiShiKuList(tdmKdZhiShiKu);
    }

    /**
     * 新增KD值知识库管理
     * 
     * @param tdmKdZhiShiKu KD值知识库管理
     * @return 结果
     */
    @Override
    public int insertTdmKdZhiShiKu(TdmKdZhiShiKu tdmKdZhiShiKu)
    {
        tdmKdZhiShiKu.setCreateTime(DateUtils.getNowDate());
        return tdmKdZhiShiKuMapper.insertTdmKdZhiShiKu(tdmKdZhiShiKu);
    }

    /**
     * 修改KD值知识库管理
     * 
     * @param tdmKdZhiShiKu KD值知识库管理
     * @return 结果
     */
    @Override
    public int updateTdmKdZhiShiKu(TdmKdZhiShiKu tdmKdZhiShiKu)
    {
        tdmKdZhiShiKu.setUpdateTime(DateUtils.getNowDate());
        return tdmKdZhiShiKuMapper.updateTdmKdZhiShiKu(tdmKdZhiShiKu);
    }

    /**
     * 批量删除KD值知识库管理
     * 
     * @param ids 需要删除的KD值知识库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiShiKuByIds(Long[] ids)
    {
        return tdmKdZhiShiKuMapper.deleteTdmKdZhiShiKuByIds(ids);
    }

    /**
     * 删除KD值知识库管理信息
     * 
     * @param id KD值知识库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmKdZhiShiKuById(Long id)
    {
        return tdmKdZhiShiKuMapper.deleteTdmKdZhiShiKuById(id);
    }
}
