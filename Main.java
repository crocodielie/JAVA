//26.1
class OuterClass1 {
    private class PrivateInner {
        void display() {
            System.out.println("PrivateInner");
        }
    }

    protected class ProtectedInner {
        void display() {
            System.out.println("ProtectedInner");
        }
    }

    public class PublicInner {
        void display() {
            System.out.println("PublicInner");
        }
    }

    void test() {
        PrivateInner pi = new PrivateInner(); // доступен только внутри OuterClass1
        pi.display();
    }
}

// В другом классе:
// new OuterClass1().new PrivateInner() - НЕВОЗМОЖНО (private)
// new OuterClass1().new ProtectedInner() - доступен в том же пакете или наследниках
// new OuterClass1().new PublicInner() - доступен везде

//26.2
class OuterClass2 {
    private String privateField = "private";
    String defaultField = "default";
    protected String protectedField = "protected";
    public String publicField = "public";

    class InnerClass {
        void accessOuterFields() {
            // Внутренний класс имеет доступ ко ВСЕМ полям внешнего класса
            System.out.println(privateField);    // ✓
            System.out.println(defaultField);    // ✓
            System.out.println(protectedField);  // ✓
            System.out.println(publicField);     // ✓
        }
    }
}
/*
Внутренний класс имеет доступ ко всем (даже private) полям и методам внешнего класса.
Спецификаторы доступа внешнего класса не ограничивают внутренний класс.
 */

//26.3
class OuterClass3 {
    class InnerClass {
        private String innerPrivate = "inner private";
        String innerDefault = "inner default";
        protected String innerProtected = "inner protected";
        public String innerPublic = "inner public";
    }

    void accessInnerFields() {
        InnerClass inner = new InnerClass();

        System.out.println(inner.innerPrivate);   // ✓ доступно (внутри OuterClass3)
        System.out.println(inner.innerDefault);   // ✓ доступно
        System.out.println(inner.innerProtected); // ✓ доступно
        System.out.println(inner.innerPublic);    // ✓ доступно
    }
}

class OtherClass {
    void test() {
        OuterClass3 outer = new OuterClass3();
        OuterClass3.InnerClass inner = outer.new InnerClass();

        // System.out.println(inner.innerPrivate);   // ✗ НЕ доступно (private)
        // System.out.println(inner.innerDefault);   // ✗ НЕ доступно (package-private)
        System.out.println(inner.innerProtected); // ✓ доступно в том же пакете или наследниках
        System.out.println(inner.innerPublic);    // ✓ доступно везде
    }
}
/*
Внешний класс имеет доступ ко всем полям своего внутреннего класса.
Другие классы следуют обычным правилам спецификаторов доступа.
 */