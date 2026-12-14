package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ZE2 {
    public static volatile C3379cW e;
    public final KI2 a;
    public final KI2 b;
    public final AZ1 c;
    public final GI2 d;

    public ZE2(KI2 ki2, KI2 ki3, AZ1 az1, GI2 gi2, C3650dW2 c3650dW2) {
        this.a = ki2;
        this.b = ki3;
        this.c = az1;
        this.d = gi2;
        c3650dW2.getClass();
        c3650dW2.a.execute(new RunnableC1963Sw1(c3650dW2, 25));
    }

    public static ZE2 a() {
        C3379cW c3379cW = e;
        if (c3379cW != null) {
            return (ZE2) c3379cW.T.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (ZE2.class) {
                try {
                    if (e == null) {
                        LW1 lw1 = new LW1(18, false);
                        context.getClass();
                        lw1.P = context;
                        e = lw1.u();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final XE2 c(Z50 z50) {
        Set setSingleton;
        byte[] bytes;
        if (z50 instanceof Z50) {
            ((C1953Su) z50).getClass();
            setSingleton = Collections.unmodifiableSet(C1953Su.d);
        } else {
            setSingleton = Collections.singleton(new B60("proto"));
        }
        C7398rW2 c7398rW2A = C0674Gm.a();
        z50.getClass();
        c7398rW2A.P = "cct";
        C1953Su c1953Su = (C1953Su) z50;
        String str = c1953Su.a;
        String str2 = c1953Su.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = AbstractC1258Mc0.j("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        c7398rW2A.Q = bytes;
        return new XE2(setSingleton, c7398rW2A.e(), this);
    }
}
