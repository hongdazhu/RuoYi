package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmJiangXueTang;

/**
 * ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmJiangXueTangService 
{
    /**
     * 查询ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param id ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药主键
     * @return ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     */
    public TdmJiangXueTang selectTdmJiangXueTangById(Long id);

    /**
     * 查询ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药列表
     * 
     * @param tdmJiangXueTang ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * @return ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药集合
     */
    public List<TdmJiangXueTang> selectTdmJiangXueTangList(TdmJiangXueTang tdmJiangXueTang);

    /**
     * 新增ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param tdmJiangXueTang ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * @return 结果
     */
    public int insertTdmJiangXueTang(TdmJiangXueTang tdmJiangXueTang);

    /**
     * 修改ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param tdmJiangXueTang ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * @return 结果
     */
    public int updateTdmJiangXueTang(TdmJiangXueTang tdmJiangXueTang);

    /**
     * 批量删除ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param ids 需要删除的ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药主键集合
     * @return 结果
     */
    public int deleteTdmJiangXueTangByIds(Long[] ids);

    /**
     * 删除ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药信息
     * 
     * @param id ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药主键
     * @return 结果
     */
    public int deleteTdmJiangXueTangById(Long id);
}
