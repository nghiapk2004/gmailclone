package com.example.gmailclone

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gmailclone.databinding.ItemEmailBinding

class EmailAdapter(
    private val emails: List<Email>,
    private val onStarClick: (Int) -> Unit
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    inner class EmailViewHolder(val binding: ItemEmailBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val binding = ItemEmailBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EmailViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]

        holder.binding.apply {
            // Avatar
            tvAvatar.text = email.sender.first().uppercase()
            tvAvatar.setBackgroundColor(email.avatarColor)

            // Email info
            tvSender.text = email.sender
            tvSubject.text = email.subject
            tvPreview.text = email.preview
            tvTime.text = email.time

            // Star icon
            ivStar.setImageResource(
                if (email.isStarred) R.drawable.ic_star_filled
                else R.drawable.ic_star_border
            )

            ivStar.setOnClickListener {
                onStarClick(position)
            }
        }
    }

    override fun getItemCount() = emails.size
}