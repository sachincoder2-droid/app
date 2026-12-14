package androidx.compose.ui.focus;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C0023Af0;
import defpackage.C0231Cf0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusPropertiesElement;", "Lhi1;", "LCf0;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class FocusPropertiesElement extends AbstractC4776hi1 {
    public final C0023Af0 b;

    public FocusPropertiesElement(C0023Af0 c0023Af0) {
        this.b = c0023Af0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && AbstractC2894ag3.b(this.b, ((FocusPropertiesElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C0231Cf0 c0231Cf0 = new C0231Cf0();
        c0231Cf0.b0 = this.b;
        return c0231Cf0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ((C0231Cf0) abstractC2902ai1).b0 = this.b;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.b + ')';
    }
}
