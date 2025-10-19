package com.example.coroutines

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
import com.example.coroutines.ui.theme.CoroutinesTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.yield
import kotlin.coroutines.cancellation.CancellationException

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoroutinesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                }
            }
        }

//        doAction() // <-- Add this line to actually run the function

//        CoroutineScope(Dispatchers.Main).launch {
//            task1()
//
//        }
//        CoroutineScope(Dispatchers.Main).launch {
//
//            task2()
//        }

//        Launch function
//       val job = CoroutineScope(Dispatchers.IO).launch {
//            printlnFollowers()
//        }

//        job hirechy

//        GlobalScope.launch(Dispatchers.Main) {
//            execute()
//        }

//        withcontext and runblocking functions
        GlobalScope.launch {
            executeTask()
        }


    }

//    launch
//    private suspend fun CoroutineScope.printlnFollowers() {
//        var fbFollowers = 0
//        var instaFollwers = 0
//        val job= CoroutineScope(Dispatchers.IO).launch {
//            fbFollowers =getFbFollowers()
//        }
//        val job2= CoroutineScope(Dispatchers.IO).launch {
//            instaFollwers =getInstaFollowers()
//        }
//        job.join()
//        job2.join()
//        Log.d("TAG","FB- $fbFollowers. Insta -$instaFollwers")
//    }

//    async
//private suspend fun CoroutineScope.printlnFollowers() {
//
//    val job= CoroutineScope(Dispatchers.IO).async {
//        getFbFollowers()
//        "Hello"
//    }
//    job.join()
//    Log.d("TAG",job.await().toString())
//}
//private suspend fun CoroutineScope.printlnFollowers() {
//
//        val fb= CoroutineScope(Dispatchers.IO).async {
//            getFbFollowers()
//        }
//        val Insta= CoroutineScope(Dispatchers.IO).async {
//            getInstaFollowers()
//        }
//
//        Log.d("TAG","FB- ${fb.await()}, Insta -${Insta.await()}")
//    }

//    private suspend fun CoroutineScope.printlnFollowers() {
//        CoroutineScope(Dispatchers.IO).launch {
//            var fb = async { getFbFollowers() }
//            var insta = async { getInstaFollowers() }
//
//            Log.d("TAG","FB- ${fb.await()},  Insta -${insta.await()}")
//        }
//
//
//    }



//     coroutines
//    fun doAction() {
//        CoroutineScope(Dispatchers.IO).launch {
//            Log.d("TAG", "Coroutine 1 running on thread: ${Thread.currentThread().name}")
//        }
//        GlobalScope.launch(Dispatchers.Main) {
//            Log.d("TAG", "Coroutine 2 running on thread: ${Thread.currentThread().name}")
//        }
//        MainScope().launch(Dispatchers.Default) {
//            Log.d("TAG", "Coroutine 3 running on thread: ${Thread.currentThread().name}")
//        }
//    }

//     susupending function
//    suspend fun task1(){
//        Log.d("TAG","Starting task 1")
//        delay(1000)
//        Log.d("TAG","Ending task 1")
//    }
//    suspend fun task2(){
//        Log.d("TAG","Starting task 2")
//        yield()
//        Log.d("TAG","Ending task 2")
//    }

//    launch function
//    private suspend fun getFbFollowers():Int{
//        delay(1000)
//        return 54
//    }
//    private suspend fun getInstaFollowers():Int{
//        delay(1000)
//        return 113
//    }

//    job hirechy

//    private suspend fun execute(){
//        val parentJOb = GlobalScope.launch(Dispatchers.Main) {
//            Log.d("TAG","Pareht -$coroutineContext")
//            val childJob = launch (Dispatchers.IO){
//                Log.d("TAG","Child -$coroutineContext")
//            }
//
//        }
//    }

//    private suspend fun execute(){
//        val parentJOb = GlobalScope.launch(Dispatchers.Main) {
//            Log.d("TAG","PareT STARTED -$coroutineContext")
//            val childJob = launch (Dispatchers.IO){
//                try {
//                    Log.d("TAG", "Child Job Started -$coroutineContext")
//                    delay(5000)
//                    Log.d("TAG", "Child Job Ended")
//                }catch (e : CancellationException){
//                    Log.d("TAG","Child  Job Cancelled")
//                }
//            }
//            delay(3000)
//
//            childJob.cancel()
//            Log.d("TAG","Parent Job Ended")
//
//        }
//        delay(1000)
//        parentJOb.join()
//        Log.d("TAG","Parent Complted")
//    }

//    private suspend fun execute(){
//        val parentJob = CoroutineScope(Dispatchers.IO).launch {
//            for (i in 1..1000){
//                if(isActive) {
//                    executeLongRunningTask()
//                    Log.d("TAG", i.toString())
//                }
//            }
//        }
//        delay(100)
//        Log.d("TAG","Cancelling Job")
//        parentJob.cancel()
//        parentJob.join()
//        Log.d("TAG","Parent complted")
//    }
//    private fun executeLongRunningTask(){
//        for(i in 1..10000000){
//
//        }
//    }

// with context and  runblocking
//private suspend fun  executeTask(){
//    Log.d("TAG","Before")
//    withContext(Dispatchers.IO) {
//        delay(1000)
//        Log.d("TAG","Inside")
//    }
//    Log.d("TAG","AFTER")
//}

    }
