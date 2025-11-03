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
import com.ruoyi.web.tdmdata.domain.TdmWaiZhouShenJing;
import com.ruoyi.web.tdmdata.service.ITdmWaiZhouShenJingService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -32 外周神经系统药物Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmWaiZhouShenJing")
public class TdmWaiZhouShenJingController extends BaseController
{
    @Autowired
    private ITdmWaiZhouShenJingService tdmWaiZhouShenJingService;

    /**
     * 查询ID-05 -21 -32 外周神经系统药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdmdata:TdmWaiZhouShenJing:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmWaiZhouShenJing tdmWaiZhouShenJing)
    {
        startPage();
        List<TdmWaiZhouShenJing> list = tdmWaiZhouShenJingService.selectTdmWaiZhouShenJingList(tdmWaiZhouShenJing);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -32 外周神经系统药物列表
     */
//    @PreAuthorize("@ss.hasPermi('tdmdata:TdmWaiZhouShenJing:export')")
    @Log(title = "ID-05 -21 -32 外周神经系统药物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmWaiZhouShenJing tdmWaiZhouShenJing)
    {
        List<TdmWaiZhouShenJing> list = tdmWaiZhouShenJingService.selectTdmWaiZhouShenJingList(tdmWaiZhouShenJing);
        ExcelUtil<TdmWaiZhouShenJing> util = new ExcelUtil<TdmWaiZhouShenJing>(TdmWaiZhouShenJing.class);
        util.exportExcel(response, list, "ID-05 -21 -32 外周神经系统药物数据");
    }

    /**
     * 获取ID-05 -21 -32 外周神经系统药物详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdmdata:TdmWaiZhouShenJing:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmWaiZhouShenJingService.selectTdmWaiZhouShenJingById(id));
    }

    /**
     * 新增ID-05 -21 -32 外周神经系统药物
     */
//    @PreAuthorize("@ss.hasPermi('tdmdata:TdmWaiZhouShenJing:add')")
    @Log(title = "ID-05 -21 -32 外周神经系统药物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmWaiZhouShenJing tdmWaiZhouShenJing)
    {
        return toAjax(tdmWaiZhouShenJingService.insertTdmWaiZhouShenJing(tdmWaiZhouShenJing));
    }

    /**
     * 修改ID-05 -21 -32 外周神经系统药物
     */
//    @PreAuthorize("@ss.hasPermi('tdmdata:TdmWaiZhouShenJing:edit')")
    @Log(title = "ID-05 -21 -32 外周神经系统药物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmWaiZhouShenJing tdmWaiZhouShenJing)
    {
        return toAjax(tdmWaiZhouShenJingService.updateTdmWaiZhouShenJing(tdmWaiZhouShenJing));
    }

    /**
     * 删除ID-05 -21 -32 外周神经系统药物
     */
//    @PreAuthorize("@ss.hasPermi('tdmdata:TdmWaiZhouShenJing:remove')")
    @Log(title = "ID-05 -21 -32 外周神经系统药物", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmWaiZhouShenJingService.deleteTdmWaiZhouShenJingByIds(ids));
    }
}
