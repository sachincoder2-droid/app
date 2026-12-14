package androidx.compose.foundation;

import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC8032tt;
import defpackage.AbstractC9449z92;
import defpackage.C7744so;
import defpackage.C8427vM;
import defpackage.E92;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Lhi1;", "Lso;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class BackgroundElement extends AbstractC4776hi1 {
    public final long b;
    public final AbstractC8032tt c;
    public final float d;
    public final E92 e;

    public BackgroundElement(long j, AbstractC9449z92 abstractC9449z92, float f, E92 e92, int i) {
        j = (i & 1) != 0 ? C8427vM.h : j;
        abstractC9449z92 = (i & 2) != 0 ? null : abstractC9449z92;
        this.b = j;
        this.c = abstractC9449z92;
        this.d = f;
        this.e = e92;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C8427vM.c(this.b, backgroundElement.b) && AbstractC2894ag3.b(this.c, backgroundElement.c) && this.d == backgroundElement.d && AbstractC2894ag3.b(this.e, backgroundElement.e);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        int iHashCode = Long.hashCode(this.b) * 31;
        AbstractC8032tt abstractC8032tt = this.c;
        return this.e.hashCode() + AbstractC1258Mc0.g(this.d, (iHashCode + (abstractC8032tt != null ? abstractC8032tt.hashCode() : 0)) * 31, 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C7744so c7744so = new C7744so();
        c7744so.b0 = this.b;
        c7744so.c0 = this.c;
        c7744so.d0 = this.d;
        c7744so.e0 = this.e;
        c7744so.f0 = 9205357640488583168L;
        return c7744so;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C7744so c7744so = (C7744so) abstractC2902ai1;
        c7744so.b0 = this.b;
        c7744so.c0 = this.c;
        c7744so.d0 = this.d;
        c7744so.e0 = this.e;
    }
}
