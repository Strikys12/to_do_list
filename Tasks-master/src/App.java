
import tasks.useCases.TaskUseCase;


public class App {
    public static void main(String[] args) throws Exception {
        TaskUseCase useCase = new TaskUseCase();
        useCase.create("Despertar", "Dormir para descansar");

        System.out.println(useCase);
    }
}
