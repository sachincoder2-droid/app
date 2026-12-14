package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: Xw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2481Xw implements RE0, Serializable {
    public transient RE0 O;
    public final Object P;
    public final Class Q;
    public final String R;
    public final String S;
    public final boolean T;

    public AbstractC2481Xw(Object obj, Class cls, String str, String str2, boolean z) {
        this.P = obj;
        this.Q = cls;
        this.R = str;
        this.S = str2;
        this.T = z;
    }

    public abstract RE0 c();

    public final InterfaceC7068qH e() {
        Class cls = this.Q;
        if (cls == null) {
            return null;
        }
        if (!this.T) {
            return DQ1.a(cls);
        }
        DQ1.a.getClass();
        return new C1759Qx1(cls);
    }
}
