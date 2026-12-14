package defpackage;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class C33 {
    public static final C33 d = new C33(0);
    public final C3008b63 a = new C3008b63();
    public boolean b;
    public boolean c;

    public C33() {
    }

    public static int a(R33 r33, Object obj) {
        r33.getClass();
        r33.getClass();
        C3528d33.c(0 << 3);
        if (EnumC5689l73.P == null) {
            Charset charset = AbstractC5674l43.a;
        }
        EnumC6493o73 enumC6493o73 = EnumC6493o73.O;
        throw null;
    }

    public static boolean h(Map.Entry entry) {
        ((R33) entry.getKey()).getClass();
        throw null;
    }

    public static final int i(Map.Entry entry) {
        R33 r33 = (R33) entry.getKey();
        entry.getValue();
        r33.getClass();
        throw null;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C33 clone() {
        C33 c33 = new C33();
        C3008b63 c3008b63 = this.a;
        int i = c3008b63.P;
        for (int i2 = 0; i2 < i; i2++) {
            C3810e63 c3810e63D = c3008b63.d(i2);
            c33.e((R33) c3810e63D.O, c3810e63D.P);
        }
        for (Map.Entry entry : c3008b63.b()) {
            c33.e((R33) entry.getKey(), entry.getValue());
        }
        c33.c = this.c;
        return c33;
    }

    public final Iterator c() {
        C3008b63 c3008b63 = this.a;
        if (c3008b63.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.c ? new MH2(((C9059xi) c3008b63.entrySet()).iterator(), 2) : ((C9059xi) c3008b63.entrySet()).iterator();
    }

    public final void d() {
        if (this.b) {
            return;
        }
        C3008b63 c3008b63 = this.a;
        int i = c3008b63.P;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = c3008b63.d(i2).P;
            if (obj instanceof W33) {
                W33 w33 = (W33) obj;
                w33.getClass();
                C7554s53.c.a(w33.getClass()).a(w33);
                w33.g();
            }
        }
        if (!c3008b63.R) {
            for (int i3 = 0; i3 < c3008b63.P; i3++) {
                ((R33) c3008b63.d(i3).O).getClass();
            }
            Iterator it = c3008b63.b().iterator();
            while (it.hasNext()) {
                ((R33) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        if (!c3008b63.R) {
            c3008b63.Q = c3008b63.Q.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c3008b63.Q);
            c3008b63.T = c3008b63.T.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c3008b63.T);
            c3008b63.R = true;
        }
        this.b = true;
    }

    public final void e(R33 r33, Object obj) {
        r33.getClass();
        Charset charset = AbstractC5674l43.a;
        obj.getClass();
        EnumC5689l73 enumC5689l73 = EnumC5689l73.P;
        EnumC6493o73 enumC6493o73 = EnumC6493o73.O;
        r33.getClass();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C33) {
            return this.a.equals(((C33) obj).a);
        }
        return false;
    }

    public final boolean f() {
        C3008b63 c3008b63 = this.a;
        int i = c3008b63.P;
        for (int i2 = 0; i2 < i; i2++) {
            if (!h(c3008b63.d(i2))) {
                return false;
            }
        }
        Iterator it = c3008b63.b().iterator();
        while (it.hasNext()) {
            if (!h((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void g(Map.Entry entry) {
        R33 r33 = (R33) entry.getKey();
        entry.getValue();
        r33.getClass();
        r33.getClass();
        throw null;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C33(int i) {
        d();
        d();
    }
}
