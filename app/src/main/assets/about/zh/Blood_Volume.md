# 估计血容量

本计算器使用 Nadler 和 Allen 公式估算循环血容量（EBV/TBV），结果以毫升显示。

### 公式

Nadler（1962），H 为身高（米），W 为体重（千克），BV 单位为升：

- 男性：$$ BV = 0.3669 * H^3 + 0.03219 * W + 0.6041 $$
- 女性：$$ BV = 0.3561 * H^3 + 0.03308 * W + 0.1833 $$

Allen（1956）：

- 男性：$$ BV = 0.417 * H^3 + 0.0450 * W - 0.030 $$
- 女性：$$ BV = 0.414 * H^3 + 0.0328 * W - 0.030 $$

### 肥胖（BMI ≥ 30）

当体重指数达到 30 kg/m² 及以上时，正常体重公式的准确性较低：

- Lemmens–Bernstein–Brodsky（2006）：$$ BV = 70 * W / \sqrt{BMI/22} $$
- 采用 AIBW 的 Nadler 公式：将 Nadler 公式中的 W 替换为
  $$ AIBW = IBW + 0.25 * (W - IBW) $$
  其中 IBW 为 Devine 理想体重。

所有公式均为估算值而非实测值；肥胖时与实测血容量的差异可能较大。

### 来源

- Nadler SB, Hidalgo JU, Bloch T. Prediction of blood volume in normal human
  adults. *Surgery.* 1962;51(2):224–232.
- Allen TH, Peng MT, Chen KP, et al. Prediction of blood volume and adiposity
  in man from body weight and cube of height. *Metabolism.* 1956;5(4):328–345.
- Lemmens HJ, Bernstein DP, Brodsky JB. Estimating blood volume in obese and
  morbidly obese patients. *Obes Surg.* 2006;16(6):773–776.
