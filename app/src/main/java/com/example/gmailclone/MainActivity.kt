package com.example.gmailclone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gmailclone.databinding.ActivityMainBinding

data class Email(
    val sender: String,
    val subject: String,
    val preview: String,
    val time: String,
    val avatarColor: Int,
    var isStarred: Boolean = false
)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: EmailAdapter
    private val emailList = mutableListOf<Email>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        loadEmails()
        setupRecyclerView()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Inbox"
    }

    private fun setupRecyclerView() {
        adapter = EmailAdapter(emailList) { position ->
            emailList[position].isStarred = !emailList[position].isStarred
            adapter.notifyItemChanged(position)
        }

        binding.rvEmails.layoutManager = LinearLayoutManager(this)
        binding.rvEmails.adapter = adapter
    }

    private fun loadEmails() {
        emailList.addAll(listOf(
            Email(
                "Edurila.com",
                "\$19 Only (First 10 spots) - Bestselling...",
                "Are you looking to Learn Web Designin...",
                "12:34 PM",
                0xFF42A5F5.toInt()
            ),
            Email(
                "Chris Abad",
                "Help make Campaign Monitor better",
                "Let us know your thoughts! No Images...",
                "11:22 AM",
                0xFFFF7043.toInt()
            ),
            Email(
                "Tuto.com",
                "8h de formation gratuite et les nouvea...",
                "Photoshop, SEO, Blender, CSS, WordPre...",
                "11:04 AM",
                0xFF9CCC65.toInt()
            ),
            Email(
                "support",
                "Société Ovh : suivi de vos services - hp...",
                "SAS OVH - http://www.ovh.com 2 rue K...",
                "10:26 AM",
                0xFF90A4AE.toInt()
            ),
            Email(
                "Matt from Ionic",
                "The New Ionic Creator Is Here!",
                "Announcing the all-new Creator, build...",
                "9:15 AM",
                0xFF9CCC65.toInt()
            )
        ))
    }
}