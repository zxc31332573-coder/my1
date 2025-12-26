<template>
  <div>
    <el-dialog v-model="formVisible" :fullscreen='false' :title="formTitle" class="edit_form" destroy-on-close
               modal-class="edit_form_modal" width="80%">
      <el-form ref="formRef" :model="form" :rules="rules" class="formModel_form">
        <el-row>
          <el-col :span="12">
            <el-form-item label="设备编号" prop="shebeibianhao">
              <el-input v-model="form.shebeibianhao" :readonly="true" class="list_inp" placeholder="设备编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="shebeimingcheng">
              <el-input v-model="form.shebeimingcheng" :readonly="!isAdd||disabledForm.shebeimingcheng?true:false" class="list_inp"
                        placeholder="设备名称"
                        type="text"/>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="设备图片"
                          prop="shebeitupian"
            >
              <uploads
                  :disabled="!isAdd||disabledForm.shebeitupian?true:false"
                  :fileUrls="form.shebeitupian?form.shebeitupian:''"
                  action="file/upload"
                  style="width: 100%;text-align: left;"
                  tip="请上传设备图片"
                  @change="shebeitupianUploadSuccess">
              </uploads>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备型号" prop="shebeixinghao">
              <el-input v-model="form.shebeixinghao" :readonly="!isAdd||disabledForm.shebeixinghao?true:false" class="list_inp"
                        placeholder="设备型号"
                        type="text"/>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="设备位置" prop="shebeiweizhi">
              <el-input v-model="form.shebeiweizhi" :readonly="!isAdd||disabledForm.shebeiweizhi?true:false" class="list_inp"
                        placeholder="设备位置"
                        type="text"/>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="采购日期" prop="caigouriqi">
              <el-date-picker
                  v-model="form.caigouriqi"
                  :readonly="!isAdd||disabledForm.caigouriqi?true:false"
                  class="list_date"
                  format="YYYY 年 MM 月 DD 日"
                  placeholder="请选择采购日期"
                  type="datetime"
                  value-format="YYYY-MM-DD"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备状态" prop="shebeizhuangtai">
              <el-select
                  v-model="form.shebeizhuangtai"
                  :disabled="!isAdd||disabledForm.shebeizhuangtai?true:false"
                  class="list_sel"
                  placeholder="请选择设备状态"
              >
                <el-option v-for="(item,index) in shebeizhuangtaiLists" :label="item"
                           :value="item"
                >
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="注意事项" prop="zhuyishixiang">
              <el-input v-model="form.zhuyishixiang" :readonly="!isAdd||disabledForm.zhuyishixiang?true:false" placeholder="注意事项"
                        type="textarea"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="设备用途" prop="shebeiyongtu">
              <el-input v-model="form.shebeiyongtu" :readonly="!isAdd||disabledForm.shebeiyongtu?true:false" placeholder="设备用途"
                        type="textarea"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="设备详情" prop="shebeixiangqing">
              <editor :readonly="!isAdd||disabledForm.shebeixiangqing?true:false" :value="form.shebeixiangqing"
                      class="list_editor"
                      placeholder="请输入设备详情" @change="(e)=>editorChange(e,'shebeixiangqing')"></editor>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template v-if="isAdd||type=='logistics'||type=='reply'" #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
          >
						提交
					</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>
<script setup>
import {computed, defineEmits, getCurrentInstance, ref} from 'vue'
import {useStore} from 'vuex';

