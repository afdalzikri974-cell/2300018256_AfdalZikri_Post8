package com.afdal.post8_256

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.afdal.post8_256.databinding.ItemBookBinding


class BookAdapter(
    private val books: MutableList<Book>,
    private val onDelete: (Book, Int) -> Unit,
    private val onEdit: (Book, Int) -> Unit,
    private val onToggleDone: (Book, Int, Boolean) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    fun updateList(newBooks: List<Book>) {
        books.clear()
        books.addAll(newBooks)
        notifyDataSetChanged()
    }

    inner class BookViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book, position: Int) {

            binding.title.text = book.title
            binding.description.text = book.description ?: ""
            binding.txtDate.text = book.release ?: ""

            val isDone = book.done

            binding.root.alpha = if (isDone) 0.5f else 1f

            binding.title.paint.isStrikeThruText = isDone

            val gray = Color.parseColor("#9E9E9E")
            val normalTitle = Color.parseColor("#1A1A1A")
            val normalDesc = Color.parseColor("#666666")
            val normalDate = Color.parseColor("#4169E1")

            if (isDone) {
                binding.title.setTextColor(gray)
                binding.description.setTextColor(gray)
                binding.txtDate.setTextColor(gray)

                binding.txtDate.setBackgroundResource(R.drawable.bg_date)
                binding.txtDate.alpha = 0.5f
            } else {
                binding.title.setTextColor(normalTitle)
                binding.description.setTextColor(normalDesc)
                binding.txtDate.setTextColor(normalDate)

                binding.txtDate.setBackgroundResource(R.drawable.bg_date)
                binding.txtDate.alpha = 1f
            }

            // Checkbox
            binding.checkDone.setOnCheckedChangeListener(null)
            binding.checkDone.isChecked = isDone

            binding.checkDone.setOnCheckedChangeListener { _, isChecked ->
                book.done = isChecked
                onToggleDone(book, position, isChecked)

                notifyItemChanged(position)
            }

            // Delete
            binding.btnDelete.setOnClickListener { onDelete(book, position) }

            // Edit
            binding.root.setOnClickListener { onEdit(book, position) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(books[position], position)
    }

    override fun getItemCount() = books.size
}