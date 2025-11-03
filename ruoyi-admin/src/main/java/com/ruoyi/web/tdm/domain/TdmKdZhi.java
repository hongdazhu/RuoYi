package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * KD值数据库对象 tdm_kd_zhi
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmKdZhi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 检测方法 */
    @Excel(name = "检测方法")
    private String jianCeFangFa;

    /** 药物 */
    @Excel(name = "药物")
    private String yaoWu;

    /** 受体 */
    @Excel(name = "受体")
    private String shouTi;

    /** 受体材料 */
    @Excel(name = "受体材料")
    private String shouTiCaiLiao;

    /** kd值 */
    @Excel(name = "kd值")
    private String kdZhi;

    /** 文献 */
    @Excel(name = "文献")
    private String wenXian;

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
    public void setJianCeFangFa(String jianCeFangFa) 
    {
        this.jianCeFangFa = jianCeFangFa;
    }

    public String getJianCeFangFa() 
    {
        return jianCeFangFa;
    }
    public void setYaoWu(String yaoWu) 
    {
        this.yaoWu = yaoWu;
    }

    public String getYaoWu() 
    {
        return yaoWu;
    }
    public void setShouTi(String shouTi) 
    {
        this.shouTi = shouTi;
    }

    public String getShouTi() 
    {
        return shouTi;
    }
    public void setShouTiCaiLiao(String shouTiCaiLiao) 
    {
        this.shouTiCaiLiao = shouTiCaiLiao;
    }

    public String getShouTiCaiLiao() 
    {
        return shouTiCaiLiao;
    }
    public void setKdZhi(String kdZhi) 
    {
        this.kdZhi = kdZhi;
    }

    public String getKdZhi() 
    {
        return kdZhi;
    }
    public void setWenXian(String wenXian) 
    {
        this.wenXian = wenXian;
    }

    public String getWenXian() 
    {
        return wenXian;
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
            .append("jianCeFangFa", getJianCeFangFa())
            .append("yaoWu", getYaoWu())
            .append("shouTi", getShouTi())
            .append("shouTiCaiLiao", getShouTiCaiLiao())
            .append("kdZhi", getKdZhi())
            .append("wenXian", getWenXian())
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
