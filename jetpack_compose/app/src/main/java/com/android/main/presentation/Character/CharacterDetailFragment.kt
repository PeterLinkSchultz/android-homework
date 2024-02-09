package com.android.main.presentation.Character

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.navigation.fragment.findNavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.android.main.R
import com.android.main.data.dto.CharacterDto
import com.android.main.data.dto.EpisodeDto
import com.android.main.entity.Status
import com.android.main.presentation.List.*
import com.android.main.presentation.SelectedCharacterState
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import kotlinx.coroutines.launch

class CharacterDetailFragment: Fragment() {

    private val viewModel: CharacterDetailFragmentViewModel by viewModels {
        object: ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                return CharacterDetailFragmentViewModel() as T
            }
        }
    }

    private val pageData by lazy {
        val characterDto = (activity as SelectedCharacterState).getCharacter()

        viewModel.getEpisodeList(characterDto.episode)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                val characterDto = (activity as SelectedCharacterState).getCharacter()
                val scrollState = rememberScrollState()
                val scope = rememberCoroutineScope()

                Box(modifier = Modifier) {
                    Column(
                        modifier = Modifier
                            .background(colorResource(R.color.gray_bg))
                            .padding(0.dp, 0.dp, 0.dp, 16.dp)
                            .verticalScroll(state = scrollState)
                    ) {
                        Header(title = stringResource(id = R.string.back)) {
                            findNavController().popBackStack()
                        }
                        DetailView(character = characterDto, modifier = Modifier)
                        EpisodesList(modifier = Modifier)
                    }
                    if (scrollState.value > 500) {
                        Header(title = stringResource(id = R.string.personal_details)) {
                            scope.launch {
                                scrollState.animateScrollTo(0)
                            }
                        }
                    }
                }
            }
        }
    }

    @OptIn(ExperimentalGlideComposeApi::class)
    @Composable
    fun DetailView(character: CharacterDto, modifier: Modifier) {
        Column(modifier = modifier.fillMaxWidth()) {
            GlideImage(
                model = character.image,
                contentDescription = character.name,
                modifier = modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.FillWidth
            )
            Row(modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(text = character.name, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            Row(modifier = modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(Color.White, Color.White, Color.Transparent),
                        endX = with(LocalDensity.current) {
                            260.dp.toPx()
                        },
                        tileMode = TileMode.Decal
                    )
                )
            ) {}
            Column {
                DetailedRow(stringResource(id = R.string.live_status)) {
                    Row(verticalAlignment = Alignment.CenterVertically){
                        Box(modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(
                                when (character.status) {
                                    Status.Alive -> Color.Green
                                    Status.Dead -> Color.Red
                                    Status.unknown -> Color.Gray
                                }
                            ))
                        Spacer(modifier = Modifier.width(10.dp))
                        WhiteText(text = character.status.name)
                    }
                }
                DetailedRow(stringResource(id = R.string.with_colon, stringResource(id = R.string.gender))) {
                    WhiteText(text = stringResource(id = R.string.with_brackets, character.species, character.gender))
                }
                DetailedRow(stringResource(id = R.string.last_known_location)) {
                    WhiteText(text = character.location.name)
                }
                DetailedRow(stringResource(id = R.string.with_colon, stringResource(id = R.string.first_seen))) {
                    FirstEpisode()
                }
            }
        }
    }

    @Composable
    fun FirstEpisode() {
        val characterDto = (activity as SelectedCharacterState).getCharacter()
        var episode by remember {
            mutableStateOf<EpisodeDto?>(null)
        }
        LaunchedEffect(characterDto.id) {
            episode = viewModel.getFirstEpisode(characterDto.episode)
        }
        episode?.let {
            WhiteText(text = it.name)
        }
    }

    @Composable
    fun EpisodesList(modifier: Modifier) {
        val lazyItems = pageData.collectAsLazyPagingItems()

        Spacer(modifier = modifier.height(10.dp))
        Text(
            text = stringResource(id = R.string.with_colon, stringResource(id = R.string.episodes)),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            modifier = modifier.padding(16.dp, 8.dp)
        )
        LazyColumn(modifier = modifier.height(300.dp)) {
            items(lazyItems.itemCount) {
                item -> lazyItems[item]?.let {
                    EpisodeItem(it, modifier)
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
                            LoadingView(modifier = Modifier.fillMaxWidth())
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
    
    @Composable
    fun EpisodeItem(episode: EpisodeDto, modifier: Modifier) {
        Spacer(modifier = modifier.height(8.dp))
        Row(modifier = modifier
            .fillMaxWidth()
            .padding(0.dp, 0.dp, 20.dp, 0.dp)
            .clip(RoundedCornerShape(0.dp, 8.dp, 8.dp, 0.dp))
            .background(colorResource(id = R.color.gray_bg_2))
        ) {
            Row(modifier = modifier
                .fillMaxWidth()
                .padding(16.dp, 8.dp, 8.dp, 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(text = episode.name, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = episode.air_date, color = Color.White, fontSize = 12.sp)
                }
                Text(
                    text = episode.episode,
                    color = colorResource(id = R.color.text_gray),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}