package com.ruoyi.web.tdmdata.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.entity.SysUser;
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
import com.ruoyi.web.tdmdata.domain.TdmXiaoHuaXiTong;
import com.ruoyi.web.tdmdata.service.ITdmXiaoHuaXiTongService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -34 消化系统药物Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmXiaoHuaXiTong")
public class TdmXiaoHuaXiTongController extends BaseController
{
    @Autowired
    private ITdmXiaoHuaXiTongService tdmXiaoHuaXiTongService;

    /**
     * 查询ID-05 -21 -34 消化系统药物列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmXiaoHuaXiTong:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmXiaoHuaXiTong tdmXiaoHuaXiTong)
    {
        startPage();
        List<TdmXiaoHuaXiTong> list = tdmXiaoHuaXiTongService.selectTdmXiaoHuaXiTongList(tdmXiaoHuaXiTong);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -34 消化系统药物列表
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmXiaoHuaXiTong:export')")
    @Log(title = "ID-05 -21 -34 消化系统药物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmXiaoHuaXiTong tdmXiaoHuaXiTong)
    {
        List<TdmXiaoHuaXiTong> list = tdmXiaoHuaXiTongService.selectTdmXiaoHuaXiTongList(tdmXiaoHuaXiTong);
        ExcelUtil<TdmXiaoHuaXiTong> util = new ExcelUtil<TdmXiaoHuaXiTong>(TdmXiaoHuaXiTong.class);
        util.exportExcel(response, list, "ID-05 -21 -34 消化系统药物数据");
    }

    /**
     * 获取ID-05 -21 -34 消化系统药物详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmXiaoHuaXiTong:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmXiaoHuaXiTongService.selectTdmXiaoHuaXiTongById(id));
    }

    /**
     * 新增ID-05 -21 -34 消化系统药物
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmXiaoHuaXiTong:add')")
    @Log(title = "ID-05 -21 -34 消化系统药物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmXiaoHuaXiTong tdmXiaoHuaXiTong)
    {
        return toAjax(tdmXiaoHuaXiTongService.insertTdmXiaoHuaXiTong(tdmXiaoHuaXiTong));
    }

    /**
     * 修改ID-05 -21 -34 消化系统药物
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmXiaoHuaXiTong:edit')")
    @Log(title = "ID-05 -21 -34 消化系统药物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmXiaoHuaXiTong tdmXiaoHuaXiTong)
    {
        return toAjax(tdmXiaoHuaXiTongService.updateTdmXiaoHuaXiTong(tdmXiaoHuaXiTong));
    }

    /**
     * 删除ID-05 -21 -34 消化系统药物
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmXiaoHuaXiTong:remove')")
    @Log(title = "ID-05 -21 -34 消化系统药物", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmXiaoHuaXiTongService.deleteTdmXiaoHuaXiTongByIds(ids));
    }
}
