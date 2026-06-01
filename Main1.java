public class Main1 {
    public static void main(String[] args) {
        UserValidator validator = new UserValidator();

        // Описуємо правила через лямбди, як вимагає завдання
        validator.addRule(form -> form.email().contains("@"));
        validator.addRule(form -> form.password().length() >= 8);
        validator.addRule(form -> form.age() >= 18);

        // Перевіряємо валідну форму
        UserForm validForm = new UserForm("anna@example.com", "bezpieczne123", 20);
        System.out.println("Czy formularz Anny jest poprawny? -> " + validator.isValid(validForm));

        // Перевіряємо невалідну форму
        UserForm invalidForm = new UserForm("brak-atki.com", "123", 16);
        System.out.println("Czy drugi formularz jest poprawny? -> " + validator.isValid(invalidForm));
    }
}
