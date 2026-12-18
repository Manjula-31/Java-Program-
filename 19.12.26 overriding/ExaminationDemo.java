
class Examination {
    double calculateResult() {
        return 0;
    }

    static void examType() {
        System.out.println("General Examination");
    }
}

class TheoryExamination extends Examination {
    double written, internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    @Override
    double calculateResult() {
        return written * 0.80 + internal * 0.20;
    }

    static void examType() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {
    double practical, viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

    @Override
    double calculateResult() {
        return practical * 0.60 + viva * 0.40;
    }
}

class ProjectExamination extends Examination {
    double project, presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    @Override
    double calculateResult() {
        return project * 0.70 + presentation * 0.30;
    }
}

public class ExaminationDemo {
    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(80, 90),
            new PracticalExamination(90, 80),
            new ProjectExamination(85, 95)
        };

        for (Examination e : exams) {
            System.out.println("Result: " + e.calculateResult());
        }

        // Demonstrating static method hiding
        Examination e = new TheoryExamination(80, 90);

        e.examType();
        TheoryExamination.examType();
    }
}
