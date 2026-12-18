
class ExaminationQ3 {
    double calculateResult() {
        return 0;
    }
}

class TheoryExaminationQ3 extends ExaminationQ3 {
    double written, internal;

    TheoryExaminationQ3(double w, double i) {
        written = w;
        internal = i;
    }

    @Override
    double calculateResult() {
        return written * 0.80 + internal * 0.20;
    }
}

class PracticalExaminationQ3 extends ExaminationQ3 {
    double practical, viva;

    PracticalExaminationQ3(double p, double v) {
        practical = p;
        viva = v;
    }

    @Override
    double calculateResult() {
        return practical * 0.60 + viva * 0.40;
    }
}

class ProjectExaminationQ3 extends ExaminationQ3 {
    double project, presentation;

    ProjectExaminationQ3(double p, double pr) {
        project = p;
        presentation = pr;
    }

    @Override
    double calculateResult() {
        return project * 0.70 + presentation * 0.30;
    }
}

public class ExaminationResultQ3 {
    public static void main(String[] args) {

        ExaminationQ3[] exams = {
            new TheoryExaminationQ3(90, 80),
            new PracticalExaminationQ3(85, 90),
            new ProjectExaminationQ3(95, 80)
        };

        for (ExaminationQ3 e : exams) {
            System.out.println("Result: "
                               + e.calculateResult());
        }
    }
}
