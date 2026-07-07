package org.jellyfin.androidtv.ui.startup.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.fragment.compose.content
import coil3.compose.AsyncImage
import org.jellyfin.androidtv.R
import org.jellyfin.androidtv.ui.base.JellyfinTheme
import org.jellyfin.androidtv.ui.startup.StartupViewModel
import org.jellyfin.sdk.Jellyfin
import org.jellyfin.sdk.api.client.extensions.imageApi
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

@Composable
fun SplashScreen(splashscreenURL: String? = null) {
	Box(
		modifier = Modifier.background(colorResource(id = R.color.not_quite_black)),
	) {
		Column(
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.Center,
			modifier = Modifier.fillMaxSize(),
		) {
			if (splashscreenURL != null) {
				AsyncImage(
					model = splashscreenURL,
					contentDescription = stringResource(R.string.app_name),
					modifier = Modifier.fillMaxSize(),
					error = painterResource(R.drawable.app_logo)
				)
			} else {
				Image(
					painter = painterResource(R.drawable.app_logo),
					contentDescription = stringResource(R.string.app_name),
					modifier = Modifier
						.width(400.dp)
						.fillMaxHeight()
				)
			}
		}
	}
}

class SplashFragment : Fragment() {
	private val startupViewModel: StartupViewModel by activityViewModel()
	private val jellyfin: Jellyfin by inject()

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	) = content {
		var splashscreenUrl by remember { mutableStateOf<String?>(null) }

		LaunchedEffect(Unit) {
			val server = startupViewModel.getLastServer()
			splashscreenUrl = server
				?.takeIf { it.splashscreenEnabled }
				?.let { jellyfin.createApi(baseUrl = it.address).imageApi.getSplashscreenUrl() }
		}
		JellyfinTheme {
			SplashScreen(splashscreenUrl)
		}
	}
}
