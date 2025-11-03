<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="受体名称" prop="shouTiMingCheng">
        <el-input
          v-model="queryParams.shouTiMingCheng"
          placeholder="请输入受体名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="英文名称" prop="yingWenMingCheng">
        <el-input
          v-model="queryParams.yingWenMingCheng"
          placeholder="请输入英文名称"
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
          v-hasPermi="['tdmdata:TdmYaoWuShouTi:add']"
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
          v-hasPermi="['tdmdata:TdmYaoWuShouTi:edit']"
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
          v-hasPermi="['tdmdata:TdmYaoWuShouTi:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdmdata:TdmYaoWuShouTi:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmYaoWuShouTiList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="类型" prop="yaoWuLeiXing" >
        <template slot-scope="scope">
          <span v-if="scope.row.yaoWuLeiXing == 1">Na+-K+-2Cl-同向转运体</span>
          <span v-if="scope.row.yaoWuLeiXing == 2">Na+-Cl-同向转运体</span>
          <span v-if="scope.row.yaoWuLeiXing == 3">肾上腺素受体</span>
          <span v-if="scope.row.yaoWuLeiXing == 4">H1组胺受体</span>
          <span v-if="scope.row.yaoWuLeiXing == 5">H2组胺受体</span>
          <span v-if="scope.row.yaoWuLeiXing == 6">乙酰胆碱受体</span>
          <span v-if="scope.row.yaoWuLeiXing == 7">促胃液素受体</span>
          <span v-if="scope.row.yaoWuLeiXing == 8">H+-K+-ATP酶受体</span>
          <span v-if="scope.row.yaoWuLeiXing == 9">五羟色胺受体</span>
          <span v-if="scope.row.yaoWuLeiXing == 10">多巴胺受体</span>
        </template>
      </el-table-column>
      <el-table-column label="受体名称" align="center" prop="shouTiMingCheng" />
      <el-table-column label="英文名称" align="center" prop="yingWenMingCheng" />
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
            v-hasPermi="['tdmdata:TdmYaoWuShouTi:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdmdata:TdmYaoWuShouTi:remove']"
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

    <!-- 添加或修改ID-09 -22 药物受体对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="类型" >
          <el-select v-model="form.yaoWuLeiXing" placeholder="请选择" style="width: 100%;">
            <el-option v-for="item in stateArr" :key="item.value" :label="item.label" :value="parseInt(item.value)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="受体名称" prop="shouTiMingCheng">
          <el-input v-model="form.shouTiMingCheng" placeholder="请输入受体名称" />
        </el-form-item>
        <el-form-item label="英文名称" prop="yingWenMingCheng">
          <el-input v-model="form.yingWenMingCheng" placeholder="请输入英文名称" />
        </el-form-item>
        <el-form-item label="一级结构" prop="yiJi">
          <el-input v-model="form.yiJi" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="二级结构" prop="erJi">
          <image-upload v-model="form.erJi"/>
        </el-form-item>
        <el-form-item label="三级结构" prop="sanJi">
          <image-upload v-model="form.sanJi"/>
        </el-form-item>
        <el-form-item label="原代细胞" prop="yuanDaiXiBao">
          <el-input v-model="form.yuanDaiXiBao" placeholder="请输入原代细胞" />
        </el-form-item>
        <el-form-item label="主要配体" prop="zhuYaoPeiTi">
          <el-input v-model="form.zhuYaoPeiTi" placeholder="请输入主要配体" />
        </el-form-item>
        <el-form-item label="分布特征" prop="fenBuTeZheng">
          <el-input v-model="form.fenBuTeZheng" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="生物学效应" prop="shengWuXueXiaoYing">
          <el-input v-model="form.shengWuXueXiaoYing" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="药物名称" prop="yaoWuMingCheng">
          <el-input v-model="form.yaoWuMingCheng" placeholder="请输入药物名称" />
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
import { listTdmYaoWuShouTi, getTdmYaoWuShouTi, delTdmYaoWuShouTi, addTdmYaoWuShouTi, updateTdmYaoWuShouTi ,to_examine} from "@/api/tdmdata/TdmYaoWuShouTiDigestion";

export default {
  name: "TdmYaoWuShouTiDigestion",
  data() {
    return {
      stateArr: [
        {value: '1',label: 'Na+-K+-2Cl-同向转运体'},
        {value: '2',label: 'Na+-Cl-同向转运体'},
        {value: '3',label: '肾上腺素受体'},
        {value: '4',label: 'H1组胺受体'},
        {value: '5',label: 'H2组胺受体'},
        {value: '6',label: '乙酰胆碱受体'},
        {value: '7',label: '促胃液素受体'},
        {value: '8',label: 'H+-K+-ATP酶受体'},
        {value: '9',label: '五羟色胺受体'},
        {value: '10',label: '多巴胺受体'}
      ],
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
      // ID-09 -22 药物受体表格数据
      TdmYaoWuShouTiList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        yaoWuLeiXing: null,
        shouTiMingCheng: null,
        yingWenMingCheng: null,
        yiJi: null,
        erJi: null,
        sanJi: null,
        yuanDaiXiBao: null,
        gaoBiaoDaXiBao: null,
        gongChengHua: null,
        zhuYaoPeiTi: null,
        fenBuTeZheng: null,
        shengWuXueXiaoYing: null,
        neiYuanXingPeiTi: null,
        yaoWuMingCheng: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        typeId: [],
        shenHe: null,
        leiXingW: null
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
    /** 查询ID-09 -22 药物受体列表 */
    getList() {
      this.loading = true;
      listTdmYaoWuShouTi(this.queryParams).then(response => {
        this.TdmYaoWuShouTiList = response.rows;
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
        yaoWuLeiXing: 1,
        shouTiMingCheng: null,
        yingWenMingCheng: null,
        yiJi: null,
        erJi: null,
        sanJi: null,
        yuanDaiXiBao: null,
        gaoBiaoDaXiBao: null,
        gongChengHua: null,
        zhuYaoPeiTi: null,
        fenBuTeZheng: null,
        shengWuXueXiaoYing: null,
        neiYuanXingPeiTi: null,
        yaoWuMingCheng: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        typeId: ['10'],
        shenHe: null,
        leiXingW: null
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
      this.title = "添加  药物受体";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmYaoWuShouTi(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改  药物受体";
      });
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_yao_wu_shou_ti');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_yao_wu_shou_ti');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmYaoWuShouTi(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmYaoWuShouTi(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除  药物受体编号为"' + ids + '"的数据项？').then(function() {
        return delTdmYaoWuShouTi(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdmdata/TdmYaoWuShouTiDigestion/export', {
        ...this.queryParams
      }, `TdmYaoWuShouTi_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
