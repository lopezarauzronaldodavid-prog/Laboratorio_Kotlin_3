import java.util.Scanner
class MainActivity : AppCompatActivity() {
companion object{
  const val moneda = "EUR"
}
var saldo : Float = 300.54f
var sueldo: Float = 764.82f
var entero: Int = 62
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)
    
    val fecha = "05/06/1990"
    var nombre = "Ronaldo"
    var vip: Boolean = false
    var inicial: char = '3'
    
    var saludo = "Hola " + nombre
    
    if (vip == true) saludo += "Tequeremos muchos" else saludo += "quieres ser vip? paga la cuenta"
    
    println(saludo)
  }
}