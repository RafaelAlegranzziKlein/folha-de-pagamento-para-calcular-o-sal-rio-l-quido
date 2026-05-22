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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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
                if (edNumeroFilhos.getText().toString().isEmpty() || edNomeFuncionario.getText().toString().isEmpty() || edSalarioBruto.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Complete todos os campos", Toast.LENGTH_SHORT).show();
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

        //Logica para saber se tem campos com algo


        // Logica para saber quanto sera descontado do INSS
        if (salarioBruto <= 1212) {
            descontoINSS = salarioBruto * 0.075; // ou 7.5%

        } else if (salarioBruto <= 2427.35) {
            descontoINSS = salarioBruto * 0.09; //9%

        } else if (salarioBruto <= 3641.03) {
            descontoINSS = salarioBruto * 0.12; //12%

        } else {
            descontoINSS = salarioBruto * 0.14; //14%
        }

        // Logica para saber quanto sera descontado do IR
        if (salarioBruto <= 1903.98) {
            descontoIR = 0;

        } else if (salarioBruto <= 2826.65) {
            descontoIR = salarioBruto * 0.075;

        } else if (salarioBruto <= 3751.05) {
            descontoIR = salarioBruto * 0.15;

        } else {
            descontoIR = salarioBruto * 0.225;
        }

        //Logica para saber quanto sera o salario familia
        if (salarioBruto <= 1212.00) {
            salariofamilia = 56.47 * nFilho;
        }

        if (op == R.id.rbM) {
            tratamento = "Sr.";
        } else if (op == R.id.rbF) {
            tratamento = "Sra.";
        } else {
            Toast.makeText(this, "Informe o genero", Toast.LENGTH_SHORT).show();
        }

        //Calculo do salario liquido
        salarioLiquido = salarioBruto - (descontoINSS + descontoIR) + salariofamilia;

        DecimalFormat df = new DecimalFormat("0.00");

        String res = " Funcionário: " + tratamento + " " + edNomeFuncionario.getText() +
                "\n Desconto INSS: R$ " + df.format(descontoINSS) +
                "\n Desconto IR: R$ " + df.format(descontoIR) +
                "\n Salário-Família : R$ " + df.format(salariofamilia) +
                "\n Salário Líquido: R$ " + df.format(salarioLiquido);

        AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
        dialogo.setTitle("Resultado");
        dialogo.setMessage(res);
        dialogo.setNeutralButton("OK", null);
        dialogo.show();

    }

}