package com.example.registrationform

import android.graphics.Color
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.*
import android.app.DatePickerDialog
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var etBirthday: EditText
    private lateinit var etAddress: EditText
    private lateinit var etEmail: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var rbMale: RadioButton
    private lateinit var rbFemale: RadioButton
    private lateinit var calendarView: CalendarView
    private lateinit var btnSelect: Button
    private lateinit var btnRegister: Button
    private lateinit var cbTerms: CheckBox

    private var isCalendarVisible = false
    private val selectedDate = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        etBirthday = findViewById(R.id.etBirthday)
        etAddress = findViewById(R.id.etAddress)
        etEmail = findViewById(R.id.etEmail)

        rgGender = findViewById(R.id.rgGender)
        rbMale = findViewById(R.id.rbMale)
        rbFemale = findViewById(R.id.rbFemale)

        btnSelect = findViewById(R.id.btnSelect)
        btnRegister = findViewById(R.id.btnRegister)
        cbTerms = findViewById(R.id.cbTerms)
    }

    private fun setupListeners() {
        btnSelect.setOnClickListener {
            val calendar = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, day ->
                    selectedDate.set(year, month, day)
                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    etBirthday.setText(sdf.format(selectedDate.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnRegister.setOnClickListener {
            validateAndRegister()
        }
    }

    private fun validateAndRegister() {
        var isValid = true

        // Reset tất cả màu nền về mặc định
        resetBackgrounds()

        // Kiểm tra First Name
        if (etFirstName.text.toString().trim().isEmpty()) {
            etFirstName.setBackgroundColor(Color.parseColor("#FFCCCC"))
            isValid = false
        }

        // Kiểm tra Last Name
        if (etLastName.text.toString().trim().isEmpty()) {
            etLastName.setBackgroundColor(Color.parseColor("#FFCCCC"))
            isValid = false
        }

        // Kiểm tra Gender
        if (rgGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Kiểm tra Birthday
        if (etBirthday.text.toString().trim().isEmpty()) {
            etBirthday.setBackgroundColor(Color.parseColor("#FFCCCC"))
            isValid = false
        }

        // Kiểm tra Address
        if (etAddress.text.toString().trim().isEmpty()) {
            etAddress.setBackgroundColor(Color.parseColor("#FFCCCC"))
            isValid = false
        }

        // Kiểm tra Email
        val email = etEmail.text.toString().trim()
        when {
            email.isEmpty() -> {
                etEmail.setBackgroundColor(Color.parseColor("#FFCCCC"))
                isValid = false
            }
            !isValidEmail(email) -> {
                etEmail.setBackgroundColor(Color.parseColor("#FFCCCC"))
                Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show()
                isValid = false
            }
        }

        // Kiểm tra Terms of Use
        if (!cbTerms.isChecked) {
            Toast.makeText(this, "Please agree to Terms of Use", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Nếu tất cả hợp lệ
        if (isValid) {
            val gender = if (rbMale.isChecked) "Male" else "Female"
            val message = """
                Registration Successful!
                Name: ${etFirstName.text} ${etLastName.text}
                Gender: $gender
                Birthday: ${etBirthday.text}
                Address: ${etAddress.text}
                Email: ${etEmail.text}
            """.trimIndent()

            Toast.makeText(this, message, Toast.LENGTH_LONG).show()

            // Có thể reset form hoặc chuyển sang màn hình khác
            // resetForm()
        } else {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetBackgrounds() {
        val defaultColor = Color.WHITE
        listOf(etFirstName, etLastName, etBirthday, etAddress, etEmail)
            .forEach { it.setBackgroundColor(defaultColor) }
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun resetForm() {
        etFirstName.setText("")
        etLastName.setText("")
        etBirthday.setText("")
        etAddress.setText("")
        etEmail.setText("")
        rgGender.clearCheck()
        cbTerms.isChecked = false
        resetBackgrounds()
    }
}