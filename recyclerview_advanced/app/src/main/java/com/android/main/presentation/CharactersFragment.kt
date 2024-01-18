package com.android.main.presentation

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.main.databinding.CharactersFragmentBinding
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class CharactersFragment: Fragment() {

    private var _binding: CharactersFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CharactersFragmentViewModel by viewModels {
        object: ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return CharactersFragmentViewModel() as T
            }
        }
    }

    private lateinit var listAdapter: CharactersAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = CharactersFragmentBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(binding.characterList) {
            listAdapter = CharactersAdapter()
            adapter = listAdapter
            layoutManager = LinearLayoutManager(this@CharactersFragment.context, RecyclerView.VERTICAL, false)
//            addItemDecoration(VerticalGridItemDecorator(context, 16))
            setHasFixedSize(true)
        }
        viewModel.getList().onEach {
            Log.i("Load on each", it.toString())
            listAdapter.submitData(it)
        }.launchIn(viewLifecycleOwner.lifecycleScope)
    }
}