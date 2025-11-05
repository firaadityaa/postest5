package com.fira.postest5

import android.app.Activity
import android.content.Intent
import android.widget.Toast
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.fira.postest5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postList = mutableListOf<Post>()

    private var editPosition = -1

    // Launcher: untuk Add atau Edit
    private val addOrEditLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                val data = result.data!!
                val nama = data.getStringExtra("nama") ?: return@registerForActivityResult
                val caption = data.getStringExtra("caption") ?: return@registerForActivityResult
                val imageUri = data.getStringExtra("imageUri")
                val position = data.getIntExtra("position", -1)

                if (position == -1) {
                    // Tambah post baru
                    val newPost = Post(
                        profileImageResId = R.drawable.a,
                        username = nama,
                        caption = caption,
                        imageResId = 0,
                        imageUri = imageUri
                    )
                    postList.add(0, newPost)
                    postAdapter.notifyItemInserted(0)
                    binding.postRecyclerView.scrollToPosition(0)
                } else {
                    // Edit post lama
                    val editedPost = postList[position].copy(
                        username = nama,
                        caption = caption,
                        imageUri = imageUri
                    )
                    postList[position] = editedPost
                    postAdapter.notifyItemChanged(position)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val storyList = listOf(
            Story(R.drawable.a, "fira"),
            Story(R.drawable.b, "wawa"),
            Story(R.drawable.c, "hanif"),
            Story(R.drawable.d, "rakha"),
            Story(R.drawable.e, "hani"),
            Story(R.drawable.f, "imbuh"),
            Story(R.drawable.g, "bayu")
        )

        postList.addAll(
            listOf(
                Post(R.drawable.a, "fira", R.drawable.h, "Hari ini seru banget"),
                Post(R.drawable.b, "wawa", R.drawable.i, "Makan-makan bersama"),
                Post(R.drawable.c, "hanif", R.drawable.j, "Belajar bersama"),
                Post(R.drawable.d, "rakha", R.drawable.k, "Nice coffee")
            )
        )

        postAdapter = PostAdapter(postList, object : PostActionListener {
            override fun onEdit(post: Post, position: Int) {
                val intent = Intent(this@MainActivity, AddPostActivity::class.java).apply {
                    putExtra("editMode", true)
                    putExtra("position", position)
                    putExtra("nama", post.username)
                    putExtra("caption", post.caption)
                    putExtra("imageUri", post.imageUri) // bisa null
                }
                addOrEditLauncher.launch(intent)
            }

            override fun onDelete(post: Post, position: Int) {
                postList.removeAt(position)
                postAdapter.notifyItemRemoved(position)
                Toast.makeText(this@MainActivity, "Post dihapus", Toast.LENGTH_SHORT).show()
            }
        })

        binding.postRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.postRecyclerView.adapter = postAdapter

        storyAdapter = StoryAdapter(storyList)
        binding.storyRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.storyRecyclerView.adapter = storyAdapter

        binding.btnAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addOrEditLauncher.launch(intent)
        }
    }
}
