package androidx.compose.foundation;

import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C1063Kf0;
import defpackage.C1703Qj1;
import defpackage.C2527Yh1;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    static {
        new AbstractC4776hi1() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // defpackage.AbstractC4776hi1
            public final AbstractC2902ai1 m() {
                return new C1063Kf0();
            }

            @Override // defpackage.AbstractC4776hi1
            public final /* bridge */ /* synthetic */ void n(AbstractC2902ai1 abstractC2902ai1) {
            }
        };
    }

    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, boolean z, C1703Qj1 c1703Qj1) {
        return interfaceC3170bi1.k(z ? new FocusableElement(c1703Qj1) : C2527Yh1.b);
    }
}
