package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmShiYanXiangDaoMapper;
import com.ruoyi.web.tdm.domain.TdmShiYanXiangDao;
import com.ruoyi.web.tdm.service.ITdmShiYanXiangDaoService;

/**
 * 实验向导Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmShiYanXiangDaoServiceImpl implements ITdmShiYanXiangDaoService 
{
    @Autowired
    private TdmShiYanXiangDaoMapper tdmShiYanXiangDaoMapper;

    /**
     * 查询实验向导
     * 
     * @param id 实验向导主键
     * @return 实验向导
     */
    @Override
    public TdmShiYanXiangDao selectTdmShiYanXiangDaoById(Long id)
    {
        return tdmShiYanXiangDaoMapper.selectTdmShiYanXiangDaoById(id);
    }

    /**
     * 查询实验向导列表
     * 
     * @param tdmShiYanXiangDao 实验向导
     * @return 实验向导
     */
    @Override
    public List<TdmShiYanXiangDao> selectTdmShiYanXiangDaoList(TdmShiYanXiangDao tdmShiYanXiangDao)
    {
        return tdmShiYanXiangDaoMapper.selectTdmShiYanXiangDaoList(tdmShiYanXiangDao);
    }

    /**
     * 新增实验向导
     * 
     * @param tdmShiYanXiangDao 实验向导
     * @return 结果
     */
    @Override
    public int insertTdmShiYanXiangDao(TdmShiYanXiangDao tdmShiYanXiangDao)
    {
        tdmShiYanXiangDao.setCreateTime(DateUtils.getNowDate());
        return tdmShiYanXiangDaoMapper.insertTdmShiYanXiangDao(tdmShiYanXiangDao);
    }

    /**
     * 修改实验向导
     * 
     * @param tdmShiYanXiangDao 实验向导
     * @return 结果
     */
    @Override
    public int updateTdmShiYanXiangDao(TdmShiYanXiangDao tdmShiYanXiangDao)
    {
        tdmShiYanXiangDao.setUpdateTime(DateUtils.getNowDate());
        return tdmShiYanXiangDaoMapper.updateTdmShiYanXiangDao(tdmShiYanXiangDao);
    }

    /**
     * 批量删除实验向导
     * 
     * @param ids 需要删除的实验向导主键
     * @return 结果
     */
    @Override
    public int deleteTdmShiYanXiangDaoByIds(Long[] ids)
    {
        return tdmShiYanXiangDaoMapper.deleteTdmShiYanXiangDaoByIds(ids);
    }

    /**
     * 删除实验向导信息
     * 
     * @param id 实验向导主键
     * @return 结果
     */
    @Override
    public int deleteTdmShiYanXiangDaoById(Long id)
    {
        return tdmShiYanXiangDaoMapper.deleteTdmShiYanXiangDaoById(id);
    }
}
