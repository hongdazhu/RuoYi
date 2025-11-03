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
import com.ruoyi.web.tdmdata.domain.TdmXunHuanXiTong;
import com.ruoyi.web.tdmdata.service.ITdmXunHuanXiTongService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -33 循环系统药物Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmXunHuanXiTong")
public class TdmXunHuanXiTongController extends BaseController
{
    @Autowired
    private ITdmXunHuanXiTongService tdmXunHuanXiTongService;

    /**
     * 查询ID-05 -21 -33 循环系统药物列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmXunHuanXiTong:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmXunHuanXiTong tdmXunHuanXiTong)
    {
        startPage();
        List<TdmXunHuanXiTong> list = tdmXunHuanXiTongService.selectTdmXunHuanXiTongList(tdmXunHuanXiTong);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -33 循环系统药物列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmXunHuanXiTong:export')")
    @Log(title = "ID-05 -21 -33 循环系统药物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmXunHuanXiTong tdmXunHuanXiTong)
    {
        List<TdmXunHuanXiTong> list = tdmXunHuanXiTongService.selectTdmXunHuanXiTongList(tdmXunHuanXiTong);
        ExcelUtil<TdmXunHuanXiTong> util = new ExcelUtil<TdmXunHuanXiTong>(TdmXunHuanXiTong.class);
        util.exportExcel(response, list, "ID-05 -21 -33 循环系统药物数据");
    }

    /**
     * 获取ID-05 -21 -33 循环系统药物详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmXunHuanXiTong:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmXunHuanXiTongService.selectTdmXunHuanXiTongById(id));
    }

    /**
     * 新增ID-05 -21 -33 循环系统药物
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmXunHuanXiTong:add')")
    @Log(title = "ID-05 -21 -33 循环系统药物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmXunHuanXiTong tdmXunHuanXiTong)
    {
        return toAjax(tdmXunHuanXiTongService.insertTdmXunHuanXiTong(tdmXunHuanXiTong));
    }

    /**
     * 修改ID-05 -21 -33 循环系统药物
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmXunHuanXiTong:edit')")
    @Log(title = "ID-05 -21 -33 循环系统药物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmXunHuanXiTong tdmXunHuanXiTong)
    {
        return toAjax(tdmXunHuanXiTongService.updateTdmXunHuanXiTong(tdmXunHuanXiTong));
    }

    /**
     * 删除ID-05 -21 -33 循环系统药物
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmXunHuanXiTong:remove')")
    @Log(title = "ID-05 -21 -33 循环系统药物", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmXunHuanXiTongService.deleteTdmXunHuanXiTongByIds(ids));
    }
}
