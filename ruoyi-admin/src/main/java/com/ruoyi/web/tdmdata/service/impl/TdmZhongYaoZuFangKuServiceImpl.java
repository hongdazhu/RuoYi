package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmZhongYaoZuFangKuMapper;
import com.ruoyi.web.tdmdata.domain.TdmZhongYaoZuFangKu;
import com.ruoyi.web.tdmdata.service.ITdmZhongYaoZuFangKuService;

/**
 * 中药组方剂Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmZhongYaoZuFangKuServiceImpl implements ITdmZhongYaoZuFangKuService 
{
    @Autowired
    private TdmZhongYaoZuFangKuMapper tdmZhongYaoZuFangKuMapper;

    /**
     * 查询中药组方剂
     * 
     * @param id 中药组方剂主键
     * @return 中药组方剂
     */
    @Override
    public TdmZhongYaoZuFangKu selectTdmZhongYaoZuFangKuById(Long id)
    {
        return tdmZhongYaoZuFangKuMapper.selectTdmZhongYaoZuFangKuById(id);
    }

    /**
     * 查询中药组方剂列表
     * 
     * @param tdmZhongYaoZuFangKu 中药组方剂
     * @return 中药组方剂
     */
    @Override
    public List<TdmZhongYaoZuFangKu> selectTdmZhongYaoZuFangKuList(TdmZhongYaoZuFangKu tdmZhongYaoZuFangKu)
    {
        return tdmZhongYaoZuFangKuMapper.selectTdmZhongYaoZuFangKuList(tdmZhongYaoZuFangKu);
    }

    /**
     * 新增中药组方剂
     * 
     * @param tdmZhongYaoZuFangKu 中药组方剂
     * @return 结果
     */
    @Override
    public int insertTdmZhongYaoZuFangKu(TdmZhongYaoZuFangKu tdmZhongYaoZuFangKu)
    {
        tdmZhongYaoZuFangKu.setCreateTime(DateUtils.getNowDate());
        return tdmZhongYaoZuFangKuMapper.insertTdmZhongYaoZuFangKu(tdmZhongYaoZuFangKu);
    }

    /**
     * 修改中药组方剂
     * 
     * @param tdmZhongYaoZuFangKu 中药组方剂
     * @return 结果
     */
    @Override
    public int updateTdmZhongYaoZuFangKu(TdmZhongYaoZuFangKu tdmZhongYaoZuFangKu)
    {
        tdmZhongYaoZuFangKu.setUpdateTime(DateUtils.getNowDate());
        return tdmZhongYaoZuFangKuMapper.updateTdmZhongYaoZuFangKu(tdmZhongYaoZuFangKu);
    }

    /**
     * 批量删除中药组方剂
     * 
     * @param ids 需要删除的中药组方剂主键
     * @return 结果
     */
    @Override
    public int deleteTdmZhongYaoZuFangKuByIds(Long[] ids)
    {
        return tdmZhongYaoZuFangKuMapper.deleteTdmZhongYaoZuFangKuByIds(ids);
    }

    /**
     * 删除中药组方剂信息
     * 
     * @param id 中药组方剂主键
     * @return 结果
     */
    @Override
    public int deleteTdmZhongYaoZuFangKuById(Long id)
    {
        return tdmZhongYaoZuFangKuMapper.deleteTdmZhongYaoZuFangKuById(id);
    }
}
