package defpackage;

/* JADX INFO: renamed from: kX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5524kX {
    public static final InterfaceC2852aY a;

    static {
        String property;
        C6946pp0 c6946pp0;
        int i = AbstractC8563vr2.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            AX ax = AbstractC5651l00.a;
            C6946pp0 c6946pp1 = AbstractC8996xU0.a;
            C6946pp0 c6946pp2 = c6946pp1.S;
            c6946pp0 = !(c6946pp1 instanceof InterfaceC2852aY) ? RunnableC5256jX.W : c6946pp1;
        } else {
            c6946pp0 = RunnableC5256jX.W;
        }
        a = c6946pp0;
    }
}
