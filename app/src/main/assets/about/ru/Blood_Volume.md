# Объём циркулирующей крови

Калькулятор оценивает объём циркулирующей крови (ОЦК, EBV) по формулам
Nadler и Allen. Результат выводится в миллилитрах.

### Формулы

Nadler (1962), H — рост в метрах, W — вес в килограммах, BV — в литрах:

- мужчины: $$ BV = 0.3669 * H^3 + 0.03219 * W + 0.6041 $$
- женщины: $$ BV = 0.3561 * H^3 + 0.03308 * W + 0.1833 $$

Allen (1956):

- мужчины: $$ BV = 0.417 * H^3 + 0.0450 * W - 0.030 $$
- женщины: $$ BV = 0.414 * H^3 + 0.0328 * W - 0.030 $$

### Ожирение (ИМТ ≥ 30)

При индексе массы тела 30 кг/м² и выше формулы для нормального веса менее точны:

- Lemmens–Bernstein–Brodsky (2006): $$ BV = 70 * W / \sqrt{BMI/22} $$
- Nadler с AIBW: в формулу Nadler вместо W подставляется
  $$ AIBW = IBW + 0.25 * (W - IBW) $$
  где IBW — идеальная масса тела по Devine.

Все формулы являются оценкой, а не измерением; при ожирении расхождение
с измеренным объёмом может быть значительным.

### Источники

- Nadler SB, Hidalgo JU, Bloch T. Prediction of blood volume in normal human
  adults. *Surgery.* 1962;51(2):224–232.
- Allen TH, Peng MT, Chen KP, et al. Prediction of blood volume and adiposity
  in man from body weight and cube of height. *Metabolism.* 1956;5(4):328–345.
- Lemmens HJ, Bernstein DP, Brodsky JB. Estimating blood volume in obese and
  morbidly obese patients. *Obes Surg.* 2006;16(6):773–776.
