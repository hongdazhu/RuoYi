package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CMC对象 tdm_cmc
 * 
 * @author ruoyi
 * @date 2022-03-10
 */
public class TdmCmc extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 分析物 */
    @Excel(name = "分析物")
    private String fenXiWu;

    /** 受体类型 */
    @Excel(name = "受体类型")
    private String shouTiLeiXing;

    /** 细胞株 */
    @Excel(name = "细胞株")
    private String xiBaoZhu;

    /** 色谱柱 */
    @Excel(name = "色谱柱")
    private String sePuZhu;

    /** 流速 */
    @Excel(name = "流速")
    private String liuSu;

    /** 柱温 */
    @Excel(name = "柱温")
    private String zhuWen;

    /** 进样量 */
    @Excel(name = "进样量")
    private String jinYangLiang;

    /** 检查波长 */
    @Excel(name = "检查波长")
    private String jianCeBoChang;

    /** 色谱图 */
    @Excel(name = "色谱图")
    private String sePuTu;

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

    /** 10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物 */
    @Excel(name = "10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物")
    private String typeId;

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
    public void setFenXiWu(String fenXiWu) 
    {
        this.fenXiWu = fenXiWu;
    }

    public String getFenXiWu() 
    {
        return fenXiWu;
    }
    public void setShouTiLeiXing(String shouTiLeiXing) 
    {
        this.shouTiLeiXing = shouTiLeiXing;
    }

    public String getShouTiLeiXing() 
    {
        return shouTiLeiXing;
    }
    public void setXiBaoZhu(String xiBaoZhu) 
    {
        this.xiBaoZhu = xiBaoZhu;
    }

    public String getXiBaoZhu() 
    {
        return xiBaoZhu;
    }
    public void setSePuZhu(String sePuZhu) 
    {
        this.sePuZhu = sePuZhu;
    }

    public String getSePuZhu() 
    {
        return sePuZhu;
    }
    public void setLiuSu(String liuSu) 
    {
        this.liuSu = liuSu;
    }

    public String getLiuSu() 
    {
        return liuSu;
    }
    public void setZhuWen(String zhuWen) 
    {
        this.zhuWen = zhuWen;
    }

    public String getZhuWen() 
    {
        return zhuWen;
    }
    public void setJinYangLiang(String jinYangLiang) 
    {
        this.jinYangLiang = jinYangLiang;
    }

    public String getJinYangLiang() 
    {
        return jinYangLiang;
    }
    public void setJianCeBoChang(String jianCeBoChang) 
    {
        this.jianCeBoChang = jianCeBoChang;
    }

    public String getJianCeBoChang() 
    {
        return jianCeBoChang;
    }
    public void setSePuTu(String sePuTu) 
    {
        this.sePuTu = sePuTu;
    }

    public String getSePuTu() 
    {
        return sePuTu;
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
            .append("fenXiWu", getFenXiWu())
            .append("shouTiLeiXing", getShouTiLeiXing())
            .append("xiBaoZhu", getXiBaoZhu())
            .append("sePuZhu", getSePuZhu())
            .append("liuSu", getLiuSu())
            .append("zhuWen", getZhuWen())
            .append("jinYangLiang", getJinYangLiang())
            .append("jianCeBoChang", getJianCeBoChang())
            .append("sePuTu", getSePuTu())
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
