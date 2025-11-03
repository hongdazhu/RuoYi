package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * FDA数据库管理对象 tdm_fda
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmFda extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物 */
    @Excel(name = "10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物")
    private String typeId;

    /** 药品名称 */
    @Excel(name = "药品名称")
    private String yaoPinMingCheng;

    /** 适应症 */
    @Excel(name = "适应症")
    private String shiYingZheng;

    /** 活性成分 */
    @Excel(name = "活性成分")
    private String huoXingChengFen;

    /** 非活性成分 */
    @Excel(name = "非活性成分")
    private String feiHuoXingChengFen;

    /** 剂型 */
    @Excel(name = "剂型")
    private String jiXingGuiGe;

    /** 给药途径 */
    @Excel(name = "给药途径")
    private String geiYao;

    /** 规格 */
    @Excel(name = "规格")
    private String guiGe;

    /** 分子结构 */
    @Excel(name = "分子结构")
    private String fenZiJieGou;

    /** 物理特性 */
    @Excel(name = "物理特性")
    private String wuLiTeXing;

    /** 临床药理学反应 */
    @Excel(name = "临床药理学反应")
    private String linChuangFanYing;

    /** 不良反应 */
    @Excel(name = "不良反应")
    private String buLiangFanYing;

    /** 禁忌症 */
    @Excel(name = "禁忌症")
    private String jinJiRenQun;

    /** 贮藏 */
    @Excel(name = "贮藏")
    private String zhuCang;

    /** 参考链接 */
    @Excel(name = "参考链接")
    private String canKaoLianJie;

    /** 参考附件 */
    @Excel(name = "参考附件")
    private String canKaoFuJian;

    /** 1：未审核 2:初审-通过3：终审通过，注意初审、终审不通过统一设置为1 */
    @Excel(name = "1：未审核 2:初审-通过3：终审通过，注意初审、终审不通过统一设置为1")
    private Integer state;

    /** 初审意见 */
    @Excel(name = "初审意见")
    private String chuShenYiJian;

    /** 终审意见 */
    @Excel(name = "终审意见")
    private String zhongShenYiJian;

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

    /** 审核状态 */
    @Excel(name = "审核状态")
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
    public void setYaoPinMingCheng(String yaoPinMingCheng) 
    {
        this.yaoPinMingCheng = yaoPinMingCheng;
    }

    public String getYaoPinMingCheng() 
    {
        return yaoPinMingCheng;
    }
    public void setShiYingZheng(String shiYingZheng) 
    {
        this.shiYingZheng = shiYingZheng;
    }

    public String getShiYingZheng() 
    {
        return shiYingZheng;
    }
    public void setHuoXingChengFen(String huoXingChengFen) 
    {
        this.huoXingChengFen = huoXingChengFen;
    }

    public String getHuoXingChengFen() 
    {
        return huoXingChengFen;
    }
    public void setFeiHuoXingChengFen(String feiHuoXingChengFen) 
    {
        this.feiHuoXingChengFen = feiHuoXingChengFen;
    }

    public String getFeiHuoXingChengFen() 
    {
        return feiHuoXingChengFen;
    }
    public void setJiXingGuiGe(String jiXingGuiGe) 
    {
        this.jiXingGuiGe = jiXingGuiGe;
    }

    public String getJiXingGuiGe() 
    {
        return jiXingGuiGe;
    }
    public void setGeiYao(String geiYao) 
    {
        this.geiYao = geiYao;
    }

    public String getGeiYao() 
    {
        return geiYao;
    }
    public void setGuiGe(String guiGe) 
    {
        this.guiGe = guiGe;
    }

    public String getGuiGe() 
    {
        return guiGe;
    }
    public void setFenZiJieGou(String fenZiJieGou) 
    {
        this.fenZiJieGou = fenZiJieGou;
    }

    public String getFenZiJieGou() 
    {
        return fenZiJieGou;
    }
    public void setWuLiTeXing(String wuLiTeXing) 
    {
        this.wuLiTeXing = wuLiTeXing;
    }

    public String getWuLiTeXing() 
    {
        return wuLiTeXing;
    }
    public void setLinChuangFanYing(String linChuangFanYing) 
    {
        this.linChuangFanYing = linChuangFanYing;
    }

    public String getLinChuangFanYing() 
    {
        return linChuangFanYing;
    }
    public void setBuLiangFanYing(String buLiangFanYing) 
    {
        this.buLiangFanYing = buLiangFanYing;
    }

    public String getBuLiangFanYing() 
    {
        return buLiangFanYing;
    }
    public void setJinJiRenQun(String jinJiRenQun) 
    {
        this.jinJiRenQun = jinJiRenQun;
    }

    public String getJinJiRenQun() 
    {
        return jinJiRenQun;
    }
    public void setZhuCang(String zhuCang) 
    {
        this.zhuCang = zhuCang;
    }

    public String getZhuCang() 
    {
        return zhuCang;
    }
    public void setCanKaoLianJie(String canKaoLianJie) 
    {
        this.canKaoLianJie = canKaoLianJie;
    }

    public String getCanKaoLianJie() 
    {
        return canKaoLianJie;
    }
    public void setCanKaoFuJian(String canKaoFuJian) 
    {
        this.canKaoFuJian = canKaoFuJian;
    }

    public String getCanKaoFuJian() 
    {
        return canKaoFuJian;
    }
    public void setState(Integer state) 
    {
        this.state = state;
    }

    public Integer getState() 
    {
        return state;
    }
    public void setChuShenYiJian(String chuShenYiJian) 
    {
        this.chuShenYiJian = chuShenYiJian;
    }

    public String getChuShenYiJian() 
    {
        return chuShenYiJian;
    }
    public void setZhongShenYiJian(String zhongShenYiJian) 
    {
        this.zhongShenYiJian = zhongShenYiJian;
    }

    public String getZhongShenYiJian() 
    {
        return zhongShenYiJian;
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
            .append("yaoPinMingCheng", getYaoPinMingCheng())
            .append("shiYingZheng", getShiYingZheng())
            .append("huoXingChengFen", getHuoXingChengFen())
            .append("feiHuoXingChengFen", getFeiHuoXingChengFen())
            .append("jiXingGuiGe", getJiXingGuiGe())
            .append("geiYao", getGeiYao())
            .append("guiGe", getGuiGe())
            .append("fenZiJieGou", getFenZiJieGou())
            .append("wuLiTeXing", getWuLiTeXing())
            .append("linChuangFanYing", getLinChuangFanYing())
            .append("buLiangFanYing", getBuLiangFanYing())
            .append("jinJiRenQun", getJinJiRenQun())
            .append("zhuCang", getZhuCang())
            .append("canKaoLianJie", getCanKaoLianJie())
            .append("canKaoFuJian", getCanKaoFuJian())
            .append("state", getState())
            .append("chuShenYiJian", getChuShenYiJian())
            .append("zhongShenYiJian", getZhongShenYiJian())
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
