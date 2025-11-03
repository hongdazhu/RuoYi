package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmDiBiaoShouLu;

/**
 * 地标收录Service接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface ITdmDiBiaoShouLuService 
{
    /**
     * 查询地标收录
     * 
     * @param id 地标收录主键
     * @return 地标收录
     */
    public TdmDiBiaoShouLu selectTdmDiBiaoShouLuById(Long id);

    /**
     * 查询地标收录列表
     * 
     * @param tdmDiBiaoShouLu 地标收录
     * @return 地标收录集合
     */
    public List<TdmDiBiaoShouLu> selectTdmDiBiaoShouLuList(TdmDiBiaoShouLu tdmDiBiaoShouLu);

    /**
     * 新增地标收录
     * 
     * @param tdmDiBiaoShouLu 地标收录
     * @return 结果
     */
    public int insertTdmDiBiaoShouLu(TdmDiBiaoShouLu tdmDiBiaoShouLu);

    /**
     * 修改地标收录
     * 
     * @param tdmDiBiaoShouLu 地标收录
     * @return 结果
     */
    public int updateTdmDiBiaoShouLu(TdmDiBiaoShouLu tdmDiBiaoShouLu);

    /**
     * 批量删除地标收录
     * 
     * @param ids 需要删除的地标收录主键集合
     * @return 结果
     */
    public int deleteTdmDiBiaoShouLuByIds(Long[] ids);

    /**
     * 删除地标收录信息
     * 
     * @param id 地标收录主键
     * @return 结果
     */
    public int deleteTdmDiBiaoShouLuById(Long id);
}
