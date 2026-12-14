package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: loaded from: classes.dex */
public final class NM {
    public static final NM a = new NM();

    public final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, boolean z) {
        if (1.0f > 0.0d) {
            return interfaceC3170bi1.k(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), z));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
