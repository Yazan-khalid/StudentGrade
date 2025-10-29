package studentgrade;

// 1. تغيير الـ IMPORTS:
// تم حذف 'import junit.framework.TestCase;'
// تم إضافة الـ imports الخاصة بـ JUnit 4 (Annotations و Assertions)
import org.junit.Test;
import static org.junit.Assert.assertEquals;

/*
 * =======================================================================
 * ملف الشرح والتغيير (SWE 441 - Assignment 1)
 * =======================================================================
 *
 * 1. ما هي الفروقات الأساسية (JUnit 3.8.1 vs JUnit 4)؟
 * ---------------------------------------------------------
 * أ. الوراثة (Inheritance):
 * - JUnit 3: كان الكلاس "يجب" أن يرث (extends TestCase).
 * - JUnit 4: الكلاس أصبح POJO (كلاس جافا عادي) لا يحتاج أن يرث أي شيء.
 *
 * ب. تعريف الاختبار (Test Identification):
 * - JUnit 3: كان "يجب" أن يبدأ اسم الميثود بكلمة 'test' (مثل testGetGrade95).
 * - JUnit 4: نستخدم 'Annotation' وهو (@Test) فوق أي ميثود، بغض النظر عن اسمها.
 *
 * ج. الـ Constructor:
 * - JUnit 3: كان يتطلب وجود Constructor خاص (يأخذ String testName) ويرسله للـ super.
 * - JUnit 4: لا يحتاج لأي constructor.
 *
 * د. التأكيدات (Assertions):
 * - JUnit 3: ميثود مثل 'assertEquals' كانت موروثة من 'TestCase'.
 * - JUnit 4: نحتاج لعمل 'static import' لها (مثل 'import static org.junit.Assert.assertEquals').
 *
 *
 * 2. ما هو نوع هذه الصيانة؟ (What kind of maintenance is this?)
 * ---------------------------------------------------------
 * الإجابة: Perfective Maintenance (صيانة تحسينية)
 *
 * السبب (Why?):
 * نحن لا نقوم بإصلاح خطأ أو "Bug" (ليست Corrective).
 * نحن نقوم بـ "تحسين" جودة الكود الداخلية وتحديثه (Modernization) عن طريق استبدال
 * مكتبة قديمة (JUnit 3) بمكتبة أحدث (JUnit 4). هذا يجعل الكود أسهل في القراءة
 * والفهم والصيانة مستقبلاً (Improves Maintainability).
 *
 * =======================================================================
 */

// 2. تغيير تعريف الكلاس:
// تم حذف 'extends TestCase' من هنا
public class StudentGradeTest {

    // 3. تغيير الـ Constructor:
    // تم حذف الـ constructor بالكامل لأنه غير مطلوب في JUnit 4
    // (public StudentGradeTest(String testName) { super(testName); })

    // 4. تغيير تعريف الاختبار:
    // تم إضافة الـ Annotation (@Test) بدلاً من الاعتماد على اسم الميثود
    @Test
    public void testGetGrade95() {
        System.out.println("getGrade 95");
        int mark = 95;
        String expResult = "A";
        String result = StudentGrade.getGrade(mark);
        // 'assertEquals' الآن تعمل عن طريق الـ static import
        assertEquals(expResult, result);
    }

    @Test // <-- إضافة Annotation
    public void testGetGrade85() {
        System.out.println("getGrade 85");
        int mark = 85;
        String expResult = "B";
        String result = StudentGrade.getGrade(mark);
        assertEquals(expResult, result);
    }

    @Test // <-- إضافة Annotation
    public void testGetGrade75() {
        // (ملحوظة: تم تصحيح الـ print هنا من 85 إلى 75)
        System.out.println("getGrade 75");
        int mark = 75;
        String expResult = "F";
        String result = StudentGrade.getGrade(mark);
        assertEquals(expResult, result);
    }
}