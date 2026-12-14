package defpackage;

import android.content.Context;
import android.view.View;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class RB0 {
    public static Context a;
    public static Boolean b;
    public static final C1569Pc c = new C1569Pc();

    public static final void a(View view, HI0 hi0) {
        long jT = ((IA0) hi0.k0.c).T(0L);
        int iRound = Math.round(C1935Sp1.e(jT));
        int iRound2 = Math.round(C1935Sp1.f(jT));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }

    public static final void b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException((i != i2 ? AbstractC1329Mu.e(i, i2, "Both size ", " and step ", " must be greater than zero.") : AbstractC1329Mu.g("size ", i, " must be greater than zero.")).toString());
        }
    }

    public static final void c(C2836aU c2836aU) {
        c2836aU.a.setValue(XT.a);
    }

    public static final String d(String str) {
        return AbstractC6079mb1.e("{", AbstractC5868ln2.t0(AbstractC2951au1.g("[^a-z0-9]+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "_"), '_'), "}");
    }
}
