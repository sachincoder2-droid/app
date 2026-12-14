package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: renamed from: r73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7296r73 {
    public static final C7592sE0 a = new C7592sE0();
    public static C6986pz0 b;
    public static C6986pz0 c;

    public static final void a(InterfaceC2990b30 interfaceC2990b30, long j, long j2, long j3, float f) {
        InterfaceC3024bA interfaceC3024bAT = interfaceC2990b30.H().t();
        Paint paint = (Paint) AbstractC5808la3.a().b;
        paint.setAntiAlias(true);
        paint.setColor(Qh3.n(j3));
        paint.setMaskFilter(new BlurMaskFilter(f, BlurMaskFilter.Blur.NORMAL));
        Canvas canvas = R9.a;
        ((Q9) interfaceC3024bAT).a.drawRoundRect(C1935Sp1.e(j), C1935Sp1.f(j), C1935Sp1.e(j) + C2088Ub2.d(interfaceC2990b30.d()), C2088Ub2.b(interfaceC2990b30.d()) + C1935Sp1.f(j), LU.b(j2), LU.c(j2), paint);
    }

    public static final long b(float f, long j) {
        return Qh3.a(AbstractC9316yf3.h(C8427vM.h(j) * f, 0.0f, 1.0f), AbstractC9316yf3.h(C8427vM.g(j) * f, 0.0f, 1.0f), AbstractC9316yf3.h(C8427vM.e(j) * f, 0.0f, 1.0f), 1.0f, GM.c);
    }
}
