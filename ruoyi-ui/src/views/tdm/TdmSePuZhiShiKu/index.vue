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
          v-hasPermi="['tdm:TdmSePuZhiShiKu:add']"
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
          v-hasPermi="['tdm:TdmSePuZhiShiKu:edit']"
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
          v-hasPermi="['tdm:TdmSePuZhiShiKu:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdm:TdmSePuZhiShiKu:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmSePuZhiShiKuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="分析物" align="center" prop="fenXiWu" />
      <el-table-column label="色谱柱" align="center" prop="sePuZhu" />
      <el-table-column label="流动相" align="center" prop="liuDongXiang" />
      <el-table-column label="流速" align="center" prop="liuSu" />
      <el-table-column label="柱温" align="center" prop="zhuWen" />
      <el-table-column label="进样量" align="center" prop="jinYangLiang" />
      <el-table-column label="波长" align="center" prop="boChang" />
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
            v-hasPermi="['tdm:TdmSePuZhiShiKu:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdm:TdmSePuZhiShiKu:remove']"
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

    <!-- 添加或修改色谱知识库管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="分析物" prop="fenXiWu">
          <el-input v-model="form.fenXiWu" placeholder="请输入分析物" />
        </el-form-item>
        <el-form-item label="色谱柱" prop="sePuZhu">
          <el-input v-model="form.sePuZhu" placeholder="请输入色谱柱" />
        </el-form-item>
        <el-form-item label="流动相" prop="liuDongXiang">
          <el-input v-model="form.liuDongXiang" placeholder="请输入流动相" />
        </el-form-item>
        <el-form-item label="流速" prop="liuSu">
          <el-input v-model="form.liuSu" placeholder="请输入流速" />
        </el-form-item>
        <el-form-item label="柱温" prop="zhuWen">
          <el-input v-model="form.zhuWen" placeholder="请输入柱温" />
        </el-form-item>
        <el-form-item label="进样量" prop="jinYangLiang">
          <el-input v-model="form.jinYangLiang" placeholder="请输入进样量" />
        </el-form-item>
        <el-form-item label="波长" prop="boChang">
          <el-input v-model="form.boChang" placeholder="请输入波长" />
        </el-form-item>
        <el-form-item label="参考链接" prop="canKaoLianJie">
          <el-input v-model="form.canKaoLianJie" placeholder="请输入参考链接" />
        </el-form-item>
        <el-form-item label="参考附件">
          <file-upload v-model="form.canKaoFuJian"/>
        </el-form-item>
        <el-form-item label="备注" prop="beiZhu">
          <el-input v-model="form.beiZhu" placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="保留时间" prop="baoLiuShiJian">
          <el-date-picker clearable
            v-model="form.baoLiuShiJian"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择保留时间">
          </el-date-picker>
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
import { listTdmSePuZhiShiKu, getTdmSePuZhiShiKu, delTdmSePuZhiShiKu, addTdmSePuZhiShiKu, updateTdmSePuZhiShiKu,to_examine } from "@/api/tdm/TdmSePuZhiShiKu";

export default {
  name: "TdmSePuZhiShiKu",
  data() {
    return {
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
      // 色谱知识库管理表格数据
      TdmSePuZhiShiKuList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeId: null,
        fenXiWu: null,
        sePuZhu: null,
        liuDongXiang: null,
        liuSu: null,
        zhuWen: null,
        jinYangLiang: null,
        boChang: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        beiZhu: null,
        baoLiuShiJian: null,
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        fenXiWu: [
          { required: true, message: "分析物不能为空", trigger: "blur" }
        ],
        sePuZhu: [
          { required: true, message: "色谱柱不能为空", trigger: "blur" }
        ],
        liuDongXiang: [
          { required: true, message: "流动相不能为空", trigger: "blur" }
        ],
        liuSu: [
          { required: true, message: "流速不能为空", trigger: "blur" }
        ],
        zhuWen: [
          { required: true, message: "柱温不能为空", trigger: "blur" }
        ],
        jinYangLiang: [
          { required: true, message: "进样量不能为空", trigger: "blur" }
        ],
        boChang: [
          { required: true, message: "波长不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询色谱知识库管理列表 */
    getList() {
      this.loading = true;
      listTdmSePuZhiShiKu(this.queryParams).then(response => {
        this.TdmSePuZhiShiKuList = response.rows;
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
        typeId: [],
        fenXiWu: null,
        sePuZhu: null,
        liuDongXiang: null,
        liuSu: null,
        zhuWen: null,
        jinYangLiang: null,
        boChang: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        beiZhu: null,
        baoLiuShiJian: null,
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
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_se_pu_zhi_shi_ku');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_se_pu_zhi_shi_ku');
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
      this.title = "添加色谱知识库管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmSePuZhiShiKu(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改色谱知识库管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmSePuZhiShiKu(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmSePuZhiShiKu(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除色谱知识库管理编号为"' + ids + '"的数据项？').then(function() {
        return delTdmSePuZhiShiKu(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdm/TdmSePuZhiShiKu/export', {
        ...this.queryParams
      }, `TdmSePuZhiShiKu_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
