package com.fira.postest5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.fira.postest5.databinding.ActivityAddPostBinding

class AddPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPostBinding
    private var selectedImageUri: Uri? = null
    private var editMode = false
    private var editPosition = -1

    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                selectedImageUri = result.data?.data
                binding.imgPreview.setImageURI(selectedImageUri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        editMode = intent.getBooleanExtra("editMode", false)
        editPosition = intent.getIntExtra("position", -1)

        if (editMode) {
            binding.etNama.setText(intent.getStringExtra("nama"))
            binding.etCaption.setText(intent.getStringExtra("caption"))
            intent.getStringExtra("imageUri")?.let {
                selectedImageUri = Uri.parse(it)
                binding.imgPreview.setImageURI(selectedImageUri)
            }
        }

        binding.imgPreview.setOnClickListener {
            val pickIntent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            galleryLauncher.launch(pickIntent)
        }

        binding.btnUpload.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val caption = binding.etCaption.text.toString().trim()

            if (nama.isEmpty()) {
                binding.etNama.error = "Nama harus diisi"
                return@setOnClickListener
            }
            if (caption.isEmpty()) {
                binding.etCaption.error = "Caption harus diisi"
                return@setOnClickListener
            }

            val resultIntent = Intent().apply {
                putExtra("nama", nama)
                putExtra("caption", caption)
                putExtra("imageUri", selectedImageUri?.toString())
                putExtra("position", editPosition)
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
