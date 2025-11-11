public class Main2{
     public static void main(String[]args){
        Iguana iguanita = new Iguana("valentina", 2, 4,"escamas dorsales","verde");
        iguanita.camuflarse();
        iguanita.tomarSol();

        Leon leonsito = new Leon("rey leon", 5, 4,"piel con pelo corto y grueso", true);
        leonsito.rugir();
        leonsito.cazar();

        Cocodrilo cocodrilito = new Cocodrilo("rocky", 3, 4, "corneas y duras", 16);
        cocodrilito.atacar();
        cocodrilito.sumergirse();

        Elefante elefantico = new Elefante("coco", 5, 7, "rugosa y casi sin pelo");
        elefantico.usarTrompa();
        elefantico.empujarTroncos();

        UsuarioZoologico usua = new UsuarioZoologico("alex", 28, "usuario123");
        usua.iniciarSesion();

        AdministradorZoologico admin = new AdministradorZoologico("Alicia",1,"1234","Todoslosdias");
        admin.agregarAnimal(elefantico);
        admin.verListaAnimales();

        Cuidador cuida = new Cuidador("max", 3, "6789","8 horas");
        cuida.alimentarAnimal(leonsito);
     }
}