package com.example.test3

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.test3.databinding.ItemAdapterBinding

class ItemAdapter(private var onClick: OnClickListener) :
    RecyclerView.Adapter<ItemAdapter.ItemViewModel>() {

    inner class ItemViewModel(val binding: ItemAdapterBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(student: Student) {
            //Safe Call (?.)
            //var score: String =
              //  student.score?.toString() ?: "Không hiện thị điểm" //Elvis Operator (?:)
            val score: String = student.score?.let { it.toString() } ?: "Không hiển thị điểm" // scope funtion
            //Not-null Assertion (!!)

            //Not-null Assertion (!!)
            binding.txtinfo.text = binding.root.context.getString(
                R.string.student_info,
                student!!.name,
                student!!.age,
                score
            )



//*
            binding.root.setOnClickListener {
                onClick.onClick(student.name)
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewModel {
        return ItemViewModel(
            ItemAdapterBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    private val diffCallback = object : DiffUtil.ItemCallback<Student>() {
        override fun areItemsTheSame(oldItem: Student, newItem: Student): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Student, newItem: Student): Boolean {
            return oldItem == newItem
        }

    }
     val asyncListDiffer = AsyncListDiffer(this, diffCallback)
    override fun getItemCount(): Int {
        return asyncListDiffer.currentList.size
    }

    override fun onBindViewHolder(holder: ItemViewModel, position: Int) {
        val itemstudent = asyncListDiffer.currentList[position]
        holder.bind(itemstudent)

    }
}