package com.example.shoppinglistapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class ShoppingItem(
    val id:Int,
    var name:String,
    var quantity:Int,
    var isEditing :Boolean =false,

)

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ShoppingListUi() {
    var shoppingItems by remember { mutableStateOf(emptyList<ShoppingItem>()) }
    var newItemName by remember { mutableStateOf("") }
    var newItemQuantity by remember { mutableStateOf(1) }

    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar ={
            TopAppBar(
                title = { Text(text = "Shopping List App")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showDialog =true
                }
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Item")
            }
        }
    ){innerPadding->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ){
            LazyColumn(){
               items(shoppingItems){item->
                   shoppingListItem(
                       item = item,
                       onEdit = {
                           shoppingItems = shoppingItems.map{
                               it.copy(isEditing = it.id == item.id)}

                       },
                       onDelete = {
                            shoppingItems = shoppingItems.filter {
                                it.id != item.id
                            }
                       }

                   )

               }
            }
            if(showDialog){
                AddItemDialog(
                    itemName = newItemName,
                    itemQuantity = newItemQuantity.toString(),
                    onItemNameChange = {newItemName = it },
                    onItemQuantityChange = {newItemQuantity = it.toIntOrNull()?: 1},
                    onDismiss = {showDialog =false},
                    onConfirm = {
                        val quantity = newItemQuantity.toInt()?: 1
                        shoppingItems =shoppingItems + ShoppingItem(
                            id= shoppingItems.size +1 ,
                            name =newItemName,
                            quantity =quantity
                        )
                        showDialog = false
                    }

                )
            }
        }
    }
}

@Composable
fun AddItemDialog(
    itemName:String,
    itemQuantity: String,
    onItemNameChange:(String)->Unit,
    onItemQuantityChange:(String)->Unit,
    onDismiss:()->Unit,
    onConfirm:()->Unit,

) {

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {Text(text ="Add New Item")},
        text={
            Column (

            ){
                OutlinedTextField(
                    value=itemName,
                    onValueChange = onItemNameChange,
                    label={Text(text="Item Name")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()

                )
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value=itemQuantity,
                    onValueChange = onItemQuantityChange,
                    label={Text(text="Item Quantity")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()

                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = onConfirm
            ){
                Text(text="Add")
            }
        }

    )



}


@Composable
fun shoppingListItem(
    item: ShoppingItem,
    onEdit:()->Unit,
    onDelete:()->Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp)
    ){
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween

        ){
            Column {
                Text(text =item.name, style = MaterialTheme.typography.titleMedium)
                Text(text ="Quantity: ${item.quantity}" , style = MaterialTheme.typography.bodyMedium)
            }

            Row{
                IconButton(onClick = onEdit){
                    Icon(imageVector = Icons.Default.Edit, contentDescription = "Edit")
                }
                IconButton(onClick = onDelete){
                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete")

            }

        }
    }
}
}