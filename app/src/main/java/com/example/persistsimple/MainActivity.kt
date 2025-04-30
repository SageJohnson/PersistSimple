package com.example.persistsimple

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.File
import java.io.FileWriter
import java.io.IOException
import java.util.Scanner

class MainActivity : AppCompatActivity() {
    var myPlace: String? = null
    val empList: MutableList<Employee?> =  ArrayList<Employee?>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //  FIND DIRECTORY TO WRITE LIST FILE
        Log.d("PERSIST1", "CREATED - about TO GET FILE DIR >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>")
        val myDir = this.getFilesDir()
        val myDirName = myDir.getAbsolutePath()
        myPlace = myDirName
        Log.d("PERSIST1", "My Dir Path = " + myDirName + " >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>")

        readFile()
        empList.add(Employee("Eggbert", "McDumpling", "876-29-4476"))
        empList.add(Employee("Engelbert", "Extraguy", "768-00-1243"))
        empList.add(Employee("Hjalmar", "Bjornsen", "123-95-8745"))
        writeFile()
    }
    // FUNCTION writeFile - writes the full employee list to file PERSIST1.csv
    fun writeFile() {
        Log.d("PERSIST1", "writeFile() entered")
        try {
            val f = File(myPlace + "/PERSIST1.csv")
            if (f.exists()) {
                Log.d("PERSIST1", "EXISTS >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>")
            } else {
                Log.d("PERSIST1", "DOES NOT EXIST >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>")
            }
            val fw = FileWriter(f, false)  // do not append =- over write
            val count = empList.size
            Log.d("PERSIST1", "Count >>>>> =  " + count + ">>>>>>>>>>>>>>>>>>>>>>>>>>")
            // print the list
            for (i in 0..<count) {
                val s = empList[i]?.convertOut() as String?
                Log.d("PERSIST1", s + ">>>>>>>>>>>>>>>>>>>>>>>>>>")
                fw.write(s + "\n")
            }
            fw.flush()
            fw.close()
        } catch (iox: IOException) {
            Log.d("PERSIST1", "HIT EXCEP >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>")
            Log.d("PERSIST1", ">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> EXCEP " + iox)
        }
    }
    // FUNCTION readFile - reads the file PERSIST1.csv - populating full employee list
    fun readFile() {
        Log.d("PERSIST1", "readFile() entered")
        try {
            val f = File(myPlace + "/PERSIST1.csv")
            f.createNewFile()
            //Log.d("PERSIST1", data);
            val myReader = Scanner(f)
            while (myReader.hasNextLine()) {
                val data = myReader.nextLine()
                Log.d("PERSIST1", "LINE of input data: " + data)
                //println(data)
                val parts = data.split(",")
                empList.add(Employee(parts[0], parts[1], parts[2]))
            }
            myReader.close()
        } catch (e: IOException) {
            Log.d("READ", "HIT EXCEP >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>" + e)
            println("An error occurred.")
            e.printStackTrace()
        }
    }
}