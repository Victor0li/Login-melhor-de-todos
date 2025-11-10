package com.example.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.login.ui.theme.LoginTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MelhorApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MelhorApp(modifier: Modifier = Modifier) {

    val alunos = listOf("Alessandro", "Gustavo", "Douglas", "Luis", "Iranildo")
    val imagens = mapOf(
        "Alessandro" to R.drawable.alessandro,
        "Gustavo" to R.drawable.gustavo,
        "Douglas" to R.drawable.douglas,
        "Luis" to R.drawable.luis,
        "Iranildo" to R.drawable.iranildo
    )

    var sorteado = remember { mutableStateOf<String?>(null)}

    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Quem é o melhor de todos os tempos?",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Guilherme Domingos abandonou seu posto de melhor de todos e virou dono do LAPIS. Quem irá substituí-lo? A sorte dirá. Clique no botão e verifique",
            fontSize = 16.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Button(
            onClick = {
                val id = Random.nextInt(alunos.size)
                sorteado.value = alunos[id]
            }
        ){
            Text(
                text = "Melhor de todos"
            )
        }

        if(sorteado.value!=null){
            var alunoAtual = sorteado.value!!
            val imageRes = imagens[alunoAtual]

            if (imageRes!=null){
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = "Foto de $alunoAtual",
                    modifier = Modifier.size(220.dp),
                )
            }

            Text (
                text = "O novo melhor de todos: $alunoAtual",
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoginTheme {
        MelhorApp()
    }
}