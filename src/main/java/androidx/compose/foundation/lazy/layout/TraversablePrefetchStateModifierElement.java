package androidx.compose.foundation.lazy.layout;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C3314cF2;
import defpackage.C3332cK0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;", "Lhi1;", "LcF2;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class TraversablePrefetchStateModifierElement extends AbstractC4776hi1 {
    public final C3332cK0 b;

    public TraversablePrefetchStateModifierElement(C3332cK0 c3332cK0) {
        this.b = c3332cK0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && AbstractC2894ag3.b(this.b, ((TraversablePrefetchStateModifierElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C3332cK0 c3332cK0 = this.b;
        C3314cF2 c3314cF2 = new C3314cF2();
        c3314cF2.b0 = c3332cK0;
        return c3314cF2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C3314cF2) abstractC2902ai1).b0 = this.b;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.b + ')';
    }
}
