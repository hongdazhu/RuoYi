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
import com.ruoyi.web.tdm.domain.TdmKdZhiShiKu;
import com.ruoyi.web.tdm.service.ITdmKdZhiShiKuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * KD值知识库管理Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmKdZhiShiKu")
public class TdmKdZhiShiKuController extends BaseController
{
    @Autowired
    private ITdmKdZhiShiKuService tdmKdZhiShiKuService;

    /**
     * 查询KD值知识库管理列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShiKu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmKdZhiShiKu tdmKdZhiShiKu)
    {
        startPage();
        List<TdmKdZhiShiKu> list = tdmKdZhiShiKuService.selectTdmKdZhiShiKuList(tdmKdZhiShiKu);
        return getDataTable(list);
    }

    /**
     * 导出KD值知识库管理列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShiKu:export')")
    @Log(title = "KD值知识库管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmKdZhiShiKu tdmKdZhiShiKu)
    {
        List<TdmKdZhiShiKu> list = tdmKdZhiShiKuService.selectTdmKdZhiShiKuList(tdmKdZhiShiKu);
        ExcelUtil<TdmKdZhiShiKu> util = new ExcelUtil<TdmKdZhiShiKu>(TdmKdZhiShiKu.class);
        util.exportExcel(response, list, "KD值知识库管理数据");
    }

    /**
     * 获取KD值知识库管理详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShiKu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmKdZhiShiKuService.selectTdmKdZhiShiKuById(id));
    }

    /**
     * 新增KD值知识库管理
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShiKu:add')")
    @Log(title = "KD值知识库管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmKdZhiShiKu tdmKdZhiShiKu)
    {
        return toAjax(tdmKdZhiShiKuService.insertTdmKdZhiShiKu(tdmKdZhiShiKu));
    }

    /**
     * 修改KD值知识库管理
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShiKu:edit')")
    @Log(title = "KD值知识库管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmKdZhiShiKu tdmKdZhiShiKu)
    {
        return toAjax(tdmKdZhiShiKuService.updateTdmKdZhiShiKu(tdmKdZhiShiKu));
    }

    /**
     * 删除KD值知识库管理
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShiKu:remove')")
    @Log(title = "KD值知识库管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmKdZhiShiKuService.deleteTdmKdZhiShiKuByIds(ids));
    }
}
