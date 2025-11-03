package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYaoWuShouTi;

/**
 * ID-09 -22 药物受体Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmYaoWuShouTiService 
{
    /**
     * 查询ID-09 -22 药物受体
     * 
     * @param id ID-09 -22 药物受体主键
     * @return ID-09 -22 药物受体
     */
    public TdmYaoWuShouTi selectTdmYaoWuShouTiById(Long id);

    /**
     * 查询ID-09 -22 药物受体列表
     * 
     * @param tdmYaoWuShouTi ID-09 -22 药物受体
     * @return ID-09 -22 药物受体集合
     */
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiCardiovascularList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiDigestionList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiBloodList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiEndocrineList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiMuscleList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiAntitumorList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiRespirationList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiSenseList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiDermatosisList(TdmYaoWuShouTi tdmYaoWuShouTi);
    public List<TdmYaoWuShouTi> selectTdmYaoWuShouTiUrinaryTractList(TdmYaoWuShouTi tdmYaoWuShouTi);

    /**
     * 新增ID-09 -22 药物受体
     * 
     * @param tdmYaoWuShouTi ID-09 -22 药物受体
     * @return 结果
     */
    public int insertTdmYaoWuShouTi(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiCardiovascular(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiDigestion(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiBlood(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiEndocrine(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiMuscle(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiAntitumor(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiRespiration(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiSense(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiDermatosis(TdmYaoWuShouTi tdmYaoWuShouTi);
    public int insertTdmYaoWuShouTiUrinaryTract(TdmYaoWuShouTi tdmYaoWuShouTi);

    /**
     * 修改ID-09 -22 药物受体
     * 
     * @param tdmYaoWuShouTi ID-09 -22 药物受体
     * @return 结果
     */
    public int updateTdmYaoWuShouTi(TdmYaoWuShouTi tdmYaoWuShouTi);

    /**
     * 批量删除ID-09 -22 药物受体
     * 
     * @param ids 需要删除的ID-09 -22 药物受体主键集合
     * @return 结果
     */
    public int deleteTdmYaoWuShouTiByIds(Long[] ids);

    /**
     * 删除ID-09 -22 药物受体信息
     * 
     * @param id ID-09 -22 药物受体主键
     * @return 结果
     */
    public int deleteTdmYaoWuShouTiById(Long id);
}
