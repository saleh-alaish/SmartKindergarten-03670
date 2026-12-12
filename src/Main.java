public class Main {
    public static void main(String[] args) {
        // إنشاء كائنات الأدوار الخمسة التي ترث من Person وتمرير بياناتها الأساسية
        Administrator admin = new Administrator("ADM-01", "Omar Hassan", "0910000001", "Super Admin");
        Accountant accountant = new Accountant("ACC-01", "Sara Ali", "0910000002", "Main Finance");
        Director director = new Director("DIR-01", "Khaled Mansour", "0910000003", "Director Office");
        Teacher teacher = new Teacher("TCH-01", "Mona Salem", "0910000004", "Kindergarten Education");
        Parent parent = new Parent("PAR-01", "Youssef Saleh", "0910000005");

// إنشاء أطفال مرتبطين بولي الأمر، وطفل ثالث بدون ولي أمر (null) لاختبار الحالة الافتراضية
        Child child1 = new Child("CHD-01", "Adam Youssef", 4, parent);
        Child child2 = new Child("CHD-02", "Lina Youssef", 5, parent);
        Child orphanChild = new Child("CHD-03", "Sami Tariq", 4, null);

// إنشاء فصل دراسي بسعة 2 فقط لاختبار حد السعة الاستيعابية وربطه بالمدرسة
        Classroom roomA = new Classroom("CLS-01", "Sunflowers", 2, teacher);



        // وراثة: تمرير Teacher و Parent كـ Person لإنشاء الحسابات
        admin.createUserAccount(teacher);
        admin.createUserAccount(parent);

// ربط وتحقق: إسناد مدرس وإدارة فصل
        director.assignTeacher(teacher, roomA);
        director.manageClassroom(roomA, "Open Morning Session");

// سلوك الدور: إعلان وتقرير إداري
        director.sendAnnouncement("All Staff & Parents", "Semester starts on Sunday.");
        director.generateManagementReport("Monthly Operations");


        // تسجيل طفلين ضمن سعة الفصل
        boolean added1 = roomA.addChild(child1);
        boolean added2 = roomA.addChild(child2);

// رفض طفل ثالث بعد امتلاء السعة
        boolean added3 = roomA.addChild(orphanChild);

// رفض قيمة null
        boolean addedNull = roomA.addChild(null);

// طباعة النتائج وبيانات الفصل
        System.out.println("Added child1: " + added1);
        System.out.println("Added child2: " + added2);
        System.out.println("Added orphanChild: " + added3);
        System.out.println("Added null: " + addedNull);
        System.out.println(roomA);


        // تسجيل حضور وغياب الأطفال
        teacher.recordAttendance(child1, "Present");
        teacher.recordAttendance(child2, "Absent");

// عرض حضور طفل محدد
        teacher.viewChildAttendance(child1);

// إدارة نشاط يومي داخل الفصل
        teacher.manageDailyActivities(roomA, "Drawing session");

// إنشاء تقرير تقدم لطفل
        teacher.createChildProgressReport(child1, "Good participation today");

        // استلام إشعار جديد لولي الأمر ثم طباعة آخر إشعار محفوظ
        parent.receiveNotification("Morning session starts at 8:00 AM.");
        System.out.println("Last notification: " + parent.getLastNotification());

// إرسال طلب تسجيل للطفل في الفصل ثم عرض حالة حضوره الحالية
        parent.enrollChild(child1, roomA);
        parent.viewChildAttendance(child1);

// تنفيذ إجراء متعلق بالرسوم الدراسية ثم تسجيل دفعة مالية وإصدار فاتورة
        parent.manageTuitionFees(child1, "Review monthly tuition");
        parent.recordPaymentAndGenerateInvoice(child1, 250.0);

// طباعة بيانات ولي الأمر المنسقة عبر دالة toString
        System.out.println(parent);





// تحديد رسوم دراسية للطفل بمبلغ موجب
        accountant.assignTuitionFee(child1, 600.0);

// تسجيل دفعة مالية للطفل وإصدار فاتورة
        accountant.recordPayment(child1, 250.0);

// طباعة التقرير المالي وبيانات المحاسب المنسقة
        accountant.printFinancialReport();
        System.out.println(accountant);

        // تجربة تمرير طفل بقيمة null لتحديد الرسوم
        accountant.assignTuitionFee(null, 600.0);

// تجربة تمرير طفل بقيمة null لتسجيل دفعة مالية
        accountant.recordPayment(null, 250.0);

        // تعدد الأشكال: مصفوفة من النوع Person، وكل كائن يرد بدوره الخاص
        Person[] users = {admin, accountant, director, teacher, parent};
        for (Person user : users) {
            System.out.println(user.getFullName() + " -> " + user.getRole());
        }

        // الواجهة: كائنات غير مرتبطة ببعض تنفذ نفس العقد Reportable
        Reportable[] reportSources = {director, accountant, roomA};
        for (Reportable source : reportSources) {
            System.out.println(source.generateReport());
        }
    }
}
