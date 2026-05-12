# 全景统计项目接口文档

## 1. 接口信息

- 接口名称：全景统计项目查询
- 请求方式：`POST`
- 请求路径：`/project/qry/queryProjectPanoramaStatistics`
- Content-Type：`application/json`
- 返回格式：统一 `Result<T>` 结构

## 2. 请求参数

| 参数 | 类型 | 必填 | 默认值 | 说明 |
| --- | --- | --- | --- | --- |
| `year` | `String` | 否 | - | 年度，例如 `2026` |
| `yearType` | `String` | 否 | `KJND` | 年度口径：`KJND` 会计年度，`SBND` 申报年度 |
| `specialProjectCode` | `String` | 否 | - | 专项代码，精确查询 |
| `specialProjectName` | `String` | 否 | - | 专项名称，模糊查询 |
| `projectTypeCode` | `String` | 否 | - | 专项类型代码，精确查询 |
| `projectTypeName` | `String` | 否 | - | 专项类型名称，模糊查询 |
| `applyDeptCode` | `String` | 否 | - | 申报部门代码 |
| `useDeptCode` | `String` | 否 | - | 使用/责任部门代码 |
| `auditStatus` | `Integer` | 否 | - | 审核状态：`1` 已保存，`2` 已提交，`3` 审核中，`4` 已终审，`5` 已退回，`6` 暂存 |
| `flowStatus` | `Integer` | 否 | - | 流程状态：`1` 申报，`2` 论证，`3` 申购，`4` 签订，`5` 建设，`6` 验收，`7` 支付 |
| `applyStartTime` | `String` | 否 | - | 申报开始时间，格式 `yyyy-MM-dd HH:mm:ss` |
| `applyEndTime` | `String` | 否 | - | 申报结束时间，格式 `yyyy-MM-dd HH:mm:ss` |
| `keyword` | `String` | 否 | - | 模糊搜索项目编号、项目名称、专项名称 |
| `includeFund` | `Boolean` | 否 | `true` | 是否统计资金数据。传 `false` 时预算、合同、付款相关金额按 `0` 返回 |
| `includeChart` | `Boolean` | 否 | `false` | 是否返回图表数据 |
| `nearDueDays` | `Integer` | 否 | `30` | 即将到期天数 |
| `pageNum` | `Integer` | 否 | `1` | 当前页 |
| `pageSize` | `Integer` | 否 | `10` | 每页条数 |

## 3. 请求示例

```json
{
  "year": "2026",
  "yearType": "KJND",
  "specialProjectName": "信息化",
  "projectTypeCode": "",
  "projectTypeName": "",
  "applyDeptCode": "",
  "useDeptCode": "",
  "auditStatus": null,
  "flowStatus": null,
  "applyStartTime": "2026-01-01 00:00:00",
  "applyEndTime": "2026-12-31 23:59:59",
  "keyword": "",
  "includeFund": true,
  "includeChart": true,
  "nearDueDays": 30,
  "pageNum": 1,
  "pageSize": 10
}
```

## 4. 返回结构

```json
{
  "code": 200,
  "message": "操作成功",
  "success": true,
  "data": {
    "total": 1,
    "list": [],
    "summary": {},
    "charts": {}
  }
}
```

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `data.total` | `Long` | 当前查询条件下的总条数 |
| `data.list` | `Array` | 分页列表，按专项 + 年度聚合 |
| `data.summary` | `Object` | 当前查询条件下所有数据的合计，不受分页影响 |
| `data.charts` | `Object` | 图表数据；仅当 `includeChart = true` 时返回内容 |

## 5. 列表字段说明

