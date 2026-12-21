# 五星红旗 · ChineseFlag

[![License: MITNC-1.0](https://img.shields.io/badge/License-MITNC--1.0-red.svg)](https://github.com/the-shop/mitnc/blob/main/LICENSE)

用 Java Swing 的 `Graphics2D` 按《国旗法》比例绘制五星红旗，单文件、零依赖。

## 运行

```bat
javac -encoding UTF-8 ChineseFlag.java
java ChineseFlag
```

也可以打包成可执行 jar（同目录已附 `MANIFEST.MF`，`Main-Class: ChineseFlag`）：

```bat
jar cfm flag.jar MANIFEST.MF *.class
java -jar flag.jar
```

## 绘制参数

| 元素 | 取值 | 依据 |
|---|---|---|
| 旗面比例 | 3 : 2（默认 900 × 600 px） | 国旗长宽比 |
| 旗面颜色 | `#DE0000` | 标准中国红 |
| 星的颜色 | `#FFD700` | 标准金黄 |
| 大星半径 | `3/20 × 旗高` | 外接圆直径 3/10 旗高 |
| 大星中心 | `(旗宽/6, 旗高/4)` | 左上 1/4 区域居中偏左 |
| 小星半径 | `1/20 × 旗高` | 外接圆直径 1/10 旗高 |
| 小星中心 | 四点按 `H/20` 网格定位 | 上二下八左十右五等四组坐标 |
| 小星朝向 | 每颗星一个角尖精确指向大星中心 | `atan2` 计算与大星中心的连线角 |

## 实现要点

- 窗口缩放时按 `min(宽比, 高比)` 等比缩放整面旗，始终保持 3:2 不变形。
- 背景整窗填红，最大化时不留灰边。
- 五角星用 `GeneralPath` 交替连接 5 个外顶点与 5 个内顶点闭合生成，内顶点半径按 `sin(π/10) / sin(3π/10)` 推算，无需查表。
- 开启抗锯齿与双线性插值，缩放后边缘不发毛。