const store = useStore()
const user = computed(() => store.getters['user/session'])
const context = getCurrentInstance()?.appContext.config.globalProperties;
const emit = defineEmits(['formModelChange'])
//基础信息
const tableName = 'shebeixinxi'
const formName = '设备信息'
//基础信息
//form表单
const form = ref({})
const disabledForm = ref({
  shebeibianhao: false,
  shebeimingcheng: false,
  shebeitupian: false,
  shebeixinghao: false,
  shebeiweizhi: false,
  zhuyishixiang: false,
  shebeiyongtu: false,
  shebeixiangqing: false,
  caigouriqi: false,
  shebeizhuangtai: false,
})
const formVisible = ref(false)
const isAdd = ref(false)
const formTitle = ref('')
//表单验证
//匹配整数
const validateIntNumber = (rule, value, callback) => {
  if (!value) {
    callback();
  } else if (!context?.$toolUtil.isIntNumer(value)) {
    callback(new Error("请输入整数"));
  } else {
    callback();
  }
}
//匹配数字
const validateNumber = (rule, value, callback) => {
  if (!value) {
    callback();
  } else if (!context?.$toolUtil.isNumber(value)) {
    callback(new Error("请输入数字"));
  } else {
    callback();
  }
}
//匹配手机号码
const validateMobile = (rule, value, callback) => {
  if (!value) {
    callback();
  } else if (!context?.$toolUtil.isMobile(value)) {
    callback(new Error("请输入正确的手机号码"));
  } else {
    callback();
  }
}
//匹配电话号码
const validatePhone = (rule, value, callback) => {
  if (!value) {
    callback();
  } else if (!context?.$toolUtil.isPhone(value)) {
    callback(new Error("请输入正确的电话号码"));
  } else {
    callback();
  }
}
//匹配邮箱
const validateEmail = (rule, value, callback) => {
  if (!value) {
    callback();
  } else if (!context?.$toolUtil.isEmail(value)) {
    callback(new Error("请输入正确的邮箱地址"));
  } else {
    callback();
  }
}
//匹配身份证
const validateIdCard = (rule, value, callback) => {
  if (!value) {
    callback();
  } else if (!context?.$toolUtil.checkIdCard(value)) {
    callback(new Error("请输入正确的身份证号码"));
  } else {
    callback();
  }
}
//匹配网站地址
const validateUrl = (rule, value, callback) => {
  if (!value) {
    callback();
  } else if (!context?.$toolUtil.isURL(value)) {
    callback(new Error("请输入正确的URL地址"));
  } else {
    callback();
  }
}
const rules = ref({
  shebeibianhao: [],
  shebeimingcheng: [
    {required: true, message: '请输入', trigger: 'blur'},
  ],
  shebeitupian: [],
  shebeixinghao: [
    {required: true, message: '请输入', trigger: 'blur'},
  ],
  shebeiweizhi: [],
  zhuyishixiang: [],
  shebeiyongtu: [],
  shebeixiangqing: [],
  caigouriqi: [],
  shebeizhuangtai: [],
})
//表单验证

const formRef = ref(null)
const id = ref(0)
const type = ref('')
//设备图片上传回调
const shebeitupianUploadSuccess = (e) => {
  form.value.shebeitupian = e
}
//设备状态列表
const shebeizhuangtaiLists = ref([])

