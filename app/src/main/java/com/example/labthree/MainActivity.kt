package com.example.labthree

import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private var currentSteps = 4500
    private val dailyGoal = 10000

    private lateinit var tvStepsCount: TextView
    private lateinit var tvProgressPercent: TextView
    private lateinit var progressBarGoal: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvStepsCount = findViewById(R.id.tvStepsCount)
        tvProgressPercent = findViewById(R.id.tvProgressPercent)
        progressBarGoal = findViewById(R.id.progressBarGoal)
        val tvDate: TextView = findViewById(R.id.tvDate)
        val btnUpdateStats: Button = findViewById(R.id.btnUpdateStats)

        val sdf = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
        tvDate.text = sdf.format(Date())

        updateProgressUI()

        btnUpdateStats.setOnClickListener {
            showUpdateStepsDialog()
        }
    }

    private fun showUpdateStepsDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle(getString(R.string.update_steps_title))

        val input = EditText(this)
        input.inputType = InputType.TYPE_CLASS_NUMBER
        input.hint = getString(R.string.update_steps_hint)
        builder.setView(input)

        builder.setPositiveButton(getString(R.string.update_button)) { dialog, _ ->
            val inputText = input.text.toString()
            if (inputText.isNotEmpty()) {
                currentSteps = inputText.toInt()
                tvStepsCount.text = String.format(Locale.getDefault(), "%,d", currentSteps)
                updateProgressUI()
                
                if (currentSteps >= dailyGoal) {
                    Toast.makeText(this, getString(R.string.goal_reached_msg), Toast.LENGTH_LONG).show()
                }
            }
            dialog.dismiss()
        }
        builder.setNegativeButton(getString(R.string.cancel_button)) { dialog, _ ->
            dialog.cancel()
        }

        builder.show()
    }

    private fun updateProgressUI() {
        val progress = if (currentSteps >= dailyGoal) 100 else (currentSteps * 100 / dailyGoal)
        progressBarGoal.progress = progress
        tvProgressPercent.text = getString(R.string.progress_percent_format, progress)
    }
}
