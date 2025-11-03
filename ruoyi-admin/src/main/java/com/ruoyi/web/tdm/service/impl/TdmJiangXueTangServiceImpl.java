package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmJiangXueTangMapper;
import com.ruoyi.web.tdm.domain.TdmJiangXueTang;
import com.ruoyi.web.tdm.service.ITdmJiangXueTangService;

/**
 * ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmJiangXueTangServiceImpl implements ITdmJiangXueTangService 
{
    @Autowired
    private TdmJiangXueTangMapper tdmJiangXueTangMapper;

    /**
     * 查询ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param id ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药主键
     * @return ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     */
    @Override
    public TdmJiangXueTang selectTdmJiangXueTangById(Long id)
    {
        return tdmJiangXueTangMapper.selectTdmJiangXueTangById(id);
    }

    /**
     * 查询ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药列表
     * 
     * @param tdmJiangXueTang ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * @return ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     */
    @Override
    public List<TdmJiangXueTang> selectTdmJiangXueTangList(TdmJiangXueTang tdmJiangXueTang)
    {
        return tdmJiangXueTangMapper.selectTdmJiangXueTangList(tdmJiangXueTang);
    }

    /**
     * 新增ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param tdmJiangXueTang ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * @return 结果
     */
    @Override
    public int insertTdmJiangXueTang(TdmJiangXueTang tdmJiangXueTang)
    {
        tdmJiangXueTang.setCreateTime(DateUtils.getNowDate());
        return tdmJiangXueTangMapper.insertTdmJiangXueTang(tdmJiangXueTang);
    }

    /**
     * 修改ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param tdmJiangXueTang ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * @return 结果
     */
    @Override
    public int updateTdmJiangXueTang(TdmJiangXueTang tdmJiangXueTang)
    {
        tdmJiangXueTang.setUpdateTime(DateUtils.getNowDate());
        return tdmJiangXueTangMapper.updateTdmJiangXueTang(tdmJiangXueTang);
    }

    /**
     * 批量删除ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param ids 需要删除的ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药主键
     * @return 结果
     */
    @Override
    public int deleteTdmJiangXueTangByIds(Long[] ids)
    {
        return tdmJiangXueTangMapper.deleteTdmJiangXueTangByIds(ids);
    }

    /**
     * 删除ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药信息
     * 
     * @param id ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药主键
     * @return 结果
     */
    @Override
    public int deleteTdmJiangXueTangById(Long id)
    {
        return tdmJiangXueTangMapper.deleteTdmJiangXueTangById(id);
    }
}
