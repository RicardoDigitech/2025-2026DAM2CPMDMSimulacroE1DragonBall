package ricardosornosa.a2025_2026dam2cpmdmsimulacroe1dragonball;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText txtDistancia;
    private EditText txtDestino;
    private Button btnEnviar;
    private TextView lblResultado;
    private ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();
        inicializarLaunchers();

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String distanciaS = txtDistancia.getText().toString();
                String destino = txtDestino.getText().toString();

                if (!distanciaS.isEmpty() && !destino.isEmpty()) {
                    int distancia = Integer.parseInt(distanciaS);

                    Intent intent = new Intent(
                            MainActivity.this,
                            SecondActivity.class
                    );
                    Bundle bundle = new Bundle();
                    bundle.putInt("DISTANCIA", distancia);
                    bundle.putString("DESTINO", destino);
                    intent.putExtras(bundle);

                    launcher.launch(intent);
                }
            }
        });
    }

    private void inicializarLaunchers() {
        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {
                if (o.getResultCode() == RESULT_OK) {
                    if (o.getData() != null) {
                        Intent intent = o.getData();
                        Bundle bundle = intent.getExtras();
                        if (bundle != null) {
                            Float resultado = bundle.getFloat("RESULTADO");
                            lblResultado.setText(String.valueOf(resultado));
                        }
                    }
                }
            }
        });
    }

    private void inicializarVistas() {
        txtDistancia = findViewById(R.id.txtDistanciaMain);
        txtDestino = findViewById(R.id.txtDestinoMain);
        btnEnviar = findViewById(R.id.btnEnviarMain);
        lblResultado = findViewById(R.id.lblResultadoMain);
    }
}