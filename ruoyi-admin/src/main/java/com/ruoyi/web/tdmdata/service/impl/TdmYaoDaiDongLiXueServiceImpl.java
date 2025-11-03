package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmYaoDaiDongLiXueMapper;
import com.ruoyi.web.tdmdata.domain.TdmYaoDaiDongLiXue;
import com.ruoyi.web.tdmdata.service.ITdmYaoDaiDongLiXueService;

/**
 * 药代动力学管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmYaoDaiDongLiXueServiceImpl implements ITdmYaoDaiDongLiXueService 
{
    @Autowired
    private TdmYaoDaiDongLiXueMapper tdmYaoDaiDongLiXueMapper;

    /**
     * 查询药代动力学管理
     * 
     * @param id 药代动力学管理主键
     * @return 药代动力学管理
     */
    @Override
    public TdmYaoDaiDongLiXue selectTdmYaoDaiDongLiXueById(Long id)
    {
        return tdmYaoDaiDongLiXueMapper.selectTdmYaoDaiDongLiXueById(id);
    }

    /**
     * 查询药代动力学管理列表
     * 
     * @param tdmYaoDaiDongLiXue 药代动力学管理
     * @return 药代动力学管理
     */
    @Override
    public List<TdmYaoDaiDongLiXue> selectTdmYaoDaiDongLiXueList(TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue)
    {
        return tdmYaoDaiDongLiXueMapper.selectTdmYaoDaiDongLiXueList(tdmYaoDaiDongLiXue);
    }

    /**
     * 新增药代动力学管理
     * 
     * @param tdmYaoDaiDongLiXue 药代动力学管理
     * @return 结果
     */
    @Override
    public int insertTdmYaoDaiDongLiXue(TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue)
    {
        tdmYaoDaiDongLiXue.setCreateTime(DateUtils.getNowDate());
        return tdmYaoDaiDongLiXueMapper.insertTdmYaoDaiDongLiXue(tdmYaoDaiDongLiXue);
    }

    /**
     * 修改药代动力学管理
     * 
     * @param tdmYaoDaiDongLiXue 药代动力学管理
     * @return 结果
     */
    @Override
    public int updateTdmYaoDaiDongLiXue(TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue)
    {
        tdmYaoDaiDongLiXue.setUpdateTime(DateUtils.getNowDate());
        return tdmYaoDaiDongLiXueMapper.updateTdmYaoDaiDongLiXue(tdmYaoDaiDongLiXue);
    }

    /**
     * 批量删除药代动力学管理
     * 
     * @param ids 需要删除的药代动力学管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoDaiDongLiXueByIds(Long[] ids)
    {
        return tdmYaoDaiDongLiXueMapper.deleteTdmYaoDaiDongLiXueByIds(ids);
    }

    /**
     * 删除药代动力学管理信息
     * 
     * @param id 药代动力学管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoDaiDongLiXueById(Long id)
    {
        return tdmYaoDaiDongLiXueMapper.deleteTdmYaoDaiDongLiXueById(id);
    }
}
