package com.android.main.presentation.Location

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.android.main.presentation.List.*

class LocationsFragment: Fragment() {

    private val viewModel: LocationsFragmentViewModel by viewModels {
        object: ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return LocationsFragmentViewModel() as T
            }
        }
    }
    private val pageData by lazy { viewModel.getList() }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                LocationList()
            }
        }
    }

    @Composable
    fun LocationList() {
        val lazyItems = pageData.collectAsLazyPagingItems()

        LazyColumn {
            items(lazyItems.itemCount) {
                item -> lazyItems[item]?.let {
                    LocationItem(location = it)
                }
            }
            lazyItems.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item {
                            LoadingView(modifier = Modifier.fillParentMaxSize())
                        }
                    }
                    loadState.append is LoadState.Loading -> {
                        item {
                            LoadingView(modifier = Modifier)
                        }
                    }
                loadState.refresh is LoadState.Error -> {
                    val e = loadState.refresh as LoadState.Error
                    item {
                        ErrorView(
                            message = e.error.localizedMessage!!,
                            modifier = Modifier.fillParentMaxSize(),
                            onClickRetry = { retry() }
                        )
                    }
                }
                loadState.append is LoadState.Error -> {
                    val e = lazyItems.loadState.append as LoadState.Error
                    item {
                        ErrorView(
                            modifier = Modifier,
                            message = e.error.localizedMessage!!,
                            onClickRetry = { retry() }
                        )
                    }
                }
                }
            }
        }
    }
}
