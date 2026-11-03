package Application2.App.View.Pro0.Proto.ViewS

import Application2.App.Fragment.ViewModel.ViewModel_MainFragment
import Application2.App.View.Pro0.Proto.Components.ProduitExpandState
import Application2.App.View.Pro0.Proto.ViewS.Views.Image_Displaye_app2
import EntreApps.Shared.Models.Relative_Produits.Models.M3CouleurProduitInfos
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
fun getPrixDrawables(price: Int): List<Int> {
    if (price !in 1..200) {
        return emptyList()
    }
    val da1   = com.example.clientjetpack.R.drawable.da_1
    val da2   = com.example.clientjetpack.R.drawable.da_2
    val da5   = com.example.clientjetpack.R.drawable.da_5
    val da10  = com.example.clientjetpack.R.drawable.da_10
    val da20  = com.example.clientjetpack.R.drawable.da_20
    val da50  = com.example.clientjetpack.R.drawable.da_50
    val da100 = com.example.clientjetpack.R.drawable.da_100

    val result = mutableListOf<Int>()
    var remaining = price
    while (remaining >= 100) {
        result.add(da100)
        remaining -= 100
    }
    if (remaining >= 50) {
        result.add(da50)
        remaining -= 50
    }
    while (remaining >= 20) {
        result.add(da20)
        remaining -= 20
    }
    if (remaining >= 10) {
        result.add(da10)
        remaining -= 10
    }
    if (remaining >= 5) {
        result.add(da5)
        remaining -= 5
    }
    while (remaining >= 2) {
        result.add(da2)
        remaining -= 2
    }
    if (remaining >= 1) {
        result.add(da1)
        remaining -= 1
    }
    return result
}

@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun ColorImageCard_AppEcranPresntoireJemlaCom(
    relative_M3CouleurProduitInfos: M3CouleurProduitInfos,
    expandState: ProduitExpandState,
    isSelected: Boolean = false,
    modifier: Modifier = Modifier.Companion,
    roundedCorners: RoundedCornerShape = RoundedCornerShape(12.dp),
    viewModel: ViewModel_MainFragment
) {
    val elevation = if (isSelected) 4.dp else 2.dp

    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
        shape = roundedCorners
    ) {
        Box(
            modifier = if (isSelected && relative_M3CouleurProduitInfos.il_a_une_video_presentaion) {
                Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            } else if (isSelected) {
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(370f / 500f)
            } else {
                Modifier.fillMaxSize()
            }
        ) {
            Image_Displaye_app2(
                relative_M3CouleurProduitInfos = relative_M3CouleurProduitInfos,
                expandState = expandState,
                contentScale = if (isSelected) ContentScale.Companion.Fit else ContentScale.Companion.Crop,
                modifier = Modifier.fillMaxSize(),
                viewModel = viewModel
            )

            val parentProduct = remember(relative_M3CouleurProduitInfos.parentBProduitInfosKeyID) {
                viewModel.uiState.value.list_ProductWithColors.find {
                    it.first.keyID == relative_M3CouleurProduitInfos.parentBProduitInfosKeyID
                }?.first ?: viewModel.uiState.value.list_M1Produit.find {
                    it.keyID == relative_M3CouleurProduitInfos.parentBProduitInfosKeyID
                }
            }
            if (isSelected) {
                val price = parentProduct?.clientPrixVentUnite ?: 0.0
                val drawables = getPrixDrawables(price.toInt())
                if (drawables.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        drawables.forEachIndexed { index, res ->
                            val shiftLeft = if (drawables.size >= 2) (drawables.size - 1) * 14 else 0
                            Image(
                                painter = painterResource(id = res),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(36.dp)
                                    .offset(x = (index * 14 - shiftLeft).dp, y = (index * 14).dp)
                            )
                        }
                    }
                } else if (price > 0.0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .size(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${price.toInt()}دج",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier
                                .size(38.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = RoundedCornerShape(50)
                                )
                                .padding(4.dp),
                        )
                    }
                }
            }
        }
    }
}
