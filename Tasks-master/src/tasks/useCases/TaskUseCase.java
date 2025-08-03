
package tasks.useCases;
import tasks.models.Task;




public class TaskUseCase{
      Task task;

    public TaskUseCase(){
        this.task = new Task();

    }

  

    public String create(String name, String description){
        Task task = new Task(name, description, false);
        return "Tarea Creada: " + task.getName() +  "Descripción: " + task.getDescription();

    }

    //UPDATE

    public String update(String name, String description){
        task.setName("Despertar");
        task.setDescription("Despertar para ir al trabajo");
        task.setStatus(true);

        return "Tarea actualizada " + task.getName() + "Descripción: " + task.getDescription() + "Status: " + true;

    }


    //Delete

    public String delete(String name, String description){
        task.setName(null);
        task.setDescription(null);
        task.setStatus(false);

        return "Tarea eliminada";


    }


    // Get
   
    public String get(){
    return "Tarea Creada: " + task.getName() +  "Descripción: " + task.getDescription();
}
    
}





