package com.example.flows

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.flows.ui.theme.FlowsTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.withContext
import kotlin.time.measureTime

class MainActivity : ComponentActivity() {

    val channel = Channel<Int>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

//        GlobalScope.launch(Dispatchers.Main){
//            producer()
//                .onStart{
//                    emit(-1)
//                    Log.d("ABC","Starting out")
//                }
//                .onCompletion{
//                    emit(6)
//                    Log.d("ABC","COMPLTED")}
//                .onEach {
//                    Log.d("ABC","About to emit - $it")
//                }
//                .collect{
//                    Log.d("ABC","${it.toString()}")
//                }
//
//        }

////        ***terminal oprtor**
//        GlobalScope.launch(Dispatchers.Main){
//            val result=producer().first()
//            val result1=producer().toList()
//            Log.d("ABC","${result.toString()}")
//            Log.d("ABC","${result1.toString()}")
//        }

//        ****Non- terminal operator

//        GlobalScope.launch(Dispatchers.Main){
//
//            producer()
//                .map {
//                    it*2
//                }
//                .filter {
//                    it < 8
//                }
//                .collect {
//                    Log.d("ABC","${it.toString()}")
//                }
//
//        }

//       *** Buffer**
//        GlobalScope.launch(Dispatchers.Main) {
//            val time = measureTime {
//                producer()
//                    .buffer(
//                        3
//                    )
//                    .collect {
//                        delay(1500)
//                        Log.d("ABC",it.toString())
//                    }
//
//            }
//            Log.d("ABC",time.toString())
//
//        }

//        GlobalScope.launch(Dispatchers.Main) {
//            getNotes()
//                .map{
//                    FormattedNote(it.isActive, it.title.uppercase(),it.description)
//                }
//                .filter {
//                    it.isActive
//                }
//                .collect {
//                    Log.d("Transform",it.toString())
//                }
//
//        }


//        GlobalScope.launch {
//            val data: Flow<Int> = producer()
//            data.collect {
//                Log.d("Cheezyflows -1",it.toString())
//            }
//        }

//        GlobalScope.launch {
//            val data: Flow<Int> = producer()
//            delay(2500)
//            data.collect {
//                Log.d("Cheezyflows -2",it.toString())
//            }
//        }


//        ***context chnaging for prodcuder using flowon opertor*****
//        GlobalScope.launch(Dispatchers.Main) {
//            producer()
//                .map{
//                    delay(1000)
//                    it*2
//                    Log.d("ABC","collector Thread -${Thread.currentThread()}")
//                }
//                .flowOn(Dispatchers.IO)
//                .filter {
//                    delay(500)
//                    Log.d("ABC","collector Thread -${Thread.currentThread()}")
//                    it < 8
//                }
//                .flowOn(Dispatchers.Main)
//                .collect{
//
//                Log.d("ABC","collector Thread -${Thread.currentThread()}")
//            }
//        }


//        ****Exeption handlin***

//        GlobalScope.launch(Dispatchers.Main) {
//            try {
//                producer()
//                    .collect{
//
//                        Log.d("ABC","collector Thread -$it ${Thread.currentThread()}")
//                        throw Exception("Error in Collector")
//                    }
//            }catch (e: Exception){
//                Log.d("ABC",e.message.toString())
//            }
//
//        }


//      ***hot flows***

//        shared flow
//        GlobalScope.launch(Dispatchers.Main) {
//            val result = producer()
//            result.collect {
//                Log.d("ABC","ITEM $it")
//            }
//        }
//
//        GlobalScope.launch(Dispatchers.Main) {
//            val result = producer()
//            delay(2500)
//            result.collect {
//                Log.d("ABC","ITEM $it")
//            }
//        }

//        *****state flow*****
//        GlobalScope.launch(Dispatchers.Main) {
//            val result = producer()
//            result.collect {
//                Log.d("ABC","ITEM $it")
//            }
//        }

//        GlobalScope.launch(Dispatchers.Main) {
//            val result = producer()
//            delay(6000)
//            result.collect {
//                Log.d("ABC","ITEM $it")
//            }

        GlobalScope.launch(Dispatchers.Main) {
            val result = producer()

                Log.d("ABC",result.value.toString())

        }



//        ***Channels ***
//        CoroutineScope(Dispatchers.Main).launch {
//            producer()
//            consumer()
//        }

        setContent {
            FlowsTheme {

            }
        }


    }

//    ***flows*****
//fun producer() = flow<Int>{
//    val list =listOf(1,2,3,4,5)
//    list.forEach {
//        delay(1000)
//        emit(it)
//    }
//}


//    private fun producer(): Flow<Int>{
//        return flow<Int> {
//
//            val list = listOf(1,2,3,4,5)
//            list.forEach {
//                delay(1000)
//                Log.d("ABC","Emitter Thread -${Thread.currentThread().name}")
//                emit(it)
//                throw Exception("Error in Emitter")
//            }
//        }.catch {
//            Log.d("ABC","Emitter Catch -${it.message}")
//            emit(-1)
//        }


//    shared flow producer

//    private fun producer(): Flow<Int>{
//        val mutableSharedFlow = MutableSharedFlow<Int>(1)
//        GlobalScope.launch {
//            val list = listOf<Int>(1,2,3,4,5)
//            list.forEach {
//                mutableSharedFlow.emit(it)
//                delay(1000)
//            }
//        }
//        return mutableSharedFlow
//    }


//    state flow

//    private fun producer(): Flow<Int>{
//        val mutableStateFlow = MutableStateFlow<Int>(10)
//        GlobalScope.launch {
//            delay(2000)
//            mutableStateFlow.emit(20)
//            delay(2000)
//            mutableStateFlow.emit(30)
//
//        }
//        return mutableStateFlow
//    }

    private fun producer(): StateFlow<Int>{
        val mutableStateFlow = MutableStateFlow<Int>(10)
        GlobalScope.launch {
            delay(2000)
            mutableStateFlow.emit(20)
            delay(2000)
            mutableStateFlow.emit(30)

        }
        return mutableStateFlow
    }








//    ******Channles*****
//    fun producer(){
//        CoroutineScope(Dispatchers.Main).launch {
//            channel.send(1)
//            channel.send(2)
//        }
//
//    }

//    fun consumer(){
//        CoroutineScope(Dispatchers.Main).launch{
//            Log.d("cheezyFlows",channel.receive().toString())
//            Log.d("cheezyFlows",channel.receive().toString())
//
//        }
//    }
}




