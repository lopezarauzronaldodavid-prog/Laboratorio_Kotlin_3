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
    
    mostrar_saldo()
    
    var dia = fecha.subSequence(0, 2).toString().toInt()
    if (dia == 1) ingresar_sueldo()
    
    var mes = fecha.subSequence(3, 5).toString().toInt()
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
    
    var clave_ingresada: Int = 1234
    
    do{
      println("ingrese el PIN: ")
      println("Clave ingresada: ${clave_ingresada++}")
      intentos ++
      
    }while(intentos < 3 && clave_ingresada != pin)
    if (intentos == 3)println("Tarjeta Bloquada")
    
    mostrar_saldo()
    ingresar_dinero(cantidad 50.5f)
    retirar_dinero(cantidad 40f)
    retirar_dinero(cantidad 50f)
    retirar_dinero(cantidad 2000f)
    
  }
  
  fun mostrar_saldo(){
      println("Tienes $saldo $moneda")
    }
    
  fun ingresar_sueldo(){
      println("Se ha ingresado tu sueldo de $sueldo $moneda")
      mostrar_saldo()
    }
    
  fun ingresar_dinero(cantidad : Float){
    saldo += cantidad
    println("Se ha ingresado $cantidad $moneda")
    mostrar_saldo()
  }
  
  fun retirar_dinero(cantidad : Float){
  if (verificarCantidad(cantidad)){
    saldo -= cantidad
    println("Se ha hecho una retirada $cantidad $moneda")
    mostrar_saldo()
  }
  else print("Cantidad superior al saldo. Imposible realizar la operación")
  }
  
  fun verificarCantidad(cantidad_a_retirar : Float): Boolean{
  if(cantidad_a_retirar > saldo) return false else return true
  }
}