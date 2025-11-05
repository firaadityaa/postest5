package com.fira.postest5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val postList: MutableList<Post>,
    private val listener: PostActionListener
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val profileImage: ImageView = view.findViewById(R.id.profileImage)
        val username: TextView = view.findViewById(R.id.username)
        val postImage: ImageView = view.findViewById(R.id.postImage)
        val caption: TextView = view.findViewById(R.id.caption)
        val btnMenu: ImageButton = view.findViewById(R.id.btnMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        // Foto profil
        holder.profileImage.setImageResource(post.profileImageResId)

        // Nama pengguna dan caption
        holder.username.text = post.username
        holder.caption.text = post.caption

        // Gambar post (dari resource atau dari galeri)
        if (!post.imageUri.isNullOrEmpty()) {
            holder.postImage.setImageURI(post.imageUri.toUri())
        } else if (post.imageResId != 0) {
            holder.postImage.setImageResource(post.imageResId)
        } else {
            holder.postImage.setImageResource(R.drawable.e)
        }


        // Tombol menu (edit/hapus)
        holder.btnMenu.setOnClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.menu_post, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu_edit -> {
                        listener.onEdit(post, position)
                        true
                    }
                    R.id.menu_delete -> {
                        listener.onDelete(post, position)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int = postList.size
}
