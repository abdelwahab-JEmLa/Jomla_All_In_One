package V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List

import Application4.App.Main.A.Navigation.Component.FragmentNavigationHandler_NewProto
import EntreApps.Shared.Models.M00CentralParametresOfAllApps
import EntreApps.Shared.Models.Relative_Vents.Models.M10OperationVentCouleur
import EntreApps.Shared.Models.Relative_Vents.Models.M13TarificationInfos
import EntreApps.Shared.Models.Relative_Vents.Models.M14VentPeriode
import EntreApps.Shared.Models.Relative_Vents.Models.M8BonVent
import EntreApps.Shared.Models.Relative_Vents.Models.M8BonVent.Companion.sum_totale_et_benifice
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Views.navigation_smart_by_type
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Bottons.View.ButtonAutreEtates
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List.Dialogs.AddToStockDialog
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List.Dialogs.ChangeDispoDialog
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List.Dialogs.SaveDispoForCamionDialog
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List.View.Buttons.View.Button_StockOptions_AddColorsToEchantillons
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List.View.Buttons.View.Button_StockOptions_AddToStock
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List.View.Buttons.View.Button_StockOptions_ResetEchantillons
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.List.View.Buttons.View.Button_StockOptions_SubtractFromDepot
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Z.HistoriquesBons.List.ViewModel.E0AfficheHistoriqueTransactionsViewModel
import V.DiviseParSections.App.B.ClientUisView.App.FragID2.PanierFinaleDAchat.Fragment.B.View.W.Modules.PrintReceiptHandler.Module.PrintReceiptHandler_Juil
import V.DiviseParSections.App.Shared.Repository.A.Base.ACentralFacade
import V.DiviseParSections.App.Shared.Repository.A.Base.DebugsTests.getSemanticsTag
import V.DiviseParSections.App.Shared.Repository.A.Base.FocusedValues.Base.Get.Download.FocusedValuesGetter
import V.DiviseParSections.App.Shared.Repository.A.Base.MainRepositoys.Base.Get.Download.RepositorysMainGetter
import V.DiviseParSections.App.Shared.Repository.A.Base.MainRepositoys.Base.Set.Upload.RepositorysMainSetter
import V.DiviseParSections.App.Shared.Repository.DisponibilityEtates
import V.DiviseParSections.App.Shared.Repository.Repo17MessageVocale.Repository.M17MessageVocale
import Z_CodePartageEntreApps.Modules.DatesHandler
import Z_CodePartageEntreApps.Modules.FragmentNavigationHandler
import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("DefaultLocale")
@Composable
fun View_MainItem(
    viewModel: E0AfficheHistoriqueTransactionsViewModel,
    aCentralFacade: ACentralFacade = viewModel.aCentralFacade,
    focusedValuesGetter: FocusedValuesGetter = aCentralFacade.focusedActiveValuesFacade.focusedValuesGetter,
    repositorysMainGetter: RepositorysMainGetter = viewModel.aCentralFacade.repositorysMainGetter,
    repositorysMainSetter: RepositorysMainSetter = viewModel.aCentralFacade.repositorysMainSetter,
    fragmentNavigationHandler: FragmentNavigationHandler = aCentralFacade.modulesCentral.fragmentNavigationHandler,
    fragmentNavigationHandler_NewProto: FragmentNavigationHandler_NewProto,
    printReceiptHandler: PrintReceiptHandler_Juil = aCentralFacade.modulesCentral.printReceiptHandler,
    relative_M8BonVent: M8BonVent,
    relative_list_Vent: List<M10OperationVentCouleur>,
    max_height: Dp = 100.dp
) {
    // State for delete confirmation dialog
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showCreateCartonBonDialog by remember { mutableStateOf(false) }
    var showMoveToLastVentPeriodDialog by remember { mutableStateOf(false) }

    val activeCentralValues by remember { derivedStateOf { focusedValuesGetter.active_Central_Values } }
    val relative_M17Message =
        repositorysMainGetter.find_By_KeyID_M17MessageVocale(relative_M8BonVent.parent_M17Message_KeyID)
    val relative_Client =
        repositorysMainGetter.find_M2Client(relative_M8BonVent.parent_M2Client_KeyID)
    val relative_list_ =
        repositorysMainGetter.find_M2Client(relative_M8BonVent.parent_M2Client_KeyID)


    val hasVoiceMessage =
        relative_M17Message?.nomDeSonOriginaleFichie != null && relative_M17Message.nomDeSonOriginaleFichie != "null"
    val audioRecorderAndPlayHandler = viewModel.audioRecorderAndPlayHandler
    val datesHandler = DatesHandler()
    val etateActuellementEst = relative_M8BonVent.etateActuellementEst
    val activeM8BonVentId =
        viewModel.aCentralFacade.focusedActiveValuesFacade.focusedValuesGetter.activeOnVent_M8BonVent?.vid
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val playbackProgress by audioRecorderAndPlayHandler.playbackProgress.collectAsState()

    // State for credit payment dialog
    var showCreditDialog by remember { mutableStateOf(false) }
    var targeted_M8Transaction_Pour_Credit by remember { mutableStateOf<M8BonVent?>(null) }

    // Fixed: Properly observe the StateFlow for repo17MessageVocale data
    val repo17MessageVocaleData by aCentralFacade.repositorysMainGetter.repo17MessageVocale.datasValue.collectAsState()

    val isCurrentlyPlaying = remember(
        playbackProgress.isPlaying,
        audioRecorderAndPlayHandler.getCurrentPlaybackSession()?.parentMessageVID
    ) {
        audioRecorderAndPlayHandler.getCurrentPlaybackSession()?.parentMessageVID == relative_M8BonVent.vid && playbackProgress.isPlaying
    }

    val isCurrentlyDownloading = remember(
        playbackProgress.isDownloading,
        audioRecorderAndPlayHandler.getCurrentPlaybackSession()?.parentMessageVID
    ) {
        audioRecorderAndPlayHandler.getCurrentPlaybackSession()?.parentMessageVID == relative_M8BonVent.vid && playbackProgress.isDownloading
    }

    val sumBonVents by remember {
        derivedStateOf {
            get_sum_Bon_Vents(repositorysMainGetter, relative_M8BonVent)
        }
    }


    LaunchedEffect(relative_M8BonVent.vid, isCurrentlyPlaying) {
        if (isCurrentlyPlaying) {
            try {
                while (isCurrentlyPlaying && audioRecorderAndPlayHandler.isPlaying()) {
                    audioRecorderAndPlayHandler.updatePlaybackProgress()
                    delay(100)
                    if (audioRecorderAndPlayHandler.getCurrentPlaybackSession()?.parentMessageVID != relative_M8BonVent.vid) {
                        break
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    DisposableEffect(relative_M8BonVent.vid) {
        onDispose {
            try {
                val currentSession = audioRecorderAndPlayHandler.getCurrentPlaybackSession()
                if (currentSession?.parentMessageVID == relative_M8BonVent.vid) {
                    audioRecorderAndPlayHandler.stopPlayback()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    if (etateActuellementEst == M8BonVent.EtateActuellementEst.ON_MODE_COMMEND_ACTUELLEMENT
        && activeM8BonVentId != relative_M8BonVent.vid &&
        !M00CentralParametresOfAllApps.get_Default().itsDevMode
    ) {
        LaunchedEffect(key1 = Unit) {
            while (true) {
                delay(500)
            }
        }
    }
    var showAddToStockDialog by remember { mutableStateOf(false) }
    var showChangeDispoDialog by remember { mutableStateOf(false) }
    var showSaveDispoDialog by remember { mutableStateOf(false) }
    var showStockOptionsDialog by remember { mutableStateOf(false) }
    var showLabels by remember { mutableStateOf(false) }

    fun save_Current_Dispo_To_Camion_Presentation(): Unit {
        // Obtenir toutes les opérations de vente liées à ce bon
        val ventOperations = repositorysMainGetter.repo10OperationVentCouleur.datasValue.filter {
            it.parent_M8BonVent_KeyId == relative_M8BonVent.keyID
        }

        var successCount = 0
        var totalProducts = 0
        val savedStates = mutableMapOf<String, DisponibilityEtates>()

        ventOperations.forEach { vent ->
            // Trouver le M1Produit parent correspondant
            val produit = repositorysMainGetter.repo1ProduitInfos.datasValue.find {
                it.keyID == vent.parent_M1Produit_KeyId
            }

            // Sauvegarder l'état actuel dans disponibilityEtates_Pour_presentaion_par_Camion
            produit?.let { prod ->
                totalProducts++
                val currentState = prod.disponibilityEtates

                repositorysMainSetter.upsert_M1Produit(
                    prod.copy(
                        disponibilityEtates_Pour_presentaion_par_Camion = currentState,
                        dernierTimeTampsSynchronisationAvecFireBase = System.currentTimeMillis()
                    )
                )

                savedStates[prod.nom] = currentState
                successCount++
            }
        }

        // Message de confirmation
        Toast.makeText(
            context,
            "تم حفظ حالة $successCount منتج لعرض الشاحنة",
            Toast.LENGTH_SHORT
        ).show()
    }

    fun add_Bon_Au_Stock(): Unit {
        repositorysMainGetter.repo10OperationVentCouleur.datasValue.filter {
            it.parent_M8BonVent_KeyId == (focusedValuesGetter.activeOnVent_M8BonVent?.keyID ?: "")
        }.forEach { vent ->
            repositorysMainGetter.repo03CouleurProduitInfos.datasValue.find {
                vent.parent_M3CouleurProduit_KeyID == it.keyID
            }?.let {
                repositorysMainSetter.addOrUpdateData_M3CouleurProduitInfos(
                    it.copy(
                        count_Don_Depot = vent.quantity
                    )
                )
            }
        }
    }

    fun change_Dispo_Produits(newDisponibilityEtate: DisponibilityEtates): Unit {
        val ventOperations = repositorysMainGetter.repo10OperationVentCouleur.datasValue.filter {
            it.parent_M8BonVent_KeyId == relative_M8BonVent.keyID
        }

        var successCount = 0
        var totalProducts = 0

        ventOperations.forEach { vent ->
            val produit = repositorysMainGetter.repo1ProduitInfos.datasValue.find {
                it.keyID == vent.parent_M1Produit_KeyId
            }

            produit?.let { prod ->
                totalProducts++
                repositorysMainSetter.upsert_M1Produit(
                    prod.copy(
                        disponibilityEtates = newDisponibilityEtate,
                        dernierTimeTampsSynchronisationAvecFireBase = System.currentTimeMillis()
                    )
                )
                successCount++
            }
        }

        val message = when (newDisponibilityEtate) {
            DisponibilityEtates.DISPO -> "تم تغيير $successCount منتج إلى 'متوفر'"
            DisponibilityEtates.NON_DISPO -> "تم تغيير $successCount منتج إلى 'غير متوفر'"
            DisponibilityEtates.PETITE_PROBABILITY -> "تم تغيير $successCount منتج إلى 'احتمال كبير'"
        }

        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    Card(
        modifier = Modifier
            .getSemanticsTag(relative_M17Message, "")
            .fillMaxWidth()
            .height(130.dp),
        colors = CardDefaults.cardColors(
            containerColor = relative_M8BonVent.etateActuellementEst.color

        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            // Top row with delete button and sum card
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp), // Increased padding for better height utilization
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        showDeleteDialog = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        tint = Color.White
                    )
                }

                // Buttons section (credit and print)
                Row(
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Credit button - only once for COMMANDE_LIVRAI state
                    if (etateActuellementEst == M8BonVent.EtateActuellementEst.COMMANDE_LIVRAI) {
                        M8BonVent.EtateActuellementEst.Cette_Transaction_Type_Est_Credit.ButtonAutreEtates(
                            clickedClient = relative_Client?.id ?: 0L,
                            onClick = { bonVent ->
                                targeted_M8Transaction_Pour_Credit = bonVent
                                showCreditDialog = true
                            }
                        )
                    }

                    // Print Credit Button - for both credit transactions and delivered orders
                    if (etateActuellementEst == M8BonVent.EtateActuellementEst.Cette_Transaction_Type_Est_Credit ||
                        etateActuellementEst == M8BonVent.EtateActuellementEst.COMMANDE_LIVRAI
                    ) {
                        IconButton(
                            onClick = {
                                coroutineScope.launch {
                                    // FIXED: Pass the required credit and payment parameters
                                    val creditAmount = sumBonVents
                                    val versementAmount = relative_M8BonVent.versement

                                    printReceiptHandler.print_Credit(
                                        context = context,
                                        client = relative_Client,
                                        bonVent = relative_M8BonVent.copy(
                                            sum_De_Totale_Vents = creditAmount,
                                            versement = versementAmount
                                        ),
                                        scope = coroutineScope
                                    )

                                    Toast.makeText(
                                        context,
                                        "طباعة إيصال الدفع - Credit Receipt Printed",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Print,
                                contentDescription = "Print Credit Receipt",
                                tint = Color.White
                            )
                        }
                    }
                }

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    item {
                        IconButton(
                            onClick = { showLabels = !showLabels }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = if (showLabels) "إخفاء العناوين" else "إظهار العناوين",
                                tint = if (showLabels) MaterialTheme.colorScheme.primary else Color.White
                            )
                        }
                    }
                    item {
                        Card {
                            Text(
                                text = relative_M8BonVent.parent_M14VentPeriod_KeyId,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    item {
                        Button_StockOptions_SubtractFromDepot(
                            onDismiss = { },
                            repositorysMainGetter = repositorysMainGetter,
                            repositorysMainSetter = repositorysMainSetter,
                            relative_M8BonVent = relative_M8BonVent,
                            context = context,
                            couleurs = relative_list_Vent
                        )
                    }
                    item {
                        // Recalcule le sum_De_Totale_Vents de ce M8BonVent a partir de ses
                        // operations de vente (relative_list_Vent) puis persiste la nouvelle
                        // valeur via update_M8BonVent. Voir M8BonVent.sum_totale_et_benifice
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {
                                    val recalculatedSums = relative_M8BonVent.sum_totale_et_benifice(
                                        vents = relative_list_Vent,
                                        tariffs = emptyList<M13TarificationInfos>()
                                    )

                                    repositorysMainSetter.update_M8BonVent(
                                        relative_M8BonVent.copy(
                                            sum_De_Totale_Vents = recalculatedSums.totale_vents,
                                            dernierTimeTampsSynchronisationAvecFireBase = System.currentTimeMillis()
                                        )
                                    )

                                    Toast.makeText(
                                        context,
                                        "تم تحديث المجموع الكلي للبون",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = "Update Bon Total",
                                    tint = Color.White
                                )
                            }
                            if (showLabels) {
                                Text(
                                    text = "تحديث المجموع",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                            }
                        }
                    }
                    item {
                        if (sumBonVents > 0.0) {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White.copy(alpha = 0.15f)
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                if (etateActuellementEst == M8BonVent.EtateActuellementEst.Cette_Transaction_Type_Est_Credit) {
                                    // Enhanced compact version with better spacing
                                    Row(
                                        modifier = Modifier.padding(
                                            horizontal = 12.dp,
                                            vertical = 8.dp
                                        ), // Increased padding
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Remaining amount (primary)
                                        Text(
                                            text = String.format(
                                                "%.2f",
                                                sumBonVents - relative_M8BonVent.sum_De_Credit_Fait
                                            ),
                                            style = MaterialTheme.typography.titleMedium, // Slightly larger
                                            fontWeight = FontWeight.Bold,
                                            color = if (sumBonVents - relative_M8BonVent.versement > 0) {
                                                 Color.White.copy(alpha = 0.9f)
                                             } else {
                                                 Color.Green.copy(alpha = 0.9f)
                                             }
                                         )
                                         Spacer(modifier = Modifier.width(6.dp))
                                         Text(
                                             text = "دج متبقي",
                                             style = MaterialTheme.typography.bodyMedium, // Larger text
                                             color = Color.White.copy(alpha = 0.8f)
                                         )
 
                                         Spacer(modifier = Modifier.width(10.dp))
 
                                         // Separator
                                         Text(
                                             text = "|",
                                             style = MaterialTheme.typography.bodyMedium,
                                             color = Color.White.copy(alpha = 0.6f)
                                         )
 
                                         Spacer(modifier = Modifier.width(10.dp))
 
                                         // Amount paid (compact)
                                         Text(
                                             text = String.format("%.2f", relative_M8BonVent.versement),
                                             style = MaterialTheme.typography.bodyMedium, // Larger text
                                             fontWeight = FontWeight.Medium,
                                             color = Color.White.copy(alpha = 0.9f)
                                         )
                                         Spacer(modifier = Modifier.width(4.dp))
                                         Text(
                                             text = "مدفوع",
                                             style = MaterialTheme.typography.bodyMedium,
                                             color = Color.White.copy(alpha = 0.7f)
                                         )
                                     }
                                 } else {
                                     Row(
                                         modifier = Modifier.padding(
                                             horizontal = 12.dp,
                                             vertical = 8.dp
                                         ), // Increased padding
                                         verticalAlignment = Alignment.CenterVertically
                                     ) {
                                         Text(
                                             text = String.format("%.2f", sumBonVents),
                                             style = MaterialTheme.typography.titleMedium,
                                             fontWeight = FontWeight.Bold,
                                             color = Color.White
                                         )
                                         Spacer(modifier = Modifier.width(6.dp))
                                         Text(
                                             text = "دج",
                                             style = MaterialTheme.typography.bodyMedium,
                                             color = Color.White.copy(alpha = 0.9f)
                                         )
                                     }
                                 }
                             }
                         }
                     }
 
                     item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {
                                    showCreateCartonBonDialog = true
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Create Cartons Bon",
                                    tint = Color.White
                                )
                            }
                            if (showLabels) {
                                Text(
                                    text = "كراتين",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                            }
                        }
                    }
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {
                                    showMoveToLastVentPeriodDialog = true
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = "Move Bon to Selected Vent Period",
                                    tint = Color.White
                                )
                            }
                            if (showLabels) {
                                Text(
                                    text = "نقل لفترة",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                            }
                        }
                    }
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {
                                    showChangeDispoDialog = true
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.SwapHoriz, // Icône pour changer l'état
                                    contentDescription = "Change Availability",
                                    tint = Color.White
                                )
                            }
                            if (showLabels) {
                                Text(
                                    text = "تغيير التوفر",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                            }
                        }
                    }
 
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {
                                    showSaveDispoDialog = true
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Save,
                                    contentDescription = "Save Availability State for Camion",
                                    tint = Color.White
                                )
                            }
                            if (showLabels) {
                                Text(
                                    text = "حفظ التوفر",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                            }
                        }
                    }
 
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {
                                    showStockOptionsDialog = true
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Receipt,
                                    contentDescription = "Add to Stock",
                                    tint = Color.White
                                )
                            }
                            if (showLabels) {
                                Text(
                                    text = "إضافة للمخزون",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .padding(top = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (etateActuellementEst == M8BonVent.EtateActuellementEst.ON_MODE_COMMEND_ACTUELLEMENT) {
                        IconButton(
                            onClick = {
                                aCentralFacade.focusedActiveValuesFacade
                                    .focusedValuesSetter
                                    .setIN_M9CurrentApp_onVentM8BonVentKey(
                                        relative_M8BonVent
                                    )

                                navigation_smart_by_type(
                                    fragmentNavigationHandler = fragmentNavigationHandler,
                                    fragmentNavigationHandler_NewProto = fragmentNavigationHandler_NewProto,
                                )
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Select Transaction",
                                tint = if (activeM8BonVentId == relative_M8BonVent.vid) {
                                    Color.White
                                } else {
                                    Color.Red
                                }
                            )
                        }
                    }

                    Text(
                        text = "  ${
                            relative_M8BonVent.parent_M14VentPeriod_KeyId.takeLast(3).uppercase()
                        }",
                        style = MaterialTheme.typography.bodyLarge, // Larger text
                        color = Color.White
                    )

                    Text(
                        text = "  ${
                            datesHandler.getDateAndTimStringAvecSeconds(
                                relative_M8BonVent.creationTimestamps
                            ).time
                        }",
                        style = MaterialTheme.typography.bodyLarge, // Larger text
                        color = Color.White
                    )

                    Text(
                        text = "  ${
                            datesHandler.getDateAndTimStringAvecSeconds(
                                relative_M8BonVent.creationTimestamps
                            ).date
                        }",
                        style = MaterialTheme.typography.bodyLarge, // Larger text
                        color = Color.White
                    )

                    val distanceSemain = datesHandler.getAbrgDistanceSemain(
                        relative_M8BonVent.creationTimestamps
                    )
                    if (distanceSemain.isNotEmpty()) {
                        Text(
                            text = "  $distanceSemain",
                            style = MaterialTheme.typography.bodyLarge, // Larger text
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = etateActuellementEst.nomArabe,
                        style = MaterialTheme.typography.bodyMedium, // Enhanced text size
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.End,
                        color = Color.White
                    )

                    Text(
                        text = " --",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.End,
                        color = Color.White
                    )

                    Text(
                        text = relative_M8BonVent.keyID.takeLast(4),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.End,
                        color = Color.White,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp)) // Enhanced spacing

                if (relative_M8BonVent.sum_De_Totale_Vents > 0.0) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp), // Enhanced vertical padding
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "المجموع: ",
                            style = MaterialTheme.typography.bodyLarge, // Larger text
                            color = Color.White,
                            fontWeight = FontWeight.Medium
                        )

                        Text(
                            text = String.format("%.2f دج", relative_M8BonVent.sum_De_Totale_Vents),
                            style = MaterialTheme.typography.bodyLarge, // Larger text
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        // Show credit amount if there's any credit made
                        if (relative_M8BonVent.sum_De_Credit_Fait > 0.0) {
                            Text(
                                text = "دفع: ",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                            Text(
                                text = String.format(
                                    "%.2f دج",
                                    relative_M8BonVent.sum_De_Credit_Fait
                                ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.8f),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                fun update_etate_Listening_relative_M17Message(): Unit {
                    val new = relative_M17Message?.copy(
                        etate = M17MessageVocale.Etate.ECOUTE
                    )
                    if (new != null) {
                        repositorysMainSetter.upsert_M17MessageVocale(new)
                    }
                }

                // Voice message player section - enhanced for better height utilization
                if (hasVoiceMessage) {
                    Spacer(modifier = Modifier.height(8.dp)) // Enhanced spacing

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp), // Enhanced vertical padding
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Play/Stop button - enhanced size
                        IconButton(
                            onClick = {
                                coroutineScope.launch {
                                    when {
                                        isCurrentlyPlaying -> {
                                            val stopResult =
                                                audioRecorderAndPlayHandler.stopPlayback()
                                            if (stopResult.isFailure) {
                                                val errorMessage =
                                                    "Erreur lors de l'arrêt: ${stopResult.exceptionOrNull()?.message}"
                                                Toast.makeText(
                                                    context,
                                                    errorMessage,
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }

                                        else -> {
                                            val audioSource =
                                                relative_M17Message?.nomDeSonOriginaleFichie
                                                    ?: ""

                                            val playResult =
                                                audioRecorderAndPlayHandler.startPlayback(
                                                    context = context,
                                                    parentMessageVID = relative_M8BonVent.vid,
                                                    firebaseUrl = audioSource,
                                                    onPlaybackComplete = {
                                                        // Update M8BonVent as before
                                                        if (!relative_M8BonVent.sonVocaleEstEcoute) {
                                                            val currentTimestamp =
                                                                datesHandler.getCurrentTimestamps()
                                                            viewModel.r_0_0_HeadOfRepositorys_SQL_Repository.upsertUneDataEtReturnVID(
                                                                relative_M8BonVent.copy(
                                                                    sonVocaleEstEcoute = true,
                                                                    sonEcoutementEstFaitAutimestamps = currentTimestamp
                                                                )
                                                            ) {}
                                                        }

                                                        // Update M17MessageVocale to ECOUTE state
                                                        update_etate_Listening_relative_M17Message()
                                                    },
                                                    onPlaybackError = { errorMessage ->
                                                        Toast.makeText(
                                                            context,
                                                            "Erreur de lecture du message vocal: $errorMessage",
                                                            Toast.LENGTH_LONG
                                                        ).show()
                                                    }
                                                )
                                            if (playResult.isFailure) {
                                                val errorMessage =
                                                    "Erreur lors du démarrage: ${playResult.exceptionOrNull()?.message}"
                                                Toast.makeText(
                                                    context,
                                                    errorMessage,
                                                    Toast.LENGTH_LONG
                                                ).show()
                                            }
                                        }
                                    }
                                }
                            },
                            enabled = !isCurrentlyDownloading,
                            modifier = Modifier.padding(4.dp) // Enhanced padding
                        ) {
                            Icon(
                                imageVector = when {
                                    isCurrentlyDownloading -> Icons.Default.PlayArrow
                                    isCurrentlyPlaying -> Icons.Default.Stop
                                    else -> Icons.Default.PlayArrow
                                },
                                contentDescription = when {
                                    isCurrentlyDownloading -> "Téléchargement en cours"
                                    isCurrentlyPlaying -> "Arrêter la lecture"
                                    else -> "Lecture du message vocal"
                                },
                                tint = Color.White
                            )
                        }

                        // Progress indicator - enhanced height
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 8.dp) // Enhanced horizontal padding
                        ) {
                            when {
                                isCurrentlyDownloading -> {
                                    LinearProgressIndicator(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(6.dp) // Enhanced height
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = Color.White,
                                        trackColor = Color.White.copy(alpha = 0.3f)
                                    )
                                }

                                isCurrentlyPlaying && playbackProgress.duration > 0 -> {
                                    LinearProgressIndicator(
                                        progress = { playbackProgress.progress.coerceIn(0f, 1f) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(6.dp) // Enhanced height
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = Color.White,
                                        trackColor = Color.White.copy(alpha = 0.3f)
                                    )
                                }

                                else -> {
                                    LinearProgressIndicator(
                                        progress = { 0f },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(6.dp) // Enhanced height
                                            .clip(RoundedCornerShape(3.dp)),
                                        color = Color.White.copy(alpha = 0.5f),
                                        trackColor = Color.White.copy(alpha = 0.2f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
    }

    if (showStockOptionsDialog) {
        AlertDialog(
            onDismissRequest = { showStockOptionsDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Default.Receipt,
                    contentDescription = "Stock Options",
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            title = {
                Text(
                    text = "خيارات المخزون",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button_StockOptions_SubtractFromDepot(
                        onDismiss = { showStockOptionsDialog = false },
                        repositorysMainGetter = repositorysMainGetter,
                        repositorysMainSetter = repositorysMainSetter,
                        relative_M8BonVent = relative_M8BonVent,
                        context = context,
                        couleurs = aCentralFacade.focusedActiveValuesFacade.focusedValuesGetter.onVent_ListM10VentCouleur_FiltrePar_onVent_M8BonVent
                    )

                    Button_StockOptions_AddToStock(
                        onDismiss = { showStockOptionsDialog = false },
                        onNavigateToAddStock = { showAddToStockDialog = true },
                    )

                    Button_StockOptions_AddColorsToEchantillons(
                        onDismiss = { showStockOptionsDialog = false },
                        repositorysMainGetter = repositorysMainGetter,
                        relative_M8BonVent = relative_M8BonVent,
                        viewModel = viewModel,
                        context = context,
                    )

                    Button_StockOptions_ResetEchantillons(
                        repositorysMainGetter = repositorysMainGetter,
                        viewModel = viewModel,
                        context = context,
                    )
                }


            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showStockOptionsDialog = false }) {
                    Text("إلغاء", style = MaterialTheme.typography.bodyMedium)
                }
            }
        )
    }

    if (showAddToStockDialog) {
        AddToStockDialog(
            onDismiss = { showAddToStockDialog = false },
            onConfirm = { showAddToStockDialog = false },
            context = context,
            repositorysMainGetter = repositorysMainGetter,
            repositorysMainSetter = repositorysMainSetter,
            relative_M8BonVent = relative_M8BonVent
        )
    }

    if (showChangeDispoDialog) {
        ChangeDispoDialog(
            onDismiss = { showChangeDispoDialog = false },
            context = context,
            repositorysMainGetter = repositorysMainGetter,
            repositorysMainSetter = repositorysMainSetter,
            relative_M8BonVent = relative_M8BonVent
        )
    }

    if (showSaveDispoDialog) {
        SaveDispoForCamionDialog(
            onDismiss = { showSaveDispoDialog = false },
            onConfirm = { showSaveDispoDialog = false },
            context = context,
            repositorysMainGetter = repositorysMainGetter,
            repositorysMainSetter = repositorysMainSetter,
            relative_M8BonVent = relative_M8BonVent
        )
    }

    if (showCreateCartonBonDialog) {
        AlertDialog(
            onDismissRequest = { showCreateCartonBonDialog = false },
            title = { Text("فصل العمليات إلى بون جديد (Séparation Bon)") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("اختر نوع الفصل لإنشاء بون جديد ونقل العمليات إليه:")
                    Spacer(modifier = Modifier.height(4.dp))

                    fun separateBon(
                        isTargetVent: (M10OperationVentCouleur) -> Boolean,
                        label: String,
                        isCartonBon: Boolean = false,
                        resetPremierCheck: Boolean = false
                    ) {
                        val lastVentPeriodKeyId = repositorysMainGetter.repo14VentPeriode.datasValue
                            .maxByOrNull { it.creationTimestamp }?.keyID
                            ?: focusedValuesGetter.active_Central_Values.active_M14VentPeriode?.keyID
                            ?: relative_M8BonVent.parent_M14VentPeriod_KeyId

                        val clickedVentOperations = repositorysMainGetter.repo10OperationVentCouleur.datasValue.filter { vent ->
                            vent.parent_M8BonVent_KeyId == relative_M8BonVent.keyID && isTargetVent(vent)
                        }

                        if (clickedVentOperations.isEmpty()) {
                            Toast.makeText(context, "لا توجد عمليات لنقلها ($label)", Toast.LENGTH_SHORT).show()
                            showCreateCartonBonDialog = false
                            return
                        }

                        val newM8Bon = M8BonVent(
                            its_Cartons_Bon = isCartonBon,
                            parent_M14VentPeriod_KeyId = lastVentPeriodKeyId,
                            parent_M2Client_KeyID = relative_Client?.keyID ?: relative_M8BonVent.parent_M2Client_KeyID,
                            parent_M9AppCompt_KeyID = relative_M8BonVent.parent_M9AppCompt_KeyID,
                            etateActuellementEst = relative_M8BonVent.etateActuellementEst
                        )
                        repositorysMainSetter.addNew_M8BonVent(newM8Bon)

                        val currentTimestamp = System.currentTimeMillis()
                        clickedVentOperations.forEach { opVent ->
                            repositorysMainSetter.repo10OperationVentCouleur.addOrUpdateData(
                                opVent.copy(
                                    parent_M8BonVent_KeyId = newM8Bon.keyID,
                                    premier_Check_Donne = if (resetPremierCheck) false else opVent.premier_Check_Donne,
                                    last_update_premier_Check_Donne_TimeTamps = if (resetPremierCheck) currentTimestamp else opVent.last_update_premier_Check_Donne_TimeTamps,
                                    dernierTimeTampsSynchronisationAvecFireBase = currentTimestamp
                                )
                            )
                        }

                        Toast.makeText(
                            context,
                            "تم إنشاء بون $label بنجاح ونقل ${clickedVentOperations.size} عمليات",
                            Toast.LENGTH_SHORT
                        ).show()
                        showCreateCartonBonDialog = false
                    }

                    // 1. Cartons Séparateur
                    Button(
                        onClick = {
                            separateBon(
                                isTargetVent = { vent ->
                                    repositorysMainGetter.repo1ProduitInfos.datasValue.find { it.keyID == vent.parent_M1Produit_KeyId }?.its_Carton == true
                                },
                                label = "كارتون (Cartons)",
                                isCartonBon = true
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("1. كارتون (Cartons Séparateur)")
                    }

                    // 2. Chequed Séparateur
                    Button(
                        onClick = {
                            separateBon(
                                isTargetVent = { vent ->
                                    val couleur = repositorysMainGetter.repo03CouleurProduitInfos.datasValue.find { it.keyID == vent.parent_M3CouleurProduit_KeyID }
                                    vent.premier_Check_Donne || couleur?.cheked == true
                                },
                                label = "المفحوص (Checked)",
                                resetPremierCheck = true
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("2. مفحوص (Checked Séparateur)")
                    }

                    // 3. Echantillon Séparateur
                    Button(
                        onClick = {
                            separateBon(
                                isTargetVent = { vent ->
                                    val couleur = repositorysMainGetter.repo03CouleurProduitInfos.datasValue.find { it.keyID == vent.parent_M3CouleurProduit_KeyID }
                                    couleur?.affiche_que_c_don_le_panie == true
                                },
                                label = "عينات (Échantillons)"
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("3. عينات (Échantillons Séparateur)")
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showCreateCartonBonDialog = false }) {
                    Text("إلغاء / Annuler")
                }
            }
        )
    }

    if (showMoveToLastVentPeriodDialog) {
        val allVentPeriods = remember {
            repositorysMainGetter.repo14VentPeriode.datasValue
                .sortedByDescending { it.creationTimestamp }
        }
        var selectedVentPeriod by remember {
            mutableStateOf<M14VentPeriode?>(allVentPeriods.firstOrNull())
        }

        AlertDialog(
            onDismissRequest = { showMoveToLastVentPeriodDialog = false },
            title = { Text("نقل إلى فترة بيع / Move Bon to Sales Period") },
            text = {
                Column {
                    Text("اختر فترة البيع لنقل هذا البون وكل عملياته إليها:")
                    Spacer(modifier = Modifier.height(8.dp))

                    if (allVentPeriods.isEmpty()) {
                        Text("لا توجد فترات بيع متاحة")
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        ) {
                            items(allVentPeriods) { period ->
                                val isSelected = period.keyID == selectedVentPeriod?.keyID
                                val dateTime = datesHandler.getDateAndTimString(period.creationTimestamp)
                                val dateStr = "${dateTime.date} ${dateTime.time}"
                                val periodLabel = "فترة: ${period.get_DebugInfos()} ($dateStr)"

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable { selectedVentPeriod = period },
                                    color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { selectedVentPeriod = period }
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = periodLabel,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = selectedVentPeriod != null,
                    onClick = {
                        val targetPeriod = selectedVentPeriod ?: return@TextButton
                        val targetPeriodKeyId = targetPeriod.keyID
                        val targetPeriodDebugInfos = targetPeriod.get_DebugInfos()

                        // Update the M8BonVent itself to point at the selected vent period
                        val updatedBon = relative_M8BonVent.copy(
                            parent_M14VentPeriod_KeyId = targetPeriodKeyId,
                            parent_M14VentPeriod_DebugInfos = targetPeriodDebugInfos,
                            dernierTimeTampsSynchronisationAvecFireBase = System.currentTimeMillis()
                        )
                        repositorysMainSetter.update_M8BonVent(updatedBon)

                        if (focusedValuesGetter.activeOnVent_M8BonVent?.keyID == relative_M8BonVent.keyID) {
                            focusedValuesGetter.update_activeCentralValues(
                                focusedValuesGetter.active_Central_Values.copy(
                                    activeOnVent_M8BonVent = updatedBon
                                )
                            )
                        }

                        // Propagate the change to every operation attached to this bon
                        val bonOperations = repositorysMainGetter.repo10OperationVentCouleur.datasValue.filter {
                            it.parent_M8BonVent_KeyId == relative_M8BonVent.keyID
                        }

                        bonOperations.forEach { opVent ->
                            repositorysMainSetter.repo10OperationVentCouleur.addOrUpdateData(
                                opVent.copy(
                                    parent_M14VentPeriod_KeyId = targetPeriodKeyId,
                                    parent_M14VentPeriod_DebugInfos = targetPeriodDebugInfos,
                                    dernierTimeTampsSynchronisationAvecFireBase = System.currentTimeMillis()
                                )
                            )
                        }

                        Toast.makeText(
                            context,
                            "تم نقل البون و ${bonOperations.size} عمليات إلى فترة البيع المختارة",
                            Toast.LENGTH_SHORT
                        ).show()
                        showMoveToLastVentPeriodDialog = false
                    }
                ) {
                    Text("تأكيد / Confirmer")
                }
            },
            dismissButton = {
                TextButton(onClick = { showMoveToLastVentPeriodDialog = false }) {
                    Text("إلغاء / Annuler")
                }
            }
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Warning",
                    tint = Color.Red
                )
            },
            title = {
                Text(
                    text = "تأكيد الحذف",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "هل أنت متأكد من حذف هذه المعاملة؟",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "رقم المعاملة: ${relative_M8BonVent.keyID.takeLast(6)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (hasVoiceMessage) {
                        Text(
                            text = "تحتوي على رسالة صوتية",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "لا يمكن التراجع عن هذا الإجراء",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Red,
                        fontWeight = FontWeight.Medium
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.aCentralFacade.repositorysMainSetter.delete_M8BonVent(
                            relative_M8BonVent
                        )

                        viewModel.deleteListOperationVents(
                            relative_list_Vent
                        )


                        val audioKeyToDelete = if (hasVoiceMessage) {
                            relative_M17Message?.nomDeSonOriginaleFichie ?: ""
                        } else {
                            relative_M8BonVent.vocaleKeyID
                        }

                        viewModel.deleteVoiceRecordingFromStorage(audioKeyToDelete) { success ->
                            if (success) {
                                viewModel.getter.repo8BonVent.delete(relative_M8BonVent)
                                Toast.makeText(
                                    context,
                                    "تم حذف المعاملة بنجاح",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                Toast.makeText(
                                    context,
                                    "خطأ في حذف الرسالة الصوتية",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                        showDeleteDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text("حذف نهائي", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDeleteDialog = false }
                ) {
                    Text("إلغاء", style = MaterialTheme.typography.bodyMedium)
                }
            }
        )
    }

    // Credit Payment Dialog
    if (showCreditDialog) {
        CreditPaymentDialog(
            onDismiss = { showCreditDialog = false },
            onConfirm = { paymentAmount ->
                val updatedBonVent = targeted_M8Transaction_Pour_Credit?.copy(
                    sum_De_Credit_Fait = sumBonVents,
                    versement = paymentAmount,
                )

                if (updatedBonVent != null) {
                    repositorysMainSetter.update_M8BonVent(updatedBonVent)
                }

                Toast.makeText(
                    context,
                    "تم إضافة الدفع بنجاح: ${String.format("%.2f", paymentAmount)} دج",
                    Toast.LENGTH_SHORT
                ).show()

                showCreditDialog = false
            },
            sumBonVents = sumBonVents
        )
    }
}
