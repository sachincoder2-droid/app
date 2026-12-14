package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class NJ0 extends AbstractC2902ai1 implements InterfaceC2722a30 {
    public a b0;

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        this.b0.getClass();
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        this.b0.e();
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        ArrayList arrayList = this.b0.h;
        if (arrayList.size() <= 0) {
            ji0.b();
        } else {
            AbstractC9355yo2.m(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NJ0) && AbstractC2894ag3.b(this.b0, ((NJ0) obj).b0);
    }

    public final int hashCode() {
        return this.b0.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.b0 + ')';
    }
}
