package defpackage;

import androidx.compose.foundation.gestures.DraggableElement;

/* JADX INFO: loaded from: classes.dex */
public abstract class O20 {
    public static final N20 a = new N20(3, 0, null);
    public static final N20 b = new N20(3, 1, null);

    public static InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, T20 t20, EnumC1855Rv1 enumC1855Rv1, boolean z, C1703Qj1 c1703Qj1, boolean z2, InterfaceC0659Gi0 interfaceC0659Gi0, boolean z3, int i) {
        return interfaceC3170bi1.k(new DraggableElement(t20, enumC1855Rv1, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : c1703Qj1, (i & 16) != 0 ? false : z2, a, interfaceC0659Gi0, (i & 128) != 0 ? false : z3));
    }
}
