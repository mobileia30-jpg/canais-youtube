package br.canaisyoutube.tv

import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

private const val CIANO = 0xFF00E5FF.toInt()
private const val FUNDO_TOPO = 0xFF0A1428.toInt()
private const val FUNDO_BASE = 0xFF020409.toInt()
private const val CARTAO = 0xFF0D1B33.toInt()

data class Canal(val nome: String, val id: String)
data class Grupo(val nome: String, val canais: List<Canal>, val fundo: String? = null)

class MainActivity : AppCompatActivity() {

    private val grupos = listOf(
        Grupo("Lançamentos de Streams", listOf(Canal("Netflix Brasil", "UCc1l5mTmAv2GC_PXrBpqyKQ"), Canal("Invasão - Dimas ", "UC4faEZ010FKfB4HMAgD2Hzw"), Canal("Megaflix", "UCOKtMAd1c-Kl0ycEqbm9_Dg"), Canal("Noite de Filmes", "UCQDVoD6MryrEDIJoRndD25Q"), Canal("NetMovies Ação", "UCSkBHTQr29FdMU8klx-yFCg")), "bg_lancamentos"),
        Grupo("Novelinhas de Frutas", listOf(Canal("Fruti Novelas ", "UCLUppi-GkXhYbDYlp-hlquw"), Canal("Novelinha das frutas", "UCV1Td6Q3zpa9bs0HSwsRC8A"), Canal("Fruta Drama", "UClvGHurN2ZlF-nsH_ZBXpuw"), Canal("Serie de Frutas", "UC4x54GkPxtyplzYmSCTUs2A"), Canal("novela de frutas ", "UCD2maU4tA8-oAGIbBirMkJw")), "bg_novelinhas"),
        Grupo(
            "Tecnologia", listOf(
                Canal("Canaltech", "UC_bXJnsgwOqEPA_-6N6faKw"),
                Canal("Manual do Usuário", "UCRpxHLcLEzLxRcI7YsWvVuw"),
                Canal("TecMundo", "UCdmGjywrxeOPfC7vDllmSgQ"),
                Canal("Diolinux", "UCEf5U1dB5a2e2S-XUlnhxSA"),
                Canal("Akita", "UCib793mnUOhWymCh2VJKplQ")
            ), "bg_tecnologia"
        )
    )

