package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmJiangXueTang;

/**
 * ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmJiangXueTangMapper 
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
     * 删除ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param id ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药主键
     * @return 结果
     */
    public int deleteTdmJiangXueTangById(Long id);

    /**
     * 批量删除ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmJiangXueTangByIds(Long[] ids);
}
