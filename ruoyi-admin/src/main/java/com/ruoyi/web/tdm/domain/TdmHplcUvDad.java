package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * HPLC-UV/DAD对象 tdm_hplc_uv_dad
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmHplcUvDad extends BaseEntity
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

    /** 色谱仪 */
    @Excel(name = "色谱仪")
    private String sePuYi;

    /** 样品前处理 */
    @Excel(name = "样品前处理")
    private String yangPinQianChuLi;

    /** 色谱柱 */
    @Excel(name = "色谱柱")
    private String sePuZhu;

    /** 流动相 */
    @Excel(name = "流动相")
    private String liuDongXiang;

    /** 速率 */
    @Excel(name = "速率")
    private String suLv;

    /** 柱温 */
    @Excel(name = "柱温")
    private String zhuWen;

    /** 进样量 */
    @Excel(name = "进样量")
    private String jinYangLiang;

    /** 检测波长 */
    @Excel(name = "检测波长")
    private String jianCeBoChang;

    /** 保留时间 */
    @Excel(name = "保留时间")
    private String baoLiuShiJian;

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
    public void setSePuYi(String sePuYi) 
    {
        this.sePuYi = sePuYi;
    }

    public String getSePuYi() 
    {
        return sePuYi;
    }
    public void setYangPinQianChuLi(String yangPinQianChuLi) 
    {
        this.yangPinQianChuLi = yangPinQianChuLi;
    }

    public String getYangPinQianChuLi() 
    {
        return yangPinQianChuLi;
    }
    public void setSePuZhu(String sePuZhu) 
    {
        this.sePuZhu = sePuZhu;
    }

    public String getSePuZhu() 
    {
        return sePuZhu;
    }
    public void setLiuDongXiang(String liuDongXiang) 
    {
        this.liuDongXiang = liuDongXiang;
    }

    public String getLiuDongXiang() 
    {
        return liuDongXiang;
    }
    public void setSuLv(String suLv) 
    {
        this.suLv = suLv;
    }

    public String getSuLv() 
    {
        return suLv;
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
    public void setBaoLiuShiJian(String baoLiuShiJian) 
    {
        this.baoLiuShiJian = baoLiuShiJian;
    }

    public String getBaoLiuShiJian() 
    {
        return baoLiuShiJian;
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
            .append("sePuYi", getSePuYi())
            .append("yangPinQianChuLi", getYangPinQianChuLi())
            .append("sePuZhu", getSePuZhu())
            .append("liuDongXiang", getLiuDongXiang())
            .append("suLv", getSuLv())
            .append("zhuWen", getZhuWen())
            .append("jinYangLiang", getJinYangLiang())
            .append("jianCeBoChang", getJianCeBoChang())
            .append("baoLiuShiJian", getBaoLiuShiJian())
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
