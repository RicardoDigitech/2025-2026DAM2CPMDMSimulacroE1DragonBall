package ricardosornosa.a2025_2026dam2cpmdmsimulacroe1dragonball;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    private TextView lblDistancia;
    private TextView lblResultado;
    private Button btnDevolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        inicializarVistas();

        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            int distancia = bundle.getInt("DISTANCIA");
            String destino = bundle.getString("DESTINO");

            float resultado = 0;
            switch (destino) {
                case "vueltas de nube voladora":
                    resultado = distancia / 50f;
                    break;
                case "saltos instantaneos":
                    resultado = distancia / 10000f;
                    break;
                case "zenkai metros":
                    resultado = distancia / 1000f;
                    break;
                default:
                    Toast.makeText(
                            this,
                            "No considerado",
                            Toast.LENGTH_SHORT
                    ).show();
                    break;
            }
            lblDistancia.setText(String.valueOf(distancia));
            lblResultado.setText(String.valueOf(resultado));
        }

        btnDevolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentDevolver = new Intent();
                Bundle bundleDevolver = new Bundle();

                float resultado = Float.parseFloat(lblResultado.getText().toString());
                bundleDevolver.putFloat("RESULTADO", resultado);
                intentDevolver.putExtras(bundleDevolver);

                setResult(RESULT_OK, intentDevolver);
                finish();
            }
        });
    }

    private void inicializarVistas() {
        lblDistancia = findViewById(R.id.lblDistanciaSecond);
        lblResultado = findViewById(R.id.lblResultadoSecond);
        btnDevolver = findViewById(R.id.btnDevolverSecond);
    }
}