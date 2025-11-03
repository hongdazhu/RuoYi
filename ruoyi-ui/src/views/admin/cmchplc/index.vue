<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['admin:cmchplc:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['admin:cmchplc:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['admin:cmchplc:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['admin:cmchplc:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="cmchplcList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="维类型" align="center" prop="weiId" />
      <el-table-column label="分析物" align="center" prop="fenXiWu" />
      <el-table-column label="受体类型" align="center" prop="shouTiLeiXin" />
      <el-table-column label="色谱柱" align="center" prop="sePuZhu" />
      <el-table-column label="色谱仪" align="center" prop="sePuYi" />
<!--      <el-table-column label="审核" align="center" prop="shenHe" />-->
      <el-table-column label="处理状态" align="center" key="shenHe" id="colourType">
        <template slot-scope="scope">
          <el-button type="success">
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 0 ">未审核</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 1 ">已初审</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 2 ">已终审</span>
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['admin:cmchplc:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['admin:cmchplc:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改cmc_hplc对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="维类型" prop="weiId">
          <el-radio-group v-model="form.weiId" size="medium">
            <el-radio v-for="(item, index) in field101Options" :key="index" :label="item.value"
                      :disabled="item.disabled">{{item.label}}</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="分析物" prop="fenXiWu">
          <el-input v-model="form.fenXiWu" placeholder="请输入分析物" />
        </el-form-item>
        <el-form-item label="受体类型" prop="shouTiLeiXin">
          <el-input v-model="form.shouTiLeiXin" placeholder="请输入受体类型" />
        </el-form-item>
        <el-form-item label="细胞株" prop="xiBaoZhu">
          <el-input v-model="form.xiBaoZhu" placeholder="请输入细胞株" />
        </el-form-item>
        <el-form-item label="色谱柱" prop="sePuZhu">
          <el-input v-model="form.sePuZhu" placeholder="请输入色谱柱" />
        </el-form-item>
        <el-form-item label="流动相" prop="liuDongXiang">
          <el-input v-model="form.liuDongXiang" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="流速" prop="liuSu">
          <el-input v-model="form.liuSu" placeholder="请输入流速" />
        </el-form-item>
        <el-form-item label="柱温" prop="zhuWen">
          <el-input v-model="form.zhuWen" placeholder="请输入柱温" />
        </el-form-item>
        <el-form-item label="进样量" prop="jinYangLiagn">
          <el-input v-model="form.jinYangLiagn" placeholder="请输入进样量" />
        </el-form-item>
        <el-form-item label="检测波长" prop="jianCeBoChang">
          <el-input v-model="form.jianCeBoChang" placeholder="请输入检测波长" />
        </el-form-item>
        <el-form-item label="保留时间" prop="baoLiuShiJian">
          <el-input v-model="form.baoLiuShiJian" placeholder="请输入保留时间" />
        </el-form-item>
        <el-form-item label="色谱图">
          <image-upload v-model="form.sePuTu"/>
        </el-form-item>
        <el-form-item label="色谱仪" prop="sePuYi">
          <el-input v-model="form.sePuYi" placeholder="请输入色谱仪" />
        </el-form-item>
        <el-form-item label="样品前处理" prop="yangPinQian">
          <el-input v-model="form.yangPinQian" placeholder="请输入样品前处理" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCmchplc, getCmchplc, delCmchplc, addCmchplc, updateCmchplc,to_examine } from "@/api/admin/cmchplc";

export default {
  name: "Cmchplc",
  data() {
    return {
      typeIdArr: [
        {key: "10", label: "通用",},
        {key: "1001", label: "复杂体系",},
        {key: "1002", label: "肿瘤药物",},
        {key: "100101", label: "过敏物",}],
      field101Options: [{
        "label": "一维",
        "value": 1
      }, {
        "label": "二维",
        "value": 2
      }],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // cmc_hplc表格数据
      cmchplcList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        weiId: null,
        fenXiWu: null,
        shouTiLeiXin: null,
        xiBaoZhu: null,
        sePuZhu: null,
        liuDongXiang: null,
        liuSu: null,
        zhuWen: null,
        jinYangLiagn: null,
        jianCeBoChang: null,
        baoLiuShiJian: null,
        sePuTu: null,
        sePuYi: null,
        yangPinQian: null,
        shenHe: null,
        typeId: []
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询cmc_hplc列表 */
    getList() {
      this.loading = true;
      listCmchplc(this.queryParams).then(response => {
        this.cmchplcList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        weiId: 1,
        fenXiWu: null,
        shouTiLeiXin: null,
        xiBaoZhu: null,
        sePuZhu: null,
        liuDongXiang: null,
        liuSu: null,
        zhuWen: null,
        jinYangLiagn: null,
        jianCeBoChang: null,
        baoLiuShiJian: null,
        sePuTu: null,
        sePuYi: null,
        yangPinQian: null,
        createTime: null,
        updateTime: null,
        shenHe: null,
        typeId: ['10']
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_cmchplc');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_cmchplc');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加cmc_hplc";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCmchplc(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改cmc_hplc";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateCmchplc(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCmchplc(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除cmc_hplc编号为"' + ids + '"的数据项？').then(function() {
        return delCmchplc(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('admin/cmchplc/export', {
        ...this.queryParams
      }, `cmchplc_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
