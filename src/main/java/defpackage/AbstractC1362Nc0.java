package defpackage;

/* JADX INFO: renamed from: Nc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1362Nc0 {
    public static final QE0 a;

    static {
        QE0 qe0;
        try {
            Class.forName("java.nio.file.Files");
            qe0 = new C8010tn1();
        } catch (ClassNotFoundException unused) {
            qe0 = new QE0();
        }
        a = qe0;
        String str = C0516Ey1.P;
        C7057qE0.m(System.getProperty("java.io.tmpdir"), false);
        new C6318nU1(C6318nU1.class.getClassLoader());
    }

    public abstract void a(C0516Ey1 c0516Ey1, C0516Ey1 c0516Ey2);

    public abstract void b(C0516Ey1 c0516Ey1);

    public abstract void c(C0516Ey1 c0516Ey1);

    public final boolean d(C0516Ey1 c0516Ey1) {
        return e(c0516Ey1) != null;
    }

    public abstract Z70 e(C0516Ey1 c0516Ey1);

    public abstract PE0 f(C0516Ey1 c0516Ey1);

    public abstract PE0 g(C0516Ey1 c0516Ey1);

    public abstract InterfaceC6656oj2 h(C0516Ey1 c0516Ey1);
}
