package com.hanif.post5hanif


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postList = mutableListOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val storyList = listOf(
            Story(R.drawable.img1, "hanif27"),
            Story(R.drawable.img2, "tanto_resing"),
            Story(R.drawable.img1, "resing2"),
            Story(R.drawable.img2, "resing3"),
            Story(R.drawable.img1, "resing4")
        )

        postList.addAll(
            listOf(
                Post(R.drawable.img1, "hanif27", R.drawable.download, "mari santai nih"),
                Post(R.drawable.img2, "tanto_resing", R.drawable.sahroni, "lorem ipsum dolor"),
                Post(R.drawable.img1, "resing2", R.drawable.download, "lorem lorem rawrrrr"),
                Post(R.drawable.img2, "resing3", R.drawable.sahroni, "hari ini menyenangkan")
            )
        )

        val storyRecyclerView = findViewById<RecyclerView>(R.id.storyRecyclerView)
        storyRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        storyRecyclerView.adapter = StoryAdapter(storyList)

        val postRecyclerView = findViewById<RecyclerView>(R.id.postRecyclerView)
        postRecyclerView.layoutManager = LinearLayoutManager(this)
        postRecyclerView.adapter = PostAdapter(postList)

        val btnAddPost = findViewById<FloatingActionButton>(R.id.btnAddPost)
        btnAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            startActivity(intent)
        }
    }
}
