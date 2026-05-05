package com.example.randomizer

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import kotlin.random.Random

const val  myUrl = "http;;;;;"
class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val random_number_label = findViewById<TextView>(R.id.random_number_label)
        val min_number_textinput = findViewById<EditText>(R.id.min_number_textinput)
        val max_number_textinput = findViewById<EditText>(R.id.max_number_textinput)
        var random_choice_button_num = findViewById<Button>(R.id.random_choice_button_num)

        random_choice_button_num.setOnClickListener{
            if (min_number_textinput.text.toString() != "" && max_number_textinput.text.toString() != ""){
                try{
                    var min_number = (min_number_textinput.text.toString().toInt())
                    var max_number = (max_number_textinput.text.toString().toInt())
                    var random_number = Random.nextInt(min_number, max_number+1)
                    random_number_label.text = random_number.toString()
                }catch (e: Exception){
                    var is_error = 1
                    random_number_label.text = "*****"
                }
            }else{
                random_number_label.text = "*****"
            }
        }






        val random_text_label = findViewById<TextView>(R.id.random_text_label)
        val item_textinput_1 = findViewById<EditText>(R.id.item_textinput_1)
        val item_textinput_2 = findViewById<EditText>(R.id.item_textinput_2)
        val item_textinput_3 = findViewById<EditText>(R.id.item_textinput_3)
        val item_textinput_4 = findViewById<EditText>(R.id.item_textinput_4)
        val item_textinput_5 = findViewById<EditText>(R.id.item_textinput_5)
        val item_textinput_6 = findViewById<EditText>(R.id.item_textinput_6)
        val random_choice_button_str = findViewById<Button>(R.id.random_choice_button_str)

        random_choice_button_str.setOnClickListener{
            val list_of_items = listOf(
                item_textinput_1.text.toString(),
                item_textinput_2.text.toString(),
                item_textinput_3.text.toString(),
                item_textinput_4.text.toString(),
                item_textinput_5.text.toString(),
                item_textinput_6.text.toString()
            )

            var list_of_items_for_random = mutableListOf<String>()

            for (item in list_of_items){
                if (item != ""){
                    list_of_items_for_random.add(item)
                }
            }

            try{
                var count_of_items_in_list_for_random = list_of_items_for_random.size
                var random_position = Random.nextInt(0, count_of_items_in_list_for_random)
                var random_item = list_of_items_for_random[random_position]


                val my = 14f



                random_text_label.text = random_item
            }catch (e: Exception){
                var is_error = 1
                random_text_label.text = "*****"
            }
        }
    }
}






