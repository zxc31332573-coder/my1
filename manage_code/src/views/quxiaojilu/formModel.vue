<template>
  <div>
    <el-dialog v-model="formVisible" :fullscreen='false' :title="formTitle" class="edit_form" destroy-on-close
               modal-class="edit_form_modal" width="80%">
      <el-form ref="formRef" :model="form" :rules="rules" class="formModel_form">
        <el-row>
          <el-col :span="12">
            <el-form-item label="车位编号" prop="cheweibianhao">
              <el-input v-model="form.cheweibianhao" :readonly="!isAdd||disabledForm.cheweibianhao?true:false" class="list_inp"
                        placeholder="车位编号"
                        type="text"/>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="车位位置" prop="cheweiweizhi">
              <el-input v-model="form.cheweiweizhi" :readonly="!isAdd||disabledForm.cheweiweizhi?true:false" class="list_inp"
                        placeholder="车位位置"
                        type="text"/>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="预约时间" prop="yuyueshijian">
              <el-input v-model="form.yuyueshijian" :readonly="!isAdd||disabledForm.yuyueshijian?true:false" class="list_inp"
                        placeholder="预约时间"
                        type="text"/>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="价格" prop="jiage">
              <el-input v-model="form.jiage" :readonly="!isAdd||disabledForm.jiage?true:false" class="list_inp"
                        placeholder="价格"
                        type="text"/>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="取消时间" prop="quxiaoshijian">
              <el-input v-model="form.quxiaoshijian" :readonly="!isAdd||disabledForm.quxiaoshijian?true:false" class="list_inp"
                        placeholder="取消时间"
                        type="text"/>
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
const tableName = 'quxiaojilu'
const formName = '取消记录'
//基础信息
//form表单
const form = ref({})
const disabledForm = ref({
  cheweibianhao: false,
  cheweiweizhi: false,
  yuyueshijian: false,
  jiage: false,
  quxiaoshijian: false,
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
  cheweibianhao: [],
  cheweiweizhi: [],
  yuyueshijian: [],
  jiage: [],
  quxiaoshijian: [],
})
//表单验证

const formRef = ref(null)
const id = ref(0)
const type = ref('')

//获取唯一标识
const getUUID = () => {
  return new Date().getTime();
}
//重置
const resetForm = () => {
  form.value = {
    cheweibianhao: '',
    cheweiweizhi: '',
    yuyueshijian: '',
    jiage: '',
    quxiaoshijian: '',
  }
}
//获取info
const getInfo = () => {
  context?.$http({
    url: `${tableName}/info/${id.value}`,
    method: 'get'
  }).then(res => {
    let reg = new RegExp('../../../file', 'g')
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
      if (x == 'cheweibianhao') {
        form.value.cheweibianhao = row[x];
        disabledForm.value.cheweibianhao = true;
        continue;
      }
      if (x == 'cheweiweizhi') {
        form.value.cheweiweizhi = row[x];
        disabledForm.value.cheweiweizhi = true;
        continue;
      }
      if (x == 'yuyueshijian') {
        form.value.yuyueshijian = row[x];
        disabledForm.value.yuyueshijian = true;
        continue;
      }
      if (x == 'jiage') {
        form.value.jiage = row[x];
        disabledForm.value.jiage = true;
        continue;
      }
      if (x == 'quxiaoshijian') {
        form.value.quxiaoshijian = row[x];
        disabledForm.value.quxiaoshijian = true;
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
