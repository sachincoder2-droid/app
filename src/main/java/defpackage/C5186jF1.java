package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: renamed from: jF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5186jF1 implements InterfaceC4116fF1 {
    public static final C5186jF1 a = new C5186jF1();

    @Override // defpackage.InterfaceC4116fF1
    public final boolean a() {
        return true;
    }

    @Override // defpackage.InterfaceC4116fF1
    public final InterfaceC3848eF1 b(View view, boolean z, long j, float f, float f2, boolean z2, GY gy, float f3) {
        if (z) {
            return new C4920iF1(new Magnifier(view));
        }
        long jH0 = gy.h0(j);
        float fC = gy.C(f);
        float fC2 = gy.C(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jH0 != 9205357640488583168L) {
            builder.setSize(AbstractC7404rY0.l(C2088Ub2.d(jH0)), AbstractC7404rY0.l(C2088Ub2.b(jH0)));
        }
        if (!Float.isNaN(fC)) {
            builder.setCornerRadius(fC);
        }
        if (!Float.isNaN(fC2)) {
            builder.setElevation(fC2);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new C4920iF1(builder.build());
    }
}
