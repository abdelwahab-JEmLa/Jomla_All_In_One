package V.DiviseParSections.App.D4.ControleApps.App.FragID1.VendeursContent.Fragment.Preview

import EntreApps.Shared.Models.M09AppCompt
import EntreApps.Shared.Models.Relative_Vents.Models.M14VentPeriode
import V.DiviseParSections.App.D4.ControleApps.App.FragID1.VendeursContent.Fragment.Preview.List.View.View_M14VentPeriod.Dialog_Period_Credits
import V.DiviseParSections.App.D4.ControleApps.App.FragID1.VendeursContent.Fragment.Preview.List.ViewList_M14VentPeriod
import V.DiviseParSections.App.SectionID12.GrossistAchat.App.FragID1.CommandeProduits.Fragment.View.A.Main.Components.Ui.Dialog_Filter_Client.Dialog_Filter_Client
import V.DiviseParSections.App.Shared.Repository.A.Base.ACentralFacade
import V.DiviseParSections.App.Shared.Repository.A.Base.FocusedValues.Base.Get.Download.FocusedValuesGetter
import A_Main.Shared.Views.Dialogs.B.Dialoge.ButtonID8.Action.sendImgsViaWhatsAppBusiness
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.compose.koinInject

open class ViewModel_M14VentPeriod(val aCentralFacade: ACentralFacade) : ViewModel()

@Composable
fun ScreenM14VentPeriod(
    modifier: Modifier = Modifier,
    viewModel: ViewModel_M14VentPeriod = koinInject(),
    aCentralFacade: ACentralFacade = viewModel.aCentralFacade,
    focusedValuesGetter: FocusedValuesGetter = aCentralFacade.focusedActiveValuesFacade.focusedValuesGetter,
    list_M14VentPeriode: List<M14VentPeriode> = aCentralFacade.repositorysMainGetter.repo14VentPeriode.datasValue,
    relative_M9AppCompt: M09AppCompt? =
        aCentralFacade.focusedActiveValuesFacade.focusedValuesGetter.currentActive_M9AppCompt,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // State for dialog and selected period
    var showPeriodCreditsDialog by remember { mutableStateOf(false) }

    var active_M14VentPeriode_AuFilterAchats by remember {
        mutableStateOf(
            aCentralFacade.focusedActiveValuesFacade.focusedValuesGetter.active_Central_Values.active_M14VentPeriode_AuFilterAchats
        )
    }

    val sortedList_M14VentPeriod = list_M14VentPeriode.sortedByDescending {
        it.keyID
    }

    Box(modifier = modifier.fillMaxSize()) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.background
        ) {
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {
                Column {
                    Text(
                        text = "Périodes de Vente de ${relative_M9AppCompt?.get_DebugInfos()}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.clickable {
                            relative_M9AppCompt?.let { currentM9AppCompt ->
                                val generatedDefaultM14 = M14VentPeriode(
                                    parent_M9AppCompt_KeyID = currentM9AppCompt.keyID,
                                    parent_M9AppCompt_DebugInfos = currentM9AppCompt.get_DebugInfos(),
                                )

                                aCentralFacade.repositorysMainSetter.upsert_M14VentPeriode(
                                    generatedDefaultM14
                                )
                            }
                        }
                    )

                    ViewList_M14VentPeriod(
                        viewModel,
                        list_M14VentPeriode = sortedList_M14VentPeriod,
                        relative_M9AppCompt = relative_M9AppCompt,
                        onCalculatedAchatClick = {
                            showPeriodCreditsDialog = true
                        }
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = {
                val validPeriods = sortedList_M14VentPeriod.filter { it.balance_est_bien_calcule }
                if (validPeriods.isEmpty()) {
                    Toast.makeText(
                        context,
                        "Aucune période validée avec balance_est_bien_calcule",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@FloatingActionButton
                }
                scope.launch(Dispatchers.IO) {
                    val uri = generateBalanceSchemaImage(
                        context = context,
                        list_M14VentPeriode = sortedList_M14VentPeriod,
                        relative_M9AppCompt = relative_M9AppCompt
                    )
                    withContext(Dispatchers.Main) {
                        if (uri != null) {
                            sendImgsViaWhatsAppBusiness(
                                context = context,
                                phoneNumber = "553885037",
                                imageUris = listOf(uri),
                                clientName = relative_M9AppCompt?.nom ?: "Vendeur",
                                message = "📊 Relevé des balances des périodes de vente",
                                onResult = {}
                            )
                        } else {
                            Toast.makeText(
                                context,
                                "Erreur lors de la génération du schéma",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Schéma WhatsApp"
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Schéma WA",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        val active_Central_Values = focusedValuesGetter.currentActiveFocuced_M14VentPeriode

        if (focusedValuesGetter.active_Central_Values.vent_Au_Dialog_filter_AChats_Par_Client_Acheteur != null) {
            Dialog_Filter_Client(
                onDismiss = {
                    focusedValuesGetter.update_activeCentralValues(
                        focusedValuesGetter.active_Central_Values.copy(
                            show_Dialog_filter_AChats_Par_Client_Acheteur = false,
                            vent_Au_Dialog_filter_AChats_Par_Client_Acheteur = null
                        )
                    )
                },
                active_M14VentPeriode_AuFilterAchats = active_M14VentPeriode_AuFilterAchats
            )
        }

        val dialog_achats_ventPeriod =
            focusedValuesGetter.active_Central_Values.dialog_achats_ventPeriod

        if (dialog_achats_ventPeriod != null) {
            Dialog_Period_Credits(
                ventPeriod = dialog_achats_ventPeriod,
                repositorysMainGetter = aCentralFacade.repositorysMainGetter,
                onDismiss = {
                    focusedValuesGetter.update_activeCentralValues(
                        focusedValuesGetter.active_Central_Values.copy(
                            dialog_achats_ventPeriod = null
                        )
                    )
                }
            )
        }
    }
}
