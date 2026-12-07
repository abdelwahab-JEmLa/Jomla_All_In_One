package V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Views

import Application4.App.Main.A.Navigation.Component.FragmentNavigationHandler_NewProto
import EntreApps.Shared.Models.Relative_Vents.Models.M2Client
import EntreApps.Shared.Models.Relative_Vents.Models.M8BonVent
import V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Windows.A_MarkerStatusDialog.Windows.Bottons.View.get_Found_Or_Default_M8BonVent
import V.DiviseParSections.App.Shared.Repository.A.Base.ACentralFacade
import Z_CodePartageEntreApps.Modules.FragmentNavigationHandler
import android.content.Context
import android.widget.Toast

/**
 * Focalise un [M8BonVent] actif dans [ACentralFacade] puis navigue vers l'écran approprié
 * via [navigation_smart_by_type].
 *
 * Comportement selon [ne_cree_pas_new_bon_et_affiche_toast_no_bon_pour_cette_period] :
 * - `true` (par défaut) : si aucun bon existant n'est trouvé, ne crée **pas** de nouveau bon
 *   et affiche un Toast indiquant qu'il n'y a aucun bon pour cette période.
 * - `false` : si aucun bon existant n'est trouvé (et [m2Client] est fourni), recherche ou crée
 *   un bon par défaut via [get_Found_Or_Default_M8BonVent], le persiste, le focalise et navigue.
 */
fun focus_ActiveBon_And_Navigate(
    context: Context,
    aCentralFacade: ACentralFacade,
    fragmentNavigationHandler: FragmentNavigationHandler,
    fragmentNavigationHandler_NewProto: FragmentNavigationHandler_NewProto? = null,
    existingBon: M8BonVent? = null,
    m2Client: M2Client? = null,
    ne_cree_pas_new_bon_et_affiche_toast_no_bon_pour_cette_period: Boolean = true,
) {
    // 1. Utiliser le bon existant s'il est fourni ; sinon, décider selon le flag de création.
    val bonToOpen: M8BonVent? = existingBon ?: if (ne_cree_pas_new_bon_et_affiche_toast_no_bon_pour_cette_period) {
        // Mode strict : ne pas créer de nouveau bon si aucun n'existe pour cette période.
        null
    } else {
        // Mode création : tenter de récupérer ou créer un bon pour le client donné.
        m2Client?.let { client ->
            val foundOrDefault = get_Found_Or_Default_M8BonVent(
                aCentralFacade = aCentralFacade,
                relative_M2Client = client,
                etateActuellementEst = M8BonVent.EtateActuellementEst.ON_MODE_COMMEND_ACTUELLEMENT,
            )
            foundOrDefault?.let { f ->
                if (f.found != null) {
                    aCentralFacade.repositorysMainSetter.update_M8BonVent(f.found)
                } else {
                    aCentralFacade.repositorysMainSetter.addNew_M8BonVent(f.default_If_No_Found)
                }
                f.found ?: f.default_If_No_Found
            }
        }
    }

    // 2. Si un bon est disponible, le focaliser puis déclencher la navigation intelligente.
    if (bonToOpen != null) {
        aCentralFacade.focusedActiveValuesFacade
            .focusedValuesSetter
            .setIN_M9CurrentApp_onVentM8BonVentKey(bonToOpen)

        navigation_smart_by_type(
            fragmentNavigationHandler = fragmentNavigationHandler,
            fragmentNavigationHandler_NewProto = fragmentNavigationHandler_NewProto,
        )
    } else {
        // 3. Aucun bon trouvé (et création désactivée ou impossible) : prévenir l'utilisateur.
        val message = if (ne_cree_pas_new_bon_et_affiche_toast_no_bon_pour_cette_period) {
            "Aucun bon pour cette période"
        } else {
            "Aucune commande en cours"
        }
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
}
