package com.example.consumindoapilarissabueno;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText editCep;
    private TextInputEditText editLogradouro;
    private TextInputEditText editBairro;
    private TextInputEditText editCidade;
    private TextInputEditText editEstado;

    private Button btnBuscar;

    private Api api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Campos do XML
        editCep = findViewById(R.id.edit_cep);
        editLogradouro = findViewById(R.id.edit_logradouro);
        editBairro = findViewById(R.id.edit_bairro);
        editEstado = findViewById(R.id.edit_estado);

        // Botão
        btnBuscar = findViewById(R.id.btn_buscar);

        // Configuração do Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://viacep.com.br/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        api = retrofit.create(Api.class);

        // Clique no botão
        btnBuscar.setOnClickListener(v -> buscarCep());
    }

    private void buscarCep() {

        String cep = editCep.getText().toString().trim();

        // Remove o hífen caso o usuário digite 01001-000
        cep = cep.replace("-", "");

        // Verifica se possui 8 números
        if (cep.length() != 8) {

            editCep.setError("Digite um CEP válido");

            return;
        }

        btnBuscar.setEnabled(false);

        // Chamada da API
        api.buscarCep(cep).enqueue(new Callback<CEP>() {

            @Override
            public void onResponse(Call<CEP> call, Response<CEP> response) {

                btnBuscar.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {

                    CEP endereco = response.body();



                    // Preenche os campos
                    editLogradouro.setText(endereco.getLogradouro());
                    editBairro.setText(endereco.getBairro());
                    editCidade.setText(endereco.getLocalidade());
                    editEstado.setText(endereco.getUf());

                } else {

                    Toast.makeText(
                            MainActivity.this,
                            "Erro ao consultar o CEP",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(Call<CEP> call, Throwable t) {

                btnBuscar.setEnabled(true);

                Toast.makeText(
                        MainActivity.this,
                        "Erro de conexão",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void limparCampos() {

        editLogradouro.setText("");
        editBairro.setText("");
        editCidade.setText("");
        editEstado.setText("");
    }
}
