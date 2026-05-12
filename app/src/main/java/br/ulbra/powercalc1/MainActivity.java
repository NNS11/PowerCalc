package br.ulbra.powercalc1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtPotencia, edtTempo, edtValor;
    Button btnCalcular;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        edtPotencia = findViewById(R.id.edtPotencia);
        edtTempo = findViewById(R.id.edtTempo);
        edtValor = findViewById(R.id.edtValor);

        btnCalcular = findViewById(R.id.btnCalcular);

        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nome = edtNome.getText().toString();

                double potencia = Double.parseDouble(edtPotencia.getText().toString());
                double tempo = Double.parseDouble(edtTempo.getText().toString());
                double valor = Double.parseDouble(edtValor.getText().toString());

                double consumo = (potencia * tempo) / 1000;

                double custo = consumo * valor;

                txtResultado.setText(
                        "Aparelho: " + nome +
                                "\nConsumo: " + consumo + " kWh" +
                                "\nCusto: R$ " + custo
                );
            }
        });
    }
}