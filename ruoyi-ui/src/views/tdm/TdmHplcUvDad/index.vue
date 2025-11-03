<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="分析物" prop="fenXiWu">
        <el-input
          v-model="queryParams.fenXiWu"
          placeholder="请输入分析物"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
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
          v-hasPermi="['tdm:TdmHplcUvDad:add']"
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
          v-hasPermi="['tdm:TdmHplcUvDad:edit']"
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
          v-hasPermi="['tdm:TdmHplcUvDad:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdm:TdmHplcUvDad:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmHplcUvDadList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="分析物" align="center" prop="fenXiWu" />
      <el-table-column label="受体类型" align="center" prop="shouTiLeiXing" />
      <el-table-column label="流动相" align="center" prop="liuDongXiang" />
      <el-table-column label="速率" align="center" prop="suLv" />
<!--      <el-table-column label="审核" align="center" prop="shenHe" />-->
      <el-table-column label="审核状态" align="center" key="shenHe" id="colourType">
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
            v-hasPermi="['tdm:TdmHplcUvDad:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdm:TdmHplcUvDad:remove']"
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

    <!-- 添加或修改HPLC-UV/DAD对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="分析物" prop="fenXiWu">
          <el-input v-model="form.fenXiWu" placeholder="请输入分析物" />
        </el-form-item>
        <el-form-item label="受体类型" prop="shouTiLeiXing">
          <el-input v-model="form.shouTiLeiXing" placeholder="请输入受体类型" />
        </el-form-item>
        <el-form-item label="细胞株" prop="xiBaoZhu">
          <el-input v-model="form.xiBaoZhu" placeholder="请输入细胞株" />
        </el-form-item>
        <el-form-item label="色谱仪" prop="sePuYi">
          <el-input v-model="form.sePuYi" placeholder="请输入色谱仪" />
        </el-form-item>
        <el-form-item label="样品前处理" prop="yangPinQianChuLi">
          <el-input v-model="form.yangPinQianChuLi" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="色谱柱" prop="sePuZhu">
          <el-input v-model="form.sePuZhu" placeholder="请输入色谱柱" />
        </el-form-item>
        <el-form-item label="流动相" prop="liuDongXiang">
          <el-input v-model="form.liuDongXiang" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="速率" prop="suLv">
          <el-input v-model="form.suLv" placeholder="请输入速率" />
        </el-form-item>
        <el-form-item label="柱温" prop="zhuWen">
          <el-input v-model="form.zhuWen" placeholder="请输入柱温" />
        </el-form-item>
        <el-form-item label="进样量" prop="jinYangLiang">
          <el-input v-model="form.jinYangLiang" placeholder="请输入进样量" />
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
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTdmHplcUvDad, getTdmHplcUvDad, delTdmHplcUvDad, addTdmHplcUvDad, updateTdmHplcUvDad ,to_examine} from "@/api/tdm/TdmHplcUvDad";

export default {
  name: "TdmHplcUvDad",
  data() {
    return {
      typeIdArr: [
        {key: "10", label: "通用",},
        {key: "1001", label: "复杂体系",},
        {key: "1002", label: "肿瘤药物",},
        {key: "100101", label: "过敏物",}],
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
      // HPLC-UV/DAD表格数据
      TdmHplcUvDadList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        fenXiWu: null,
        shouTiLeiXing: null,
        xiBaoZhu: null,
        sePuYi: null,
        yangPinQianChuLi: null,
        sePuZhu: null,
        liuDongXiang: null,
        suLv: null,
        zhuWen: null,
        jinYangLiang: null,
        jianCeBoChang: null,
        baoLiuShiJian: null,
        sePuTu: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        typeId: [],
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        fenXiWu: [
          { required: true, message: "分析物不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询HPLC-UV/DAD列表 */
    getList() {
      this.loading = true;
      listTdmHplcUvDad(this.queryParams).then(response => {
        this.TdmHplcUvDadList = response.rows;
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
        fenXiWu: null,
        shouTiLeiXing: null,
        xiBaoZhu: null,
        sePuYi: null,
        yangPinQianChuLi: null,
        sePuZhu: null,
        liuDongXiang: null,
        suLv: null,
        zhuWen: null,
        jinYangLiang: null,
        jianCeBoChang: null,
        baoLiuShiJian: null,
        sePuTu: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        typeId: [],
        shenHe: null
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
      this.title = "添加CMC";
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_hplc_uv_dad');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_hplc_uv_dad');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmHplcUvDad(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改CMC";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmHplcUvDad(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmHplcUvDad(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除CMC编号为"' + ids + '"的数据项？').then(function() {
        return delTdmHplcUvDad(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdm/TdmHplcUvDad/export', {
        ...this.queryParams
      }, `TdmHplcUvDad_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
