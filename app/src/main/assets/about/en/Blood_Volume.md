# Estimated blood volume

This calculator estimates the circulating blood volume (EBV/TBV) using the
Nadler and Allen formulas. The result is shown in millilitres.

### Formulas

Nadler (1962), H — height in metres, W — weight in kilograms, BV — litres:

- men: $$ BV = 0.3669 * H^3 + 0.03219 * W + 0.6041 $$
- women: $$ BV = 0.3561 * H^3 + 0.03308 * W + 0.1833 $$

Allen (1956):

- men: $$ BV = 0.417 * H^3 + 0.0450 * W - 0.030 $$
- women: $$ BV = 0.414 * H^3 + 0.0328 * W - 0.030 $$

### Obesity (BMI ≥ 30)

At a body mass index of 30 kg/m² or higher, the normal-weight formulas are
less accurate:

- Lemmens–Bernstein–Brodsky (2006): $$ BV = 70 * W / \sqrt{BMI/22} $$
- Nadler with AIBW: replace W in the Nadler formula with
  $$ AIBW = IBW + 0.25 * (W - IBW) $$
  where IBW is the Devine ideal body weight.

All formulas are estimates, not measurements; in obesity the difference from
the measured volume can be substantial.

### Sources

- Nadler SB, Hidalgo JU, Bloch T. Prediction of blood volume in normal human
  adults. *Surgery.* 1962;51(2):224–232.
- Allen TH, Peng MT, Chen KP, et al. Prediction of blood volume and adiposity
  in man from body weight and cube of height. *Metabolism.* 1956;5(4):328–345.
- Lemmens HJ, Bernstein DP, Brodsky JB. Estimating blood volume in obese and
  morbidly obese patients. *Obes Surg.* 2006;16(6):773–776.
