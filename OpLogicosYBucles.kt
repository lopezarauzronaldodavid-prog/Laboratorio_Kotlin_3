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
    //   0123456789
    var nombre = "Ronaldo"
    var vip: Boolean = false
    var inicial: char = '3'
    
    var saludo = "Hola " + nombre
    
    if (vip == true) saludo += "Tequeremos muchos" else saludo += "quieres ser vip? paga la cuenta"
    
    var mes = fecha.subSequence(3, 5).toString().toInt
    when(mes){
      1, 2, 3 -> print ("\n En invierno no hay ofertas de inversion")
      4, 5, 6 -> print ("\n En primavera hay ofertas de invesiones con el 1.5% de interes")
      7, 8, 9 -> print ("\n en verano hay ofertas de inversiones con el 2.5% de interes")
      10, 11, 12 -> ("\n En otoño hay ofertas de inversiones con el 3.5% de interes")
      else -> print ("\n la fecha es erronea")
    }
    
    println(saludo)
    
    var a: Boolean = true
    var b: Boolean = true
    var c: Boolean = false
    var d: Boolean = false
    
    a && b
    a || b 
    
    a && c 
    a && c 
    
    !d 
    
    var pin = 1234 
    var intentos = 0 
    
    var clave_ingresada: Int = 1230
    
    do{
      println("ingrese el PIN: ")
      println("Clave ingresada: ${clave_ingresada++}")
      intentos ++
      
    }while(intentos < 3 && clave_ingresada != pin)
    if (intentos == 3)println("Tarjeta Bloquada")
  }
}