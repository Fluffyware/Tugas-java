package exercise;

public class Main {

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   Java Logic & Structure - QA Bootcamp    ");
        System.out.println("============================================");
        System.out.println();

        // ===== IF ELSE EXERCISE =====
        System.out.println("########################################");
        System.out.println("#        IF ELSE EXERCISE              #");
        System.out.println("########################################");
        System.out.println();
        IfElseExercise.cekNilai(85);
        IfElseExercise.cekNilai(60);
        IfElseExercise.cekUmur(10);
        IfElseExercise.cekUmur(14);
        IfElseExercise.cekUmur(17);
        IfElseExercise.cekUmur(25);
        IfElseExercise.cekUmur(65);

        // ===== SWITCH CASE EXERCISE =====
        System.out.println("########################################");
        System.out.println("#       SWITCH CASE EXERCISE           #");
        System.out.println("########################################");
        System.out.println();
        SwitchCaseExercise.cekHari(1);
        SwitchCaseExercise.cekHari(5);
        SwitchCaseExercise.cekHari(7);
        SwitchCaseExercise.cekHari(9);
        SwitchCaseExercise.cekStatusHttp(200);
        SwitchCaseExercise.cekStatusHttp(404);
        SwitchCaseExercise.cekStatusHttp(500);
        SwitchCaseExercise.cekStatusHttp(999);

        // ===== LOOPING EXERCISE =====
        System.out.println("########################################");
        System.out.println("#        LOOPING EXERCISE              #");
        System.out.println("########################################");
        System.out.println();
        LoopingExercise.forLoopAngka();
        LoopingExercise.forLoopGenap();
        LoopingExercise.whileLoopCountdown();
        LoopingExercise.whileLoopAkumulasi();

        System.out.println("============================================");
        System.out.println("              Selesai!                      ");
        System.out.println("============================================");
    }
}
