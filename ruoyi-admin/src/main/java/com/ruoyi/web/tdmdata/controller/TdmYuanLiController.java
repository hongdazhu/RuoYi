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
import com.ruoyi.web.tdmdata.domain.TdmYuanLi;
import com.ruoyi.web.tdmdata.service.ITdmYuanLiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 理论知识  原理Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmYuanLi")
public class TdmYuanLiController extends BaseController
{
    @Autowired
    private ITdmYuanLiService tdmYuanLiService;

    /**
     * 查询理论知识  原理列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYuanLi:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmYuanLi tdmYuanLi)
    {
        startPage();
        List<TdmYuanLi> list = tdmYuanLiService.selectTdmYuanLiList(tdmYuanLi);
        return getDataTable(list);
    }

    /**
     * 导出理论知识  原理列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYuanLi:export')")
    @Log(title = "理论知识  原理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmYuanLi tdmYuanLi)
    {
        List<TdmYuanLi> list = tdmYuanLiService.selectTdmYuanLiList(tdmYuanLi);
        ExcelUtil<TdmYuanLi> util = new ExcelUtil<TdmYuanLi>(TdmYuanLi.class);
        util.exportExcel(response, list, "理论知识  原理数据");
    }

    /**
     * 获取理论知识  原理详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYuanLi:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmYuanLiService.selectTdmYuanLiById(id));
    }

    /**
     * 新增理论知识  原理
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYuanLi:add')")
    @Log(title = "理论知识  原理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmYuanLi tdmYuanLi)
    {
        return toAjax(tdmYuanLiService.insertTdmYuanLi(tdmYuanLi));
    }

    /**
     * 修改理论知识  原理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYuanLi:edit')")
    @Log(title = "理论知识  原理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmYuanLi tdmYuanLi)
    {
        return toAjax(tdmYuanLiService.updateTdmYuanLi(tdmYuanLi));
    }

    /**
     * 删除理论知识  原理
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYuanLi:remove')")
    @Log(title = "理论知识  原理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmYuanLiService.deleteTdmYuanLiByIds(ids));
    }
}
