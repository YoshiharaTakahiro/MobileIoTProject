package ecccomp.exercise.mobileiotproject

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ecccomp.exercise.mobileiotproject.adapter.MenuAdapter
import ecccomp.exercise.mobileiotproject.model.MenuItem

class MainActivity : AppCompatActivity() {

    lateinit var menuRecyclerView: RecyclerView

    // メニューに対応するActivityを追加した場合は、第4引数にActivityクラスを指定すること
    val menuItems = arrayOf(
        MenuItem(R.drawable.permission, "第01章 権限管理", "現在地の気象情報を取得する",
            PermissionActivity::class.java),
        MenuItem(R.drawable.graph, "第02章 グラフ描画", "？？？", null),
        MenuItem(R.drawable.mqtt, "第03章 MQTT通信", "？？？", null),
        MenuItem(R.drawable.realtime, "第04章 リアルタイム描画", "？？？", null),
        MenuItem(R.drawable.notification, "第05章 ローカル通知", "？？？", null),
        MenuItem(R.drawable.fcm, "第06章 クラウド通知", "？？？", null),
        MenuItem(R.drawable.bluetooth, "第07章 Bluetooth通信", "？？？", null),
        MenuItem(R.drawable.nfc, "第08章 NFC", "？？？", null),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val menuAdapter = MenuAdapter(menuItems, onItemClick = { menuItem ->

            // タップされた課題が存在していれば画面遷移を行う
            menuItem.activityClass?.let {
                val nextIntent = Intent(this, it)
                startActivity(nextIntent)
            } ?: run {
                Toast.makeText(this, "この課題はまだ実装されていません", Toast.LENGTH_SHORT).show()
            }

        })

        menuRecyclerView = findViewById(R.id.menuRecyclerView)
        menuRecyclerView.layoutManager = LinearLayoutManager(this)
        menuRecyclerView.adapter = menuAdapter

    }
}