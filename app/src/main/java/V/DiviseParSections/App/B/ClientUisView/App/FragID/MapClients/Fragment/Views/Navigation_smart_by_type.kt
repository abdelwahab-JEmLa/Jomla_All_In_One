package V.DiviseParSections.App.B.ClientUisView.App.FragID.MapClients.Fragment.Views

import Application4.App.Main.A.Navigation.Component.FragmentNavigationHandler_NewProto
import Application4.App.Main.A.Navigation.Component.Screen_NewProtoPattern
import EntreApps.Shared.Models.AppType
import EntreApps.Shared.Models.M00CentralParametresOfAllApps
import V.DiviseParSections.App._0.Navigation.Screen
import Z_CodePartageEntreApps.Modules.FragmentNavigationHandler

const val its_vendeur_app = false

fun navigation_smart_by_type(
    fragmentNavigationHandler: FragmentNavigationHandler,
    fragmentNavigationHandler_NewProto: FragmentNavigationHandler_NewProto? = null,
) {
    if ((its_vendeur_app || M00CentralParametresOfAllApps.get_Default().its_AppType != AppType.AllInOne)
        && fragmentNavigationHandler_NewProto != null
    ) {
        fragmentNavigationHandler_NewProto.navigateTo(
            Screen_NewProtoPattern.Compact_Presentoire_App_Produits_FragID4
        )
    } else {
        fragmentNavigationHandler.navigateTo(Screen.Fragment_Compact_Presentoir_Echantilliants)
    }
}
