package com.hanif.post5hanif


import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast

class AddPostActivity : AppCompatActivity() {

    private lateinit var imgPreview: ImageView
    private lateinit var edtNama: EditText
    private lateinit var edtCaption: EditText
    private lateinit var btnUpload: Button

    private var selectedImageUri: Uri? = null

    // Launcher untuk ambil gambar dari galeri
    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            if (uri != null) {
                selectedImageUri = uri
                imgPreview.setImageURI(uri)
            } else {
                Toast.makeText(this, "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        // Hubungkan dengan view di XML
        imgPreview = findViewById(R.id.imgPreview)
        edtNama = findViewById(R.id.etNama)
        edtCaption = findViewById(R.id.etCaption)
        btnUpload = findViewById(R.id.btnUpload)

        // Klik gambar → buka galeri
        imgPreview.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        // Klik tombol Upload → kirim data kembali
        btnUpload.setOnClickListener {
            val nama = edtNama.text.toString().trim()
            val caption = edtCaption.text.toString().trim()

            if (nama.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
                Toast.makeText(this, "Isi semua field dan pilih gambar!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultIntent = Intent().apply {
                putExtra("nama", nama)
                putExtra("caption", caption)
                putExtra("imageUri", selectedImageUri.toString())
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
