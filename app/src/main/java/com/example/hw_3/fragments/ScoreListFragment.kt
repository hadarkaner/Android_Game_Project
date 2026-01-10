package com.example.hw_3.fragments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.hw_3.R
import com.example.hw_3.data.ScoreAdapter
import com.example.hw_3.data.ScoreItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ScoreListFragment : Fragment() {

    var onItemClick: ((ScoreItem) -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_score_list, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.score_recycler_view)

        val sharedPref = requireContext().getSharedPreferences("MyGamePrefs", Context.MODE_PRIVATE)
        val json = sharedPref.getString("SCORE_LIST", null)

        val type = object : TypeToken<MutableList<ScoreItem>>() {}.type
        val scoreList: List<ScoreItem> = try {
            if (json == null) listOf() else Gson().fromJson(json, type)
        } catch (e: Exception) {
            listOf()
        }

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = ScoreAdapter(scoreList) { scoreItem ->
            onItemClick?.invoke(scoreItem)
        }

        return view
    }
}