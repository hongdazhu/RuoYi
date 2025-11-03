package com.ruoyi.web.tdm.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.web.tdm.domain.TdmKangZhongLiuYaoWu;
import com.ruoyi.web.tdm.service.ITdmKangZhongLiuYaoWuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -36 抗肿瘤药物Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmKangZhongLiuYaoWu")
public class TdmKangZhongLiuYaoWuController extends BaseController
{
    @Autowired
    private ITdmKangZhongLiuYaoWuService tdmKangZhongLiuYaoWuService;

    /**
     * 查询ID-05 -21 -36 抗肿瘤药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangZhongLiuYaoWu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmKangZhongLiuYaoWu tdmKangZhongLiuYaoWu)
    {
        startPage();
        List<TdmKangZhongLiuYaoWu> list = tdmKangZhongLiuYaoWuService.selectTdmKangZhongLiuYaoWuList(tdmKangZhongLiuYaoWu);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -36 抗肿瘤药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangZhongLiuYaoWu:export')")
    @Log(title = "ID-05 -21 -36 抗肿瘤药物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmKangZhongLiuYaoWu tdmKangZhongLiuYaoWu)
    {
        List<TdmKangZhongLiuYaoWu> list = tdmKangZhongLiuYaoWuService.selectTdmKangZhongLiuYaoWuList(tdmKangZhongLiuYaoWu);
        ExcelUtil<TdmKangZhongLiuYaoWu> util = new ExcelUtil<TdmKangZhongLiuYaoWu>(TdmKangZhongLiuYaoWu.class);
        util.exportExcel(response, list, "ID-05 -21 -36 抗肿瘤药物数据");
    }

    /**
     * 获取ID-05 -21 -36 抗肿瘤药物详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangZhongLiuYaoWu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmKangZhongLiuYaoWuService.selectTdmKangZhongLiuYaoWuById(id));
    }

    /**
     * 新增ID-05 -21 -36 抗肿瘤药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangZhongLiuYaoWu:add')")
    @Log(title = "ID-05 -21 -36 抗肿瘤药物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmKangZhongLiuYaoWu tdmKangZhongLiuYaoWu)
    {
        return toAjax(tdmKangZhongLiuYaoWuService.insertTdmKangZhongLiuYaoWu(tdmKangZhongLiuYaoWu));
    }

    /**
     * 修改ID-05 -21 -36 抗肿瘤药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangZhongLiuYaoWu:edit')")
    @Log(title = "ID-05 -21 -36 抗肿瘤药物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmKangZhongLiuYaoWu tdmKangZhongLiuYaoWu)
    {
        return toAjax(tdmKangZhongLiuYaoWuService.updateTdmKangZhongLiuYaoWu(tdmKangZhongLiuYaoWu));
    }

    /**
     * 删除ID-05 -21 -36 抗肿瘤药物
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKangZhongLiuYaoWu:remove')")
    @Log(title = "ID-05 -21 -36 抗肿瘤药物", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmKangZhongLiuYaoWuService.deleteTdmKangZhongLiuYaoWuByIds(ids));
    }
}
