package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DQ1 {
    public static final EQ1 a;

    static {
        EQ1 eq1 = null;
        try {
            eq1 = (EQ1) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (eq1 == null) {
            eq1 = new EQ1();
        }
        a = eq1;
    }

    public static C7335rH a(Class cls) {
        a.getClass();
        return new C7335rH(cls);
    }
}