`data.list[]` 和 `data.summary` 字段结构一致。

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `specialProjectCode` | `String` | 专项代码 |
| `specialProjectName` | `String` | 专项名称 |
| `year` | `String` | 年度 |
| `projectTypeCode` | `String` | 专项类型代码 |
| `projectTypeName` | `String` | 专项类型名称 |
| `projectCount` | `Integer` | 项目总数 |
| `applyAmountTotal` | `BigDecimal` | 申报金额合计 |
| `planBudgetTotal` | `BigDecimal` | 计划预算合计 |
| `executionBudgetTotal` | `BigDecimal` | 执行预算合计 |
| `contractAmountTotal` | `BigDecimal` | 已签合同金额 |
| `paidAmountTotal` | `BigDecimal` | 已付款金额 |
| `budgetBalance` | `BigDecimal` | 预算结余，`executionBudgetTotal - paidAmountTotal` |
| `budgetExecutionRate` | `String` | 预算执行率，已付款金额 / 执行预算 |
| `contractBudgetRate` | `String` | 合同占预算比例，已签合同金额 / 执行预算 |
| `paymentContractRate` | `String` | 付款占合同比例，已付款金额 / 已签合同金额 |
| `budgetApprovalRate` | `String` | 预算批复率，执行预算 / 计划预算 |
| `savedCount` | `Integer` | 已保存项目数 |
| `submittedCount` | `Integer` | 已提交项目数 |
| `auditingCount` | `Integer` | 审核中项目数 |
| `finalApprovedCount` | `Integer` | 已终审项目数 |
| `returnedCount` | `Integer` | 已退回项目数 |
| `temporaryCount` | `Integer` | 暂存项目数 |
| `finalApprovedRate` | `String` | 终审率，已终审项目数 / 项目总数 |
| `returnedRate` | `String` | 退回率，已退回项目数 / 项目总数 |
| `declareStageCount` | `Integer` | 申报阶段项目数 |
| `argumentStageCount` | `Integer` | 论证阶段项目数 |
| `purchaseStageCount` | `Integer` | 申购阶段项目数 |
| `contractStageCount` | `Integer` | 签订阶段项目数 |
| `constructionStageCount` | `Integer` | 建设阶段项目数 |
| `acceptanceStageCount` | `Integer` | 验收阶段项目数 |
| `paymentStageCount` | `Integer` | 支付阶段项目数 |
| `paymentStageRate` | `String` | 支付阶段占比，支付阶段项目数 / 项目总数 |
| `arguedProjectCount` | `Integer` | 已论证项目数，当前口径为 `LCZT >= 3` |
| `argumentRate` | `String` | 论证率，已论证项目数 / 项目总数 |
| `signedProjectCount` | `Integer` | 已签约项目数，当前口径为合同金额大于 0 |
| `signingRate` | `String` | 签约率，已签约项目数 / 项目总数 |
| `constructionStartedCount` | `Integer` | 已开工/建设项目数，当前口径为 `LCZT >= 5` |
| `constructionStartedRate` | `String` | 开工/建设率，已开工/建设项目数 / 项目总数 |
| `completedProjectCount` | `Integer` | 已完工项目数，当前口径为 `LCZT >= 6` |
| `completionRate` | `String` | 完工率，已完工项目数 / 项目总数 |
| `paidProjectCount` | `Integer` | 已付款项目数，当前口径为付款金额大于 0 |
| `paymentRate` | `String` | 付款率，已付款项目数 / 项目总数 |
| `firstApplyTime` | `String` | 最早申报时间，格式 `yyyy-MM-dd HH:mm:ss` |
| `lastApplyTime` | `String` | 最近申报时间，格式 `yyyy-MM-dd HH:mm:ss` |
| `overdueProjectCount` | `Integer` | 已逾期项目数，项目结束时间小于当前时间且未进入验收 |
| `nearDueProjectCount` | `Integer` | 即将到期项目数，项目结束时间在当前时间到 `nearDueDays` 天内且未进入验收 |
| `overdueRate` | `String` | 逾期率，已逾期项目数 / 项目总数 |
| `nearDueRate` | `String` | 即将到期率，即将到期项目数 / 项目总数 |

## 6. 返回示例

```json
{
  "code": 200,
  "message": "操作成功",
  "success": true,
  "data": {
    "total": 1,
    "list": [
      {
        "specialProjectCode": "ZX001",
        "specialProjectName": "信息化项目",
        "year": "2026",
        "projectTypeCode": "LX001",
        "projectTypeName": "数字化",
        "projectCount": 22,
        "applyAmountTotal": 12000000,
        "planBudgetTotal": 10000000,
        "executionBudgetTotal": 9500000,
        "contractAmountTotal": 7000000,
        "paidAmountTotal": 4200000,
        "budgetBalance": 5300000,
        "budgetExecutionRate": "44.21%",
        "contractBudgetRate": "73.68%",
        "paymentContractRate": "60.00%",
        "budgetApprovalRate": "95.00%",
        "finalApprovedRate": "72.73%",
        "argumentRate": "77.27%",
        "signingRate": "54.55%",
        "completionRate": "9.09%",
        "paymentRate": "22.73%"
      }
    ],
    "summary": {
      "specialProjectName": "合计",
      "projectCount": 22,
      "planBudgetTotal": 10000000,
      "executionBudgetTotal": 9500000,
      "paidAmountTotal": 4200000,
      "budgetExecutionRate": "44.21%",
      "argumentRate": "77.27%",
      "signingRate": "54.55%",
      "completionRate": "9.09%",
      "paymentRate": "22.73%"
    },
    "charts": {
      "amountChart": [
        { "name": "计划预算", "value": 10000000, "rate": null },
        { "name": "执行预算", "value": 9500000, "rate": "95.00%" },
        { "name": "已签合同", "value": 7000000, "rate": "73.68%" },
        { "name": "已付款", "value": 4200000, "rate": "44.21%" }
      ],
      "auditStatusChart": [],
      "stageChart": [],
      "progressRateChart": [],
      "yearTrendChart": []
    }
  }
}
```

## 7. 图表字段说明

当 `includeChart = true` 时，`charts` 返回以下字段：

| 字段 | 说明 |
| --- | --- |
| `amountChart` | 金额结构：计划预算、执行预算、已签合同、已付款 |
| `auditStatusChart` | 审核状态分布 |
| `stageChart` | 流程阶段分布 |
| `progressRateChart` | 核心进度比例：论证率、签约率、开工/建设率、完工率、付款率 |
| `yearTrendChart` | 年度趋势，当前返回每个年度的项目数量 |

图表项结构：

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `name` | `String` | 图表项名称 |
| `value` | `BigDecimal` | 图表项数值 |
| `rate` | `String` | 图表项比例，可能为 `null` |

## 8. 前端注意事项

- 百分比字段后端已带 `%`，前端无需再拼接。
- 金额字段后端返回原始金额，前端可自行转换为“元/万元”。
- `summary` 是全量合计，不是当前分页合计。
- `includeChart = false` 时，`charts` 返回空对象。
- 不传 `yearType` 时默认按会计年度 `KJND` 统计。
