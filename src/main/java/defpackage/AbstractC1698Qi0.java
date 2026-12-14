package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Qi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1698Qi0 {
    public static final C3639dU a;

    static {
        C7747so2 c7747so2B = F63.b();
        AbstractC5651l00.b.getClass();
        a = AbstractC8746wY2.d(AbstractC1743Qt1.b(c7747so2B, XG2.P.v0(1)));
    }

    public static void a(Context context) {
        AbstractC5030if3.f(a, null, 0, new C1490Oi0(context.getApplicationContext(), null), 3);
    }

    public static void b(Context context, String str) {
        AbstractC5030if3.f(a, null, 0, new C1594Pi0(null, context.getApplicationContext(), str), 3);
    }
}
