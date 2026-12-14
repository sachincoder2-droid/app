package androidx.compose.ui.semantics;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C5137j42;
import defpackage.C7120qU;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC5405k42;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/semantics/ClearAndSetSemanticsElement;", "Lhi1;", "LqU;", "Lk42;", "ui_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ClearAndSetSemanticsElement extends AbstractC4776hi1 implements InterfaceC5405k42 {
    public final InterfaceC0139Bi0 b;

    public ClearAndSetSemanticsElement(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.b = interfaceC0139Bi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClearAndSetSemanticsElement) && AbstractC2894ag3.b(this.b, ((ClearAndSetSemanticsElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.InterfaceC5405k42
    public final C5137j42 l() {
        C5137j42 c5137j42 = new C5137j42();
        c5137j42.P = false;
        c5137j42.Q = true;
        this.b.k(c5137j42);
        return c5137j42;
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C7120qU(false, true, this.b);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C7120qU) abstractC2902ai1).d0 = this.b;
    }

    public final String toString() {
        return "ClearAndSetSemanticsElement(properties=" + this.b + ')';
    }
}
