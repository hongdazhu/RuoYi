package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * ID-09 -23 基准受体对象 tdm_ji_zhun_shou_ti
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmJiZhunShouTi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 1:抗肿瘤药靶细胞 2: 抗生素靶细胞 3:抗精神类药靶细胞 4:免疫制剂靶细胞 5:心脑血管靶细胞 6:抗类过敏靶细胞 7:ACE2靶细胞 */
    @Excel(name = "1:抗肿瘤药靶细胞 2: 抗生素靶细胞 3:抗精神类药靶细胞 4:免疫制剂靶细胞 5:心脑血管靶细胞 6:抗类过敏靶细胞 7:ACE2靶细胞")
    private Long jiZhunLeiXing;

    /** 受体名称 */
    @Excel(name = "受体名称")
    private String shouTiMingCheng;

    /** 活性结构 */
    @Excel(name = "活性结构")
    private String huoXingJieGou;

    /** 分布特征 */
    @Excel(name = "分布特征")
    private String fenBuTeZheng;

    /** 生物学效应 */
    @Excel(name = "生物学效应")
    private String shengWuXueXiaoYing;

    /** 配体名称 */
    @Excel(name = "配体名称")
    private String peiTiMingCheng;

    /** 创建人id */
    @Excel(name = "创建人id")
    private String createById;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createByName;

    /** 修改人id */
    @Excel(name = "修改人id")
    private String updateById;

    /** 修改人 */
    @Excel(name = "修改人")
    private String updateByName;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 审核 */
    @Excel(name = "审核")
    private Long shenHe;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setJiZhunLeiXing(Long jiZhunLeiXing) 
    {
        this.jiZhunLeiXing = jiZhunLeiXing;
    }

    public Long getJiZhunLeiXing() 
    {
        return jiZhunLeiXing;
    }
    public void setShouTiMingCheng(String shouTiMingCheng) 
    {
        this.shouTiMingCheng = shouTiMingCheng;
    }

    public String getShouTiMingCheng() 
    {
        return shouTiMingCheng;
    }
    public void setHuoXingJieGou(String huoXingJieGou) 
    {
        this.huoXingJieGou = huoXingJieGou;
    }

    public String getHuoXingJieGou() 
    {
        return huoXingJieGou;
    }
    public void setFenBuTeZheng(String fenBuTeZheng) 
    {
        this.fenBuTeZheng = fenBuTeZheng;
    }

    public String getFenBuTeZheng() 
    {
        return fenBuTeZheng;
    }
    public void setShengWuXueXiaoYing(String shengWuXueXiaoYing) 
    {
        this.shengWuXueXiaoYing = shengWuXueXiaoYing;
    }

    public String getShengWuXueXiaoYing() 
    {
        return shengWuXueXiaoYing;
    }
    public void setPeiTiMingCheng(String peiTiMingCheng) 
    {
        this.peiTiMingCheng = peiTiMingCheng;
    }

    public String getPeiTiMingCheng() 
    {
        return peiTiMingCheng;
    }
    public void setCreateById(String createById) 
    {
        this.createById = createById;
    }

    public String getCreateById() 
    {
        return createById;
    }
    public void setCreateByName(String createByName) 
    {
        this.createByName = createByName;
    }

    public String getCreateByName() 
    {
        return createByName;
    }
    public void setUpdateById(String updateById) 
    {
        this.updateById = updateById;
    }

    public String getUpdateById() 
    {
        return updateById;
    }
    public void setUpdateByName(String updateByName) 
    {
        this.updateByName = updateByName;
    }

    public String getUpdateByName() 
    {
        return updateByName;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }
    public void setShenHe(Long shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe() 
    {
        return shenHe;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("jiZhunLeiXing", getJiZhunLeiXing())
            .append("shouTiMingCheng", getShouTiMingCheng())
            .append("huoXingJieGou", getHuoXingJieGou())
            .append("fenBuTeZheng", getFenBuTeZheng())
            .append("shengWuXueXiaoYing", getShengWuXueXiaoYing())
            .append("peiTiMingCheng", getPeiTiMingCheng())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
