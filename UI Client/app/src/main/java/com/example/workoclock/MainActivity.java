package com.example.workoclock;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.workoclock.Cliente.Cliente;
import com.example.workoclock.Empleado.Empleado;

import java.time.LocalDateTime;


public class MainActivity extends AppCompatActivity {

    Button btnFichar;
    TextView textNombreApellidos, textLlegada, textSalida, textHorasExtra;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnFichar = (Button) findViewById(R.id.btnFichar);


        btnFichar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //Capturamos la hora del fichaje en el momento en que el empleado pulsa el botón fichar
                String horaFichaje = String.valueOf(LocalDateTime.now());


                //Creamos el inflater
                LayoutInflater inflater = LayoutInflater.from(MainActivity.this);

                //Asignamos la view que se va a mostrar
                View passwordView = inflater.inflate(R.layout.password_layout, null);

                //Creamos el dialogo para que se muestre el passwordlayout
                AlertDialog dialog = new AlertDialog.Builder(MainActivity.this)//Hacemos el constructor
                        .setView(passwordView)//Le decimos que view tiene que abrir
                        .setCancelable(true)//Que se puede cancelar
                        .create();//Y lo creamos

                //Ajustamos el AlertDialog para que sea más estático.
                WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
                params.width = WindowManager.LayoutParams.MATCH_PARENT;
                params.height = WindowManager.LayoutParams.MATCH_PARENT;
                dialog.getWindow().setAttributes(params);
                dialog.getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);


                //Mostramos el dialogo
                dialog.show();

                //Hacemos que el AlertDialog se cierre cuando pasen 15 segundos.
                cerrarDialogoConRetraso(dialog, 20000);


                //Identificamos el el editText para poder coger la contraseña.
                EditText editClave = (EditText) passwordView.findViewById(R.id.editClave);
                editClave.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                    @Override
                    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                        // Detecta cuando se presiona "Enter" o "Done" en el teclado
                        if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_ACTION_NEXT) {
                            String clave = editClave.getText().toString();
                            if (clave.length() == 4) {//Si la clave es de 4 cifras
                                claveValida(clave, dialog, inflater, horaFichaje);
                            } else {
                                sacudirEditText(passwordView);//Sacude la vista
                                Toast.makeText(MainActivity.this, "Clave incorrecta", Toast.LENGTH_LONG).show();
                            }
                            return true;
                        }
                        return false;
                    }
                });


            }
        });
    }

    //Método para aplicar la animación de sacudida la vista
    private void sacudirEditText(View view) {
        // Cargar la animación de sacudida desde los recursos
        Animation shake = AnimationUtils.loadAnimation(MainActivity.this, R.anim.shake);
        // Aplicar la animación al EditText
        view.startAnimation(shake);

    }


    private String convertirMinutosAHora(int minutos) {
        return String.format("%s%02d:%02d", minutos < 0 ? "-" : "", Math.abs(minutos) / 60, Math.abs(minutos) % 60);
    }


    // Método para cerrar el diálogo después de x segundos
    private void cerrarDialogoConRetraso(AlertDialog dialog, int tiempo) {
        // Crear un handler para ejecutar el código con un retraso de 5 segundos
        new Handler().postDelayed(() -> {
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss(); // Cerrar el diálogo
            }
        }, tiempo);
    }

    public void claveValida(String clave, AlertDialog dialog, LayoutInflater inflater, String horaFichaje) {
        //Cerramos el alertDialog si pasan 15 segundos.


        //Cargamos el view con la pantalla de carga
        View chargingnView = inflater.inflate(R.layout.charging_layout, null);
        //Y hacemos que el AlertDialog cambie de layaout para mostrar la pantalla de carga.
        dialog.setContentView(chargingnView);

        //Creamos un empleado vacío
        Empleado emple = new Empleado();
        // Ejecutar el cliente en un hilo separado
        new Thread(new Runnable() {
            public void run() {
                Cliente cliente = new Cliente(emple, clave, horaFichaje);
                cliente.run(); // Ejecutar cliente

                // Actualizar la UI en el hilo principal después de la validación
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        View confirmationView = inflater.inflate(R.layout.confirmation_layout, null);
                        //Asociamos los textViews del confirmation_layout para poder modificarlos
                        textNombreApellidos = confirmationView.findViewById(R.id.textDenial);
                        textLlegada = confirmationView.findViewById(R.id.txtLlegada);
                        textSalida = confirmationView.findViewById(R.id.textSalida);
                        textHorasExtra = confirmationView.findViewById(R.id.textHorasExtra);

                        //Comprobamos si se ha validado la clave
                        if (emple.getValidarClave()) {//Si es válida
                            //Cogemos el nombre
                            textNombreApellidos.setText(emple.getNombreApellidos());
                            if (emple.getHoraLlegada() != null) {//Si hay hora de llegada
                                textLlegada.setText(emple.getHoraLlegada());//La cogemos
                            }
                            if (emple.getHoraSalida() != null) {//Si hay hora de salida
                                textSalida.setText(emple.getHoraSalida());//La cogemos
                            }
                            if (emple.getHorasExtra() < 0) {//Si las horas extra son menor de cero se pone en rojo
                                textHorasExtra.setTextColor(Color.parseColor("#D55E5E"));
                            } else {//Si es mayor de 0 se pone en verde
                                textHorasExtra.setTextColor(Color.parseColor("#20d9ad"));
                            }//Si es 0 se queda en negro.
                            textHorasExtra.setText(convertirMinutosAHora(emple.getHorasExtra()));//Cogemos las horas extra del empleado
                            dialog.setContentView(confirmationView);//Cambiamos la vista del alertDialog para mostrar los resultados del fichaje

                        } else if (!emple.getValidarClave()) {//Si no se valida la clave
                            View denialView = inflater.inflate(R.layout.denial_layout, null);
                            dialog.setContentView(denialView);//Vemos la vista de error de fichaje
                        }




                    }
                });
            }
        }).start(); // Iniciar el hilo
    }

}

