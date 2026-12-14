package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: renamed from: dX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3653dX1 implements InterfaceC3385cX1 {
    public static final C3653dX1 a = new C3653dX1();

    @Override // defpackage.InterfaceC3385cX1
    public final InterfaceC3170bi1 a(boolean z) {
        if (1.0f > 0.0d) {
            return new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z);
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
