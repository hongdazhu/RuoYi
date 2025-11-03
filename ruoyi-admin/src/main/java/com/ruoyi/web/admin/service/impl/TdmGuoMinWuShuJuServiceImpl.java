package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.admin.mapper.TdmGuoMinWuShuJuMapper;
import com.ruoyi.web.admin.domain.TdmGuoMinWuShuJu;
import com.ruoyi.web.admin.service.ITdmGuoMinWuShuJuService;

/**
 * 过敏物数据库管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmGuoMinWuShuJuServiceImpl implements ITdmGuoMinWuShuJuService 
{
    @Autowired
    private TdmGuoMinWuShuJuMapper tdmGuoMinWuShuJuMapper;

    /**
     * 查询过敏物数据库管理
     * 
     * @param id 过敏物数据库管理主键
     * @return 过敏物数据库管理
     */
    @Override
    public TdmGuoMinWuShuJu selectTdmGuoMinWuShuJuById(Long id)
    {
        return tdmGuoMinWuShuJuMapper.selectTdmGuoMinWuShuJuById(id);
    }

    /**
     * 查询过敏物数据库管理列表
     * 
     * @param tdmGuoMinWuShuJu 过敏物数据库管理
     * @return 过敏物数据库管理
     */
    @Override
    public List<TdmGuoMinWuShuJu> selectTdmGuoMinWuShuJuList(TdmGuoMinWuShuJu tdmGuoMinWuShuJu)
    {
        return tdmGuoMinWuShuJuMapper.selectTdmGuoMinWuShuJuList(tdmGuoMinWuShuJu);
    }

    /**
     * 新增过敏物数据库管理
     * 
     * @param tdmGuoMinWuShuJu 过敏物数据库管理
     * @return 结果
     */
    @Override
    public int insertTdmGuoMinWuShuJu(TdmGuoMinWuShuJu tdmGuoMinWuShuJu)
    {
        tdmGuoMinWuShuJu.setCreateTime(DateUtils.getNowDate());
        return tdmGuoMinWuShuJuMapper.insertTdmGuoMinWuShuJu(tdmGuoMinWuShuJu);
    }

    /**
     * 修改过敏物数据库管理
     * 
     * @param tdmGuoMinWuShuJu 过敏物数据库管理
     * @return 结果
     */
    @Override
    public int updateTdmGuoMinWuShuJu(TdmGuoMinWuShuJu tdmGuoMinWuShuJu)
    {
        tdmGuoMinWuShuJu.setUpdateTime(DateUtils.getNowDate());
        return tdmGuoMinWuShuJuMapper.updateTdmGuoMinWuShuJu(tdmGuoMinWuShuJu);
    }

    /**
     * 批量删除过敏物数据库管理
     * 
     * @param ids 需要删除的过敏物数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmGuoMinWuShuJuByIds(Long[] ids)
    {
        return tdmGuoMinWuShuJuMapper.deleteTdmGuoMinWuShuJuByIds(ids);
    }

    /**
     * 删除过敏物数据库管理信息
     * 
     * @param id 过敏物数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmGuoMinWuShuJuById(Long id)
    {
        return tdmGuoMinWuShuJuMapper.deleteTdmGuoMinWuShuJuById(id);
    }
}
