# Calculadora de Salário Líquido 💰

Aplicativo Android desenvolvido em Java no Android Studio para calcular o salário líquido de um funcionário, considerando:

* Desconto do INSS
* Desconto do Imposto de Renda (IR)
* Salário-família
* Quantidade de filhos
* Gênero do funcionário

---

## 📱 Interface do Aplicativo

<img width="273" height="423" alt="image" src="https://github.com/user-attachments/assets/4e6ec288-dbe2-4e44-8929-c0f9e08f6a79" />


---

## 🚀 Funcionalidades

✅ Cadastro do nome do funcionário
✅ Entrada do salário bruto
✅ Seleção de gênero
✅ Quantidade de filhos
✅ Cálculo automático do salário líquido
✅ Exibição dos descontos em um AlertDialog

---

## 🛠️ Tecnologias Utilizadas

* Java
* Android Studio
* XML
* Android SDK

---

# 📂 Código Fonte

```java
package br.ulbra.calculadorasalarioliquido;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    EditText edNomeFuncionario, edSalarioBruto, edNumeroFilhos;

    Button btcalcular;

    RadioGroup rgOpcao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edNomeFuncionario = findViewById(R.id.edtNome);
        edSalarioBruto = findViewById(R.id.edtSalario);
        edNumeroFilhos = findViewById(R.id.edtFilhos);
        rgOpcao = findViewById(R.id.rgpOpcoes);
        btcalcular = findViewById(R.id.btnCalcular);

        btcalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edNumeroFilhos.getText().toString().isEmpty() ||
                    edNomeFuncionario.getText().toString().isEmpty() ||
                    edSalarioBruto.getText().toString().isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "Complete todos os campos",
                            Toast.LENGTH_SHORT).show();

                } else {
                    calcularSalario();
                }
            }
        });
    }

    public void calcularSalario() {

        double salarioBruto = Double.parseDouble(edSalarioBruto.getText().toString()),
                salarioLiquido,
                descontoINSS = 1,
                descontoIR = 1,
                salariofamilia = 0;

        int nFilho = Integer.parseInt(edNumeroFilhos.getText().toString());

        int op = rgOpcao.getCheckedRadioButtonId();

        String tratamento = "";

        // Cálculo do INSS
        if (salarioBruto <= 1212) {
            descontoINSS = salarioBruto * 0.075;

        } else if (salarioBruto <= 2427.35) {
            descontoINSS = salarioBruto * 0.09;

        } else if (salarioBruto <= 3641.03) {
            descontoINSS = salarioBruto * 0.12;

        } else {
            descontoINSS = salarioBruto * 0.14;
        }

        // Cálculo do IR
        if (salarioBruto <= 1903.98) {
            descontoIR = 0;

        } else if (salarioBruto <= 2826.65) {
            descontoIR = salarioBruto * 0.075;

        } else if (salarioBruto <= 3751.05) {
            descontoIR = salarioBruto * 0.15;

        } else {
            descontoIR = salarioBruto * 0.225;
        }

        // Salário família
        if (salarioBruto <= 1212.00) {
            salariofamilia = 56.47 * nFilho;
        }

        // Tratamento por gênero
        if (op == R.id.rbM) {
            tratamento = "Sr.";

        } else if (op == R.id.rbF) {
            tratamento = "Sra.";

        } else {
            Toast.makeText(this,
                    "Informe o genero",
                    Toast.LENGTH_SHORT).show();
        }

        // Salário líquido
        salarioLiquido = salarioBruto -
                (descontoINSS + descontoIR) +
                salariofamilia;

        DecimalFormat df = new DecimalFormat("0.00");

        String res = " Funcionário: " + tratamento + " " +
                edNomeFuncionario.getText() +

                "\n Desconto INSS: R$ " +
                df.format(descontoINSS) +

                "\n Desconto IR: R$ " +
                df.format(descontoIR) +

                "\n Salário-Família : R$ " +
                df.format(salariofamilia) +

                "\n Salário Líquido: R$ " +
                df.format(salarioLiquido);

        AlertDialog.Builder dialogo =
                new AlertDialog.Builder(MainActivity.this);

        dialogo.setTitle("Resultado");
        dialogo.setMessage(res);
        dialogo.setNeutralButton("OK", null);
        dialogo.show();
    }
}
```

---

# 📊 Regras de Cálculo

## INSS

| Faixa Salarial  | Desconto |
| --------------- | -------- |
| Até R$ 1.212,00 | 7,5%     |
| Até R$ 2.427,35 | 9%       |
| Até R$ 3.641,03 | 12%      |
| Acima disso     | 14%      |

---

## Imposto de Renda

| Faixa Salarial  | Desconto |
| --------------- | -------- |
| Até R$ 1.903,98 | Isento   |
| Até R$ 2.826,65 | 7,5%     |
| Até R$ 3.751,05 | 15%      |
| Acima disso     | 22,5%    |


