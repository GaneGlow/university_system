public class UniversitySystemApp {
    public static void main(String[] args) {
        System.out.println("=== Запуск информационной системы университета (НПС) ===");

        Faculty itFaculty = new Faculty("FIT", "Факультет информационных технологий", "Смирнов А.В.");
        Department csDept = new Department("CS-01", "Кафедра компьютерных наук", "Иванова Е.П.");
        itFaculty.registerDepartment(csDept);

        Lecturer lecturer = new Lecturer("ST-101", "Петров И.С.", "к.т.н.", "доцент", 240, true);
        Researcher researcher = new Researcher("ST-102", "Соколова М.Д.", "д.т.н.", "ИИ и анализ данных", 14, 2);

        csDept.addStaffMember(lecturer);
        csDept.addStaffMember(researcher);

        Course oopCourse = new Course("CS-204", "Объектно-ориентированное проектирование", 5);
        lecturer.assignCourse(oopCourse);
        lecturer.recalculateLoad(30);
        oopCourse.getSyllabusStatus();

        Publication paper = new Publication("10.1000/xyz123", "Моделирование распределенных систем", 2026);
        researcher.submitPublication(paper);
        researcher.registerGrant("Грант РФ-2026");
        paper.verifyPublication();

        PerformanceEvaluation eval = new PerformanceEvaluation("EV-2026-01", "2025/2026", 0.0);
        eval.calculateScore(3, 2);
        eval.approveEvaluation(true);

        System.out.println("=== Работа системы завершена ===");
    }
}