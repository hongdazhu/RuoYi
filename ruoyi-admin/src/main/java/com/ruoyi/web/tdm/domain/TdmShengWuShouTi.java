package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * ID-09 -21 生物受体对象 tdm_sheng_wu_shou_ti
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmShengWuShouTi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 1:链接数据库 2:经典数据库 3:文献数据库 */
    @Excel(name = "1:链接数据库 2:经典数据库 3:文献数据库")
    private Long shengWuLeiXing;

    /** 受体名称 */
    @Excel(name = "受体名称")
    private String shouTiMingCheng;

    /** 结构 */
    @Excel(name = "结构")
    private String jieGou;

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

    /** 英文名称 */
    @Excel(name = "英文名称")
    private String yingWenMingCheng;

    /** 一级结构 */
    @Excel(name = "一级结构")
    private String yiJi;

    /** 二级结构 */
    @Excel(name = "二级结构")
    private String erJi;

    /** 三级结构 */
    @Excel(name = "三级结构")
    private String sanJi;

    /** 原代细胞 */
    @Excel(name = "原代细胞")
    private String yuanDaiXiBao;

    /** 主要配体 */
    @Excel(name = "主要配体")
    private String zhuYaoPeiTi;

    /** 类型 */
    @Excel(name = "类型")
    private Long yLeiXing;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setShengWuLeiXing(Long shengWuLeiXing) 
    {
        this.shengWuLeiXing = shengWuLeiXing;
    }

    public Long getShengWuLeiXing() 
    {
        return shengWuLeiXing;
    }
    public void setShouTiMingCheng(String shouTiMingCheng) 
    {
        this.shouTiMingCheng = shouTiMingCheng;
    }

    public String getShouTiMingCheng() 
    {
        return shouTiMingCheng;
    }
    public void setJieGou(String jieGou) 
    {
        this.jieGou = jieGou;
    }

    public String getJieGou() 
    {
        return jieGou;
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
    public void setYingWenMingCheng(String yingWenMingCheng) 
    {
        this.yingWenMingCheng = yingWenMingCheng;
    }

    public String getYingWenMingCheng() 
    {
        return yingWenMingCheng;
    }
    public void setYiJi(String yiJi) 
    {
        this.yiJi = yiJi;
    }

    public String getYiJi() 
    {
        return yiJi;
    }
    public void setErJi(String erJi) 
    {
        this.erJi = erJi;
    }

    public String getErJi() 
    {
        return erJi;
    }
    public void setSanJi(String sanJi) 
    {
        this.sanJi = sanJi;
    }

    public String getSanJi() 
    {
        return sanJi;
    }
    public void setYuanDaiXiBao(String yuanDaiXiBao) 
    {
        this.yuanDaiXiBao = yuanDaiXiBao;
    }

    public String getYuanDaiXiBao() 
    {
        return yuanDaiXiBao;
    }
    public void setZhuYaoPeiTi(String zhuYaoPeiTi) 
    {
        this.zhuYaoPeiTi = zhuYaoPeiTi;
    }

    public String getZhuYaoPeiTi() 
    {
        return zhuYaoPeiTi;
    }
    public void setyLeiXing(Long yLeiXing) 
    {
        this.yLeiXing = yLeiXing;
    }

    public Long getyLeiXing() 
    {
        return yLeiXing;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("shengWuLeiXing", getShengWuLeiXing())
            .append("shouTiMingCheng", getShouTiMingCheng())
            .append("jieGou", getJieGou())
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
            .append("yingWenMingCheng", getYingWenMingCheng())
            .append("yiJi", getYiJi())
            .append("erJi", getErJi())
            .append("sanJi", getSanJi())
            .append("yuanDaiXiBao", getYuanDaiXiBao())
            .append("zhuYaoPeiTi", getZhuYaoPeiTi())
            .append("yLeiXing", getyLeiXing())
            .toString();
    }
}
