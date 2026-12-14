package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
public final class OS1 {
    public static final OS1 a = new OS1();

    public final RenderEffect a(NS1 ns1, float f, float f2, int i) {
        return ns1 == null ? RenderEffect.createBlurEffect(f, f2, Aa3.f(i)) : RenderEffect.createBlurEffect(f, f2, ns1.a(), Aa3.f(i));
    }

    public final RenderEffect b(NS1 ns1, long j) {
        return ns1 == null ? RenderEffect.createOffsetEffect(C1935Sp1.e(j), C1935Sp1.f(j)) : RenderEffect.createOffsetEffect(C1935Sp1.e(j), C1935Sp1.f(j), ns1.a());
    }
}
