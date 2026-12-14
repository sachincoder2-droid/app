package androidx.compose.ui.layout;

import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C2947at1;
import defpackage.InterfaceC0139Bi0;
import defpackage.Mf3;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/OnSizeChangedModifier;", "Lhi1;", "Lat1;", "ui_release"}, k = 1, mv = {1, 8, 0})
final class OnSizeChangedModifier extends AbstractC4776hi1 {
    public final InterfaceC0139Bi0 b;

    public OnSizeChangedModifier(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.b == ((OnSizeChangedModifier) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.b;
        C2947at1 c2947at1 = new C2947at1();
        c2947at1.b0 = interfaceC0139Bi0;
        c2947at1.c0 = Mf3.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return c2947at1;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C2947at1 c2947at1 = (C2947at1) abstractC2902ai1;
        c2947at1.b0 = this.b;
        c2947at1.c0 = Mf3.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
