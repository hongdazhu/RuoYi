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
import com.ruoyi.web.tdm.domain.TdmHuaYaoZhuSheJi;
import com.ruoyi.web.tdm.service.ITdmHuaYaoZhuSheJiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-10 -22 化药注射剂Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmHuaYaoZhuSheJi")
public class TdmHuaYaoZhuSheJiController extends BaseController
{
    @Autowired
    private ITdmHuaYaoZhuSheJiService tdmHuaYaoZhuSheJiService;

    /**
     * 查询ID-10 -22 化药注射剂列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaYaoZhuSheJi:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmHuaYaoZhuSheJi tdmHuaYaoZhuSheJi)
    {
        startPage();
        List<TdmHuaYaoZhuSheJi> list = tdmHuaYaoZhuSheJiService.selectTdmHuaYaoZhuSheJiList(tdmHuaYaoZhuSheJi);
        return getDataTable(list);
    }

    /**
     * 导出ID-10 -22 化药注射剂列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaYaoZhuSheJi:export')")
    @Log(title = "ID-10 -22 化药注射剂", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmHuaYaoZhuSheJi tdmHuaYaoZhuSheJi)
    {
        List<TdmHuaYaoZhuSheJi> list = tdmHuaYaoZhuSheJiService.selectTdmHuaYaoZhuSheJiList(tdmHuaYaoZhuSheJi);
        ExcelUtil<TdmHuaYaoZhuSheJi> util = new ExcelUtil<TdmHuaYaoZhuSheJi>(TdmHuaYaoZhuSheJi.class);
        util.exportExcel(response, list, "ID-10 -22 化药注射剂数据");
    }

    /**
     * 获取ID-10 -22 化药注射剂详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaYaoZhuSheJi:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmHuaYaoZhuSheJiService.selectTdmHuaYaoZhuSheJiById(id));
    }

    /**
     * 新增ID-10 -22 化药注射剂
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaYaoZhuSheJi:add')")
    @Log(title = "ID-10 -22 化药注射剂", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmHuaYaoZhuSheJi tdmHuaYaoZhuSheJi)
    {
        return toAjax(tdmHuaYaoZhuSheJiService.insertTdmHuaYaoZhuSheJi(tdmHuaYaoZhuSheJi));
    }

    /**
     * 修改ID-10 -22 化药注射剂
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaYaoZhuSheJi:edit')")
    @Log(title = "ID-10 -22 化药注射剂", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmHuaYaoZhuSheJi tdmHuaYaoZhuSheJi)
    {
        return toAjax(tdmHuaYaoZhuSheJiService.updateTdmHuaYaoZhuSheJi(tdmHuaYaoZhuSheJi));
    }

    /**
     * 删除ID-10 -22 化药注射剂
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaYaoZhuSheJi:remove')")
    @Log(title = "ID-10 -22 化药注射剂", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmHuaYaoZhuSheJiService.deleteTdmHuaYaoZhuSheJiByIds(ids));
    }
}