//获取唯一标识
const getUUID = () => {
  return new Date().getTime();
}
//重置
const resetForm = () => {
  form.value = {
    shebeibianhao: getUUID(),
    shebeimingcheng: '',
    shebeitupian: '',
    shebeixinghao: '',
    shebeiweizhi: '',
    zhuyishixiang: '',
    shebeiyongtu: '',
    shebeixiangqing: '',
    caigouriqi: '',
    shebeizhuangtai: '',
  }
}
//获取info
const getInfo = () => {
  context?.$http({
    url: `${tableName}/info/${id.value}`,
    method: 'get'
  }).then(res => {
    let reg = new RegExp('../../../file', 'g')
    res.data.data.shebeixiangqing = res.data.data.shebeixiangqing ? (res.data.data.shebeixiangqing.replace(reg, '../../../project/file')) : '';
    form.value = res.data.data
    formVisible.value = true
  })
}
const crossRow = ref('')
const crossTable = ref('')
const crossTips = ref('')
const crossColumnName = ref('')
const crossColumnValue = ref('')
//初始化
const init = (formId = null, formType = 'add', formNames = '', row = null, table = null, statusColumnName = null, tips = null, statusColumnValue = null) => {
  resetForm()
  if (formId) {
    id.value = formId
    type.value = formType
  }
  if (formType == 'add') {
    isAdd.value = true
    formTitle.value = '新增' + formName
    formVisible.value = true
  } else if (formType == 'info') {
    isAdd.value = false
    formTitle.value = '查看' + formName
    getInfo()
  } else if (formType == 'edit') {
    isAdd.value = true
    formTitle.value = '修改' + formName
    getInfo()
  } else if (formType == 'cross') {
    isAdd.value = true
    formTitle.value = formNames
    // getInfo()
    for (let x in row) {
      if (x == 'shebeibianhao') {
        form.value.shebeibianhao = row[x];
        disabledForm.value.shebeibianhao = true;
        continue;
      }
      if (x == 'shebeimingcheng') {
        form.value.shebeimingcheng = row[x];
        disabledForm.value.shebeimingcheng = true;
        continue;
      }
      if (x == 'shebeitupian') {
        form.value.shebeitupian = row[x];
        disabledForm.value.shebeitupian = true;
        continue;
      }
      if (x == 'shebeixinghao') {
        form.value.shebeixinghao = row[x];
        disabledForm.value.shebeixinghao = true;
        continue;
      }
      if (x == 'shebeiweizhi') {
        form.value.shebeiweizhi = row[x];
        disabledForm.value.shebeiweizhi = true;
        continue;
      }
      if (x == 'zhuyishixiang') {
        form.value.zhuyishixiang = row[x];
        disabledForm.value.zhuyishixiang = true;
        continue;
      }
      if (x == 'shebeiyongtu') {
        form.value.shebeiyongtu = row[x];
        disabledForm.value.shebeiyongtu = true;
        continue;
      }
      if (x == 'shebeixiangqing') {
        form.value.shebeixiangqing = row[x];
        disabledForm.value.shebeixiangqing = true;
        continue;
      }
      if (x == 'caigouriqi') {
        form.value.caigouriqi = row[x];
        disabledForm.value.caigouriqi = true;
        continue;
      }
      if (x == 'shebeizhuangtai') {
        form.value.shebeizhuangtai = row[x];
        disabledForm.value.shebeizhuangtai = true;
        continue;
      }
    }
    if (row) {
      crossRow.value = row
    }
    if (table) {
      crossTable.value = table
    }
    if (tips) {
      crossTips.value = tips
    }
    if (statusColumnName) {
      crossColumnName.value = statusColumnName
    }
    if (statusColumnValue) {
      crossColumnValue.value = statusColumnValue
    }
    formVisible.value = true
  }

  context?.$http({
    url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
    method: 'get'
  }).then(res => {
    var json = res.data.data
  })
  shebeizhuangtaiLists.value = "正常,损坏".split(',')
}
//初始化
//声明父级调用
defineExpose({
  init
})
//关闭
const closeClick = () => {
  formVisible.value = false
}
//富文本
const editorChange = (e, name) => {
  form.value[name] = e
}
//提交
const save = async () => {
  if (form.value.shebeitupian != null) {
    form.value.shebeitupian = form.value.shebeitupian.replace(new RegExp(context?.$config.url, "g"), "");
  }
  var table = crossTable.value
  var objcross = JSON.parse(JSON.stringify(crossRow.value))
  let crossUserId = ''
  let crossRefId = ''
  let crossOptNum = ''
  if (type.value == 'cross') {
    if (crossColumnName.value != '') {
      if (!crossColumnName.value.startsWith('[')) {
        for (let o in objcross) {
          if (o == crossColumnName.value) {
            objcross[o] = crossColumnValue.value
          }
        }
        //修改跨表数据
        changeCrossData(objcross)
      } else {
        crossUserId = user.value.id
        crossRefId = objcross['id']
        crossOptNum = crossColumnName.value.replace(/\[/, "").replace(/\]/, "")
      }
    }
  }
  formRef.value.validate((valid) => {
    if (valid) {
      if (crossUserId && crossRefId) {
        form.value.crossuserid = crossUserId
        form.value.crossrefid = crossRefId
        let params = {
          page: 1,
          limit: 1000,
          crossuserid: form.value.crossuserid,
          crossrefid: form.value.crossrefid,
        }
        context?.$http({
          url: `${tableName}/page`,
          method: 'get',
          params: params
        }).then(res => {
          if (res.data.data.total >= crossOptNum) {
            context?.$toolUtil.message(`${crossTips.value}`, 'error')
            return false
          } else {
            context?.$http({
              url: `${tableName}/${!form.value.id ? "save" : "update"}`,
              method: 'post',
              data: form.value
            }).then(async res => {
              emit('formModelChange')
              context?.$toolUtil.message(`操作成功`, 'success')
              formVisible.value = false
            })
          }
        })
      } else {
        context?.$http({
          url: `${tableName}/${!form.value.id ? "save" : "update"}`,
          method: 'post',
          data: form.value
        }).then(async (res) => {
          emit('formModelChange')
          context?.$toolUtil.message(`操作成功`, 'success')
          formVisible.value = false
        })
      }
    } else {
      context.$message.error('请完善信息')
    }
  })
}
//修改跨表数据
const changeCrossData = async (row) => {
  if (type.value == 'cross') {
    await context?.$http({
      url: `${crossTable.value}/update`,
      method: 'post',
      data: row
    }).then(res => {
    })
  }
}
</script>
<style lang="scss" scoped>
// 表单
.formModel_form {
  // form item
  :deep(.el-form-item) {
    //label
    .el-form-item__label {
    }

    // 内容盒子
    .el-form-item__content {
      // 输入框
      .list_inp {
      }

      //日期选择器
      .list_date {
      }

      // 下拉框
      .list_sel {
        //去掉默认样式
        .select-trigger {
          height: 100%;

          .el-input {
            height: 100%;
          }
        }
      }

      // 富文本
      .list_editor {
      }

      // 长文本
      .el-textarea__inner {
      }

      //图片上传样式
      .el-upload-list {
        //提示语
        .el-upload__tip {
        }

        //外部盒子
        .el-upload--picture-card {
          //图标
          .el-icon {
          }
        }

        .el-upload-list__item {
        }
      }
    }
  }
}

// 按钮盒子
.formModel_btn_box {
  .cancel_btn {
  }

  .cancel_btn:hover {
  }

  .confirm_btn {
  }

  .confirm_btn:hover {
  }
}
</style>
