import controller.EventoServlet;
import jakarta.servlet.http.*;
import java.lang.reflect.*;
import java.util.*;
public class ErroresQA {
 public static void main(String[] args) throws Exception {
  var app=new Eventia_QA.Run(); var ed=new Eventia_QA.ED();
  for(var e:Map.of("eventoDAO",ed,"categoriaDAO",new Eventia_QA.CD(),"lugarDAO",new Eventia_QA.LD()).entrySet()){
   var f=EventoServlet.class.getDeclaredField(e.getKey()); f.setAccessible(true); f.set(app,e.getValue());
  }
  var guardar=EventoServlet.class.getDeclaredMethod("guardar",HttpServletRequest.class,HttpServletResponse.class,boolean.class);guardar.setAccessible(true);
  var validar=EventoServlet.class.getDeclaredMethod("validar",HttpServletRequest.class);validar.setAccessible(true);
  int checks=0;
  for(boolean editar:List.of(false,true))for(boolean marcado:List.of(false,true))for(String campo:List.of("nombre","descripcion","fecha","precio","imagen","categoriaId","lugarId")){
   var p=Eventia_QA.valid(editar?"actualizar":"crear");p.put(campo,campo.endsWith("Id")?"999":"x");if(marcado)p.put("destacado","true");
   Map<String,Object> attrs=new HashMap<>();int[] status={200};String[] view={null};
   var q=Eventia_QA.proxy(HttpServletRequest.class,(o,m,a)->switch(m.getName()){
    case "getParameter" -> p.get(a[0]);case "setAttribute" -> {attrs.put((String)a[0],a[1]);yield null;}
    case "getRequestDispatcher" -> Eventia_QA.proxy(jakarta.servlet.RequestDispatcher.class,(x,n,b)->{if(n.getName().equals("forward"))view[0]=(String)a[0];return null;});
    default -> Eventia_QA.empty(m.getReturnType());});
   var r=Eventia_QA.proxy(HttpServletResponse.class,(o,m,a)->{if(m.getName().equals("setStatus"))status[0]=(int)a[0];return Eventia_QA.empty(m.getReturnType());});
   guardar.invoke(app,q,r,editar);
   if(status[0]!=400||!"/WEB-INF/views/evento-formulario.jsp".equals(view[0])||ed.writes!=0)throw new AssertionError("respuesta/escritura");
   if(!((Map<?,?>)attrs.get("errores")).containsKey(campo)||!p.get(campo).equals(((Map<?,?>)attrs.get("valores")).get(campo)))throw new AssertionError("campo");
   if(!String.valueOf(marcado).equals(((Map<?,?>)attrs.get("valores")).get("destacado"))||!attrs.containsKey("categorias")||!attrs.containsKey("lugares")||!(editar?"actualizar":"crear").equals(attrs.get("modo")))throw new AssertionError("reconstruccion");
   checks++;
  }
  System.out.println("OK: "+checks+" casos de error en alta/edicion, checkbox marcado/desmarcado, valores y catalogos; cero escrituras. DAO simulados, sin Oracle.");
 }
}
