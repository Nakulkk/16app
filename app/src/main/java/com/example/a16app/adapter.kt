package com.example.a16app

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import de.hdodenhof.circleimageview.CircleImageView

class Adapter(context: Activity, private val arrayList: ArrayList<User>) :
    ArrayAdapter<User>(context, R.layout.listdis, arrayList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View = convertView ?: LayoutInflater.from(context).inflate(R.layout.listdis, parent, false)

        val imageView: CircleImageView = view.findViewById(R.id.profile_image)
        val textView: TextView = view.findViewById(R.id.nameTextView)
        val statusTextView: TextView = view.findViewById(R.id.statusTextView)

        val user = arrayList[position]

        imageView.setImageResource(user.Pic)
        textView.text = user.name
        statusTextView.text = user.Msg

        return view
    }
}
