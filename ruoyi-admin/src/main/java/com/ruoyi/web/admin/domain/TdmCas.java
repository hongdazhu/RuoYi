package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CAS数据库管理对象 tdm_cas
 * 
 * @author ly
 * @date 2022-03-10
 */
public class TdmCas extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物 */
    @Excel(name = "10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物")
    private String typeId;

    /** cas号 */
    @Excel(name = "cas号")
    private String casNo;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String chanPinMingCheng;

    /** 英文名称 */
    @Excel(name = "英文名称")
    private String yingWenMingCheng;

    /** 分子式 */
    @Excel(name = "分子式")
    private String fenZiShi;

    /** 分子量 */
    @Excel(name = "分子量")
    private String fenZiLiang;

    /** 分子结构 */
    @Excel(name = "分子结构")
    private String fenZiJieGou;

    /** 物理特征 */
    @Excel(name = "物理特征")
    private String wuLiTeZheng;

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

    /** 审核状态  0:未审核 1:已初审 2:已终审 */
    @Excel(name = "审核状态  0:未审核 1:已初审 2:已终审")
    private Long shenHe;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }
    public void setCasNo(String casNo) 
    {
        this.casNo = casNo;
    }

    public String getCasNo() 
    {
        return casNo;
    }
    public void setChanPinMingCheng(String chanPinMingCheng) 
    {
        this.chanPinMingCheng = chanPinMingCheng;
    }

    public String getChanPinMingCheng() 
    {
        return chanPinMingCheng;
    }
    public void setYingWenMingCheng(String yingWenMingCheng) 
    {
        this.yingWenMingCheng = yingWenMingCheng;
    }

    public String getYingWenMingCheng() 
    {
        return yingWenMingCheng;
    }
    public void setFenZiShi(String fenZiShi) 
    {
        this.fenZiShi = fenZiShi;
    }

    public String getFenZiShi() 
    {
        return fenZiShi;
    }
    public void setFenZiLiang(String fenZiLiang) 
    {
        this.fenZiLiang = fenZiLiang;
    }

    public String getFenZiLiang() 
    {
        return fenZiLiang;
    }
    public void setFenZiJieGou(String fenZiJieGou) 
    {
        this.fenZiJieGou = fenZiJieGou;
    }

    public String getFenZiJieGou() 
    {
        return fenZiJieGou;
    }
    public void setWuLiTeZheng(String wuLiTeZheng) 
    {
        this.wuLiTeZheng = wuLiTeZheng;
    }

    public String getWuLiTeZheng() 
    {
        return wuLiTeZheng;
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
            .append("typeId", getTypeId())
            .append("casNo", getCasNo())
            .append("chanPinMingCheng", getChanPinMingCheng())
            .append("yingWenMingCheng", getYingWenMingCheng())
            .append("fenZiShi", getFenZiShi())
            .append("fenZiLiang", getFenZiLiang())
            .append("fenZiJieGou", getFenZiJieGou())
            .append("wuLiTeZheng", getWuLiTeZheng())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .toString();
    }
}
