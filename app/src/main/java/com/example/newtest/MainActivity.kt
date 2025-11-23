package com.example.newtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newtest.bookapp.data.book
import com.example.newtest.ui.theme.NewTestTheme
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlin.text.set

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MainScreen() }
    }
}

@Composable
fun MainScreen() {
    val fs = Firebase.firestore
    val list = remember{
        mutableStateOf(emptyList<book>())
    }
/*    fs.collection("books").get().addOnCompleteListener {
        task ->
        if(task.isSuccessful) {
            list.value = task.result.toObjects(book::class.java)
        }
        }*/
    fs.collection("books").addSnapshotListener {
        snapShot, exception ->
        list.value=snapShot?.toObjects(book::class.java) ?:emptyList()
    }
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
        ) {
        LazyColumn(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.8f)) {
            items(list.value){ book->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(15.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(text = book.name,)
                        Column (modifier = Modifier){
                            Text(text = book.description)
                            Text(text = book.price)
                        }
                   }
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            onClick = {
            fs.collection("books").document()
                .set(
                    book(
                        "My book",
                        "bla",
                        "100",
                        "1",
                        "url"
                    )
                )
        }) {
            Text(
                text = "Add book",
            )
        }
    }
}

