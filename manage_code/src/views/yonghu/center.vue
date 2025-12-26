<template>
  <div>
    <div class="center_view edit_form">
      <el-form ref="userinfoFormRef" :model="form" class="userinfo_form">
        <el-row>
          <el-col :span="12">
            <el-form-item label="用户账号" prop="yonghuzhanghao">
              <el-input v-model="user.yonghuzhanghao" class="list_inp" clearable placeholder="用户账号" readonly/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户密码" prop="yonghumima">
              <el-input v-model="user.yonghumima" class="list_inp" clearable placeholder="用户密码" readonly/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户姓名" prop="yonghuxingming">
              <el-input v-model="user.yonghuxingming" class="list_inp" clearable placeholder="用户姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="头像" prop="touxiang">
              <uploads
                  :fileUrls="user.touxiang?user.touxiang:''"
                  action="file/upload"
                  style="width: 100%;text-align: left;"
                  tip="请上传头像"
                  @change="yonghutouxiangUploadSuccess">
              </uploads>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="性别" prop="xingbie">
              <el-select
                  v-model="user.xingbie"
                  class="list_sel"
                  placeholder="请选择性别"
              >
                <el-option v-for="item in yonghuxingbieLists" :label="item" :value="item"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机号码" prop="shoujihaoma">
              <el-input v-model="user.shoujihaoma" class="list_inp" clearable placeholder="手机号码"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="车牌号" prop="chepaihao">
              <el-input v-model="user.chepaihao" class="list_inp" clearable placeholder="车牌号"/>
            </el-form-item>
          </el-col>
          <span class="formModel_btn_box">
						<el-button class='confirm_btn' type="primary" @click="onSubmit">保存</el-button>
					</span>
        </el-row>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import {getCurrentInstance, ref} from 'vue'
import {useStore} from 'vuex'

const store = useStore()
const context = getCurrentInstance()?.appContext.config.globalProperties;
const tableName = ref('yonghu')
const user = ref({})
const yonghuxingbieLists = ref([])
const init = () => {
  yonghuxingbieLists.value = "男,女".split(',')
}
const yonghutouxiangUploadSuccess = (fileUrls) => {
  user.value.touxiang = fileUrls;
}
const onSubmit = () => {
  if ((!user.value.yonghuzhanghao)) {
    context?.$toolUtil.message(`用户账号不能为空`, 'error')
    return false
  }
  if ((!user.value.yonghumima)) {
    context?.$toolUtil.message(`用户密码不能为空`, 'error')
    return false
  }
  if ((!user.value.yonghuxingming)) {
    context?.$toolUtil.message(`用户姓名不能为空`, 'error')
    return false
  }
  if (user.value.touxiang != null) {
    user.value.touxiang = user.value.touxiang.replace(new RegExp(context?.$config.url, "g"), "");
  }
  if ((user.value.shoujihaoma) && (!context?.$toolUtil.isMobile(user.value.shoujihaoma))) {
    context?.$toolUtil.message(`手机号码应输入手机格式`, 'error')
    return false
  }
  store.dispatch('user/update', user.value).then(res => {
    if (res?.data && res.data.code == 0) context?.$toolUtil.message('修改成功', 'success')
  })

}
const getInfo = () => {
  context?.$http({
    url: `${tableName.value}/session`,
    method: 'get'
  }).then(res => {
    user.value = res.data.data
    init()
  })
}
getInfo()
</script>

<style lang="scss" scoped>
// 表单
.userinfo_form {
  // form item
  :deep(.el-form-item) {
    // 内容盒子
    .el-form-item__content {
    }

    // 输入框
    .list_inp {
    }

    //下拉框样式
    .list_sel {
      //去掉默认样式
      .select-trigger {
        height: 100%;

        .el-input {
          height: 100%;
        }
      }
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

  // 按钮盒子
  .formModel_btn_box {
    // 确定按钮
    .confirm_btn {
    }

    // 确定按钮-悬浮
    .confirm_btn:hover {
    }
  }
}
</style>
