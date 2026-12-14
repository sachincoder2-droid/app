package androidx.compose.ui.semantics;

import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.T50;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/semantics/EmptySemanticsElement;", "Lhi1;", "LT50;", "ui_release"}, k = 1, mv = {1, 8, 0})
public final class EmptySemanticsElement extends AbstractC4776hi1 {
    public final T50 b;

    public EmptySemanticsElement(T50 t50) {
        this.b = t50;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return this.b;
    }

    @Override // defpackage.AbstractC4776hi1
    public final /* bridge */ /* synthetic */ void n(AbstractC2902ai1 abstractC2902ai1) {
    }
}
