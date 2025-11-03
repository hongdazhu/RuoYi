package com.ruoyi.web.tdmdata.controller;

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
import com.ruoyi.web.tdmdata.domain.TdmZhongYaoZhuSheJi;
import com.ruoyi.web.tdmdata.service.ITdmZhongYaoZhuSheJiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-10 -21 中药注射剂Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmZhongYaoZhuSheJi")
public class TdmZhongYaoZhuSheJiController extends BaseController
{
    @Autowired
    private ITdmZhongYaoZhuSheJiService tdmZhongYaoZhuSheJiService;

    /**
     * 查询ID-10 -21 中药注射剂列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongYaoZhuSheJi:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmZhongYaoZhuSheJi tdmZhongYaoZhuSheJi)
    {
        startPage();
        List<TdmZhongYaoZhuSheJi> list = tdmZhongYaoZhuSheJiService.selectTdmZhongYaoZhuSheJiList(tdmZhongYaoZhuSheJi);
        return getDataTable(list);
    }

    /**
     * 导出ID-10 -21 中药注射剂列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongYaoZhuSheJi:export')")
    @Log(title = "ID-10 -21 中药注射剂", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmZhongYaoZhuSheJi tdmZhongYaoZhuSheJi)
    {
        List<TdmZhongYaoZhuSheJi> list = tdmZhongYaoZhuSheJiService.selectTdmZhongYaoZhuSheJiList(tdmZhongYaoZhuSheJi);
        ExcelUtil<TdmZhongYaoZhuSheJi> util = new ExcelUtil<TdmZhongYaoZhuSheJi>(TdmZhongYaoZhuSheJi.class);
        util.exportExcel(response, list, "ID-10 -21 中药注射剂数据");
    }

    /**
     * 获取ID-10 -21 中药注射剂详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongYaoZhuSheJi:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmZhongYaoZhuSheJiService.selectTdmZhongYaoZhuSheJiById(id));
    }

    /**
     * 新增ID-10 -21 中药注射剂
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongYaoZhuSheJi:add')")
    @Log(title = "ID-10 -21 中药注射剂", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmZhongYaoZhuSheJi tdmZhongYaoZhuSheJi)
    {
        return toAjax(tdmZhongYaoZhuSheJiService.insertTdmZhongYaoZhuSheJi(tdmZhongYaoZhuSheJi));
    }

    /**
     * 修改ID-10 -21 中药注射剂
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongYaoZhuSheJi:edit')")
    @Log(title = "ID-10 -21 中药注射剂", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmZhongYaoZhuSheJi tdmZhongYaoZhuSheJi)
    {
        return toAjax(tdmZhongYaoZhuSheJiService.updateTdmZhongYaoZhuSheJi(tdmZhongYaoZhuSheJi));
    }

    /**
     * 删除ID-10 -21 中药注射剂
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongYaoZhuSheJi:remove')")
    @Log(title = "ID-10 -21 中药注射剂", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmZhongYaoZhuSheJiService.deleteTdmZhongYaoZhuSheJiByIds(ids));
    }
}
