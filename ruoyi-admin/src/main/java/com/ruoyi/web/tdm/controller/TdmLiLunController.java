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
import com.ruoyi.web.tdm.domain.TdmLiLun;
import com.ruoyi.web.tdm.service.ITdmLiLunService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 塔板理论Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmLiLun")
public class TdmLiLunController extends BaseController
{
    @Autowired
    private ITdmLiLunService tdmLiLunService;

    /**
     * 查询塔板理论列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLun:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmLiLun tdmLiLun)
    {
        startPage();
        List<TdmLiLun> list = tdmLiLunService.selectTdmLiLunList(tdmLiLun);
        return getDataTable(list);
    }

    /**
     * 导出塔板理论列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLun:export')")
    @Log(title = "塔板理论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmLiLun tdmLiLun)
    {
        List<TdmLiLun> list = tdmLiLunService.selectTdmLiLunList(tdmLiLun);
        ExcelUtil<TdmLiLun> util = new ExcelUtil<TdmLiLun>(TdmLiLun.class);
        util.exportExcel(response, list, "塔板理论数据");
    }

    /**
     * 获取塔板理论详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLun:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmLiLunService.selectTdmLiLunById(id));
    }

    /**
     * 新增塔板理论
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLun:add')")
    @Log(title = "塔板理论", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmLiLun tdmLiLun)
    {
        return toAjax(tdmLiLunService.insertTdmLiLun(tdmLiLun));
    }

    /**
     * 修改塔板理论
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLun:edit')")
    @Log(title = "塔板理论", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmLiLun tdmLiLun)
    {
        return toAjax(tdmLiLunService.updateTdmLiLun(tdmLiLun));
    }

    /**
     * 删除塔板理论
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmLiLun:remove')")
    @Log(title = "塔板理论", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmLiLunService.deleteTdmLiLunByIds(ids));
    }
}
