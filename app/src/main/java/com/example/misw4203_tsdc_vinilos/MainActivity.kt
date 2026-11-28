package com.example.misw4203_tsdc_vinilos

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.ComposeView
import com.example.misw4203_tsdc_vinilos.navigation.VinilosNavHost
import com.example.misw4203_tsdc_vinilos.ui.theme.MISW4203TSDCVinilosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // El tema es oscuro por diseño: se fuerzan íconos claros en las barras del sistema
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        val composeView = ComposeView(this).apply {
            setContent {
                MISW4203TSDCVinilosTheme {
                    VinilosNavHost()
                }
            }
        }
        setContentView(focusHolder(composeView))
    }

    /**
     * Antes de Android 9, cuando un campo de texto pierde el foco (por ejemplo, al cambiar de pantalla),
     * Android entrega el foco al primer elemento enfocable de la ventana. Sin este contenedor, ese elemento
     * es la vista de Compose, que a su vez enfoca el buscador de la pantalla nueva y abre el teclado.
     * El contenedor recibe ese foco antes que sus hijos; los campos siguen enfocándose al tocarlos.
     * No es relevante para accesibilidad, así que TalkBack no lo anuncia.
     */
    private fun focusHolder(content: View): View = FrameLayout(this).apply {
        isFocusableInTouchMode = true
        descendantFocusability = ViewGroup.FOCUS_BEFORE_DESCENDANTS
        importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        addView(content)
    }
}
