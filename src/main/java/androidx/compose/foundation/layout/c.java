package androidx.compose.foundation.layout;

import defpackage.AbstractC2894ag3;
import defpackage.C5772lS;
import defpackage.C8289uq0;
import defpackage.GY;
import defpackage.InterfaceC2253Vr;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC2253Vr {
    public final GY a;
    public final long b;

    public c(long j, GY gy) {
        this.a = gy;
        this.b = j;
    }

    @Override // defpackage.InterfaceC2253Vr
    public final InterfaceC3170bi1 a() {
        return new BoxChildDataElement(C8289uq0.S, true);
    }

    public final float b() {
        long j = this.b;
        if (!C5772lS.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.z0(C5772lS.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return AbstractC2894ag3.b(this.a, cVar.a) && C5772lS.c(this.b, cVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + ((Object) C5772lS.l(this.b)) + ')';
    }
}