    private var grupoAberto: Grupo? = null
    private var ultimoGrupoIdx = 0
    private lateinit var raiz: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        raiz = FrameLayout(this).apply {
            background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM, intArrayOf(FUNDO_TOPO, FUNDO_BASE)
            )
        }
        setContentView(raiz)
        mostrarGrupos()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun tela(titulo: String, subtitulo: String, cartoes: List<View>): View {
        val col = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(56), dp(40), dp(56), dp(24))
        }
        col.addView(TextView(this).apply {
            text = titulo
            setTextColor(CIANO)
            textSize = 34f
            typeface = Typeface.DEFAULT_BOLD
            setShadowLayer(18f, 0f, 0f, CIANO)
        })
        col.addView(TextView(this).apply {
            text = subtitulo
            setTextColor(0xFF8AA4C8.toInt())
            textSize = 16f
            setPadding(0, dp(4), 0, dp(24))
        })
        val linha = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            clipChildren = false
            clipToPadding = false
            setPadding(dp(16), dp(24), dp(16), dp(24))
        }
        cartoes.forEach { linha.addView(it) }
        val scroll = android.widget.HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
            clipChildren = false
            clipToPadding = false
            addView(linha)
        }
        col.addView(scroll, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        col.clipChildren = false
        return col
    }

    private fun fundoCartao(focado: Boolean, imagem: Int = 0): LayerDrawable {
        val raio = dp(18).toFloat()
        val halo = GradientDrawable().apply {
            cornerRadius = raio + dp(8)
            setColor(if (focado) 0x4400E5FF else Color.TRANSPARENT)
        }
        val base: android.graphics.drawable.Drawable = if (imagem != 0) resources.getDrawable(imagem, theme) else GradientDrawable().apply {
            cornerRadius = raio
            setColor(CARTAO)
        }
        val borda = GradientDrawable().apply {
            cornerRadius = raio
            setColor(Color.TRANSPARENT)
            setStroke(if (focado) dp(3) else dp(1), if (focado) CIANO else 0xFF1E3358.toInt())
        }
        val sombra = GradientDrawable().apply { cornerRadius = raio; setColor(if (imagem != 0) 0xB3000000.toInt() else Color.TRANSPARENT) }
        return LayerDrawable(arrayOf(halo, base, sombra, borda)).apply {
            setLayerInset(1, dp(8), dp(8), dp(8), dp(8))
            setLayerInset(2, dp(8), dp(8), dp(8), dp(8))
            setLayerInset(3, dp(8), dp(8), dp(8), dp(8))
        }
    }

    private fun imagemCanal(c: Canal): String = "ch_" + c.id.lowercase().replace('-', 'x')

    private fun idImagem(nome: String?): Int = if (nome == null) 0 else resources.getIdentifier(nome, "drawable", packageName)
    private fun cartao(titulo: String, detalhe: String, larg: Int, alt: Int, imagem: Int = 0, acao: () -> Unit): TextView =
        TextView(this).apply {
            text = if (detalhe.isEmpty()) titulo else "$titulo\n$detalhe"
            setTextColor(Color.WHITE)
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            background = fundoCartao(false, imagem)
            isFocusable = true
            isFocusableInTouchMode = true
            isClickable = true
            layoutParams = LinearLayout.LayoutParams(dp(larg) + dp(16), dp(alt) + dp(16)).apply {
                setMargins(dp(8), 0, dp(8), 0)
            }
            setOnClickListener { acao() }
            setOnFocusChangeListener { v, tem ->
                v.background = fundoCartao(tem, imagem)
                (v as TextView).setTextColor(if (tem) CIANO else Color.WHITE)
                v.animate().scaleX(if (tem) 1.08f else 1f).scaleY(if (tem) 1.08f else 1f)
                    .setDuration(150).start()
                if (tem) v.elevation = dp(12).toFloat() else v.elevation = 0f
            }
        }

    private fun mostrarGrupos() {
        grupoAberto = null
        raiz.removeAllViews()
        val cards = grupos.mapIndexed { i, g ->
            cartao(g.nome, "${g.canais.size} canais", 220, 160, idImagem(g.fundo)) { ultimoGrupoIdx = i; mostrarCanais(g) }
        }
        raiz.addView(tela("CANAIS YOUTUBE", "Escolha um grupo", cards))
        cards.getOrNull(ultimoGrupoIdx)?.requestFocus()
    }

    private fun mostrarCanais(g: Grupo) {
        grupoAberto = g
        raiz.removeAllViews()
        val cards = g.canais.map { c ->
            cartao(c.nome, "", 128, 110, idImagem(imagemCanal(c))) { abrirCanal(c) }
        }
        raiz.addView(tela(g.nome.uppercase(), "OK abre o canal · Voltar retorna", cards))
        cards.firstOrNull()?.requestFocus()
    }

    private fun abrirCanal(c: Canal) {
        val url = Uri.parse("https://www.youtube.com/channel/${c.id}")
        val caminho = "channel/${c.id}"
        val direto = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube://www.youtube.com/$caminho"))
            .setPackage("com.google.android.youtube.tv")
        try {
            startActivity(direto)
        } catch (e: ActivityNotFoundException) {
            try {
                startActivity(Intent(Intent.ACTION_VIEW, url))
            } catch (e2: ActivityNotFoundException) {
                Toast.makeText(this, "Nenhum app para abrir o link", Toast.LENGTH_LONG).show()
            }
        }
    }
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (grupoAberto != null) mostrarGrupos() else super.onBackPressed()
    }
}
