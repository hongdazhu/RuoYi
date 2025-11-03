package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmZhiLiaoYaoWu;

/**
 * id-11  -23  治疗药物检测Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmZhiLiaoYaoWuService 
{
    /**
     * 查询id-11  -23  治疗药物检测
     * 
     * @param id id-11  -23  治疗药物检测主键
     * @return id-11  -23  治疗药物检测
     */
    public TdmZhiLiaoYaoWu selectTdmZhiLiaoYaoWuById(Long id);

    /**
     * 查询id-11  -23  治疗药物检测列表
     * 
     * @param tdmZhiLiaoYaoWu id-11  -23  治疗药物检测
     * @return id-11  -23  治疗药物检测集合
     */
    public List<TdmZhiLiaoYaoWu> selectTdmZhiLiaoYaoWuList(TdmZhiLiaoYaoWu tdmZhiLiaoYaoWu);

    /**
     * 新增id-11  -23  治疗药物检测
     * 
     * @param tdmZhiLiaoYaoWu id-11  -23  治疗药物检测
     * @return 结果
     */
    public int insertTdmZhiLiaoYaoWu(TdmZhiLiaoYaoWu tdmZhiLiaoYaoWu);

    /**
     * 修改id-11  -23  治疗药物检测
     * 
     * @param tdmZhiLiaoYaoWu id-11  -23  治疗药物检测
     * @return 结果
     */
    public int updateTdmZhiLiaoYaoWu(TdmZhiLiaoYaoWu tdmZhiLiaoYaoWu);

    /**
     * 批量删除id-11  -23  治疗药物检测
     * 
     * @param ids 需要删除的id-11  -23  治疗药物检测主键集合
     * @return 结果
     */
    public int deleteTdmZhiLiaoYaoWuByIds(Long[] ids);

    /**
     * 删除id-11  -23  治疗药物检测信息
     * 
     * @param id id-11  -23  治疗药物检测主键
     * @return 结果
     */
    public int deleteTdmZhiLiaoYaoWuById(Long id);
}
