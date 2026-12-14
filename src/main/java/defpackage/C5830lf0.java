package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: renamed from: lf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5830lf0 implements InterfaceC3385cX1, InterfaceC5562kf0 {
    public static final C5830lf0 a = new C5830lf0();

    @Override // defpackage.InterfaceC3385cX1
    public final InterfaceC3170bi1 a(boolean z) {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
