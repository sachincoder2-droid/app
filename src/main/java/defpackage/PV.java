package defpackage;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract class PV {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, GA2 ga2, C6298nP1 c6298nP1) {
        if (!c6298nP1.i()) {
            int iC = ga2.b.c(c6298nP1.b);
            float f = c6298nP1.d;
            C7994tj1 c7994tj1 = ga2.b;
            int iC2 = c7994tj1.c(f);
            if (iC <= iC2) {
                while (true) {
                    builder.addVisibleLineBounds(ga2.g(iC), c7994tj1.d(iC), ga2.h(iC), c7994tj1.b(iC));
                    if (iC == iC2) {
                        break;
                    }
                    iC++;
                }
            }
        }
        return builder;
    }
}
