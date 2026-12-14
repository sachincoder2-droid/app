package androidx.compose.ui.focus;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C0335Df0;
import defpackage.C0543Ff0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusRequesterElement;", "Lhi1;", "LFf0;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class FocusRequesterElement extends AbstractC4776hi1 {
    public final C0335Df0 b;

    public FocusRequesterElement(C0335Df0 c0335Df0) {
        this.b = c0335Df0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && AbstractC2894ag3.b(this.b, ((FocusRequesterElement) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C0543Ff0 c0543Ff0 = new C0543Ff0();
        c0543Ff0.b0 = this.b;
        return c0543Ff0;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C0543Ff0 c0543Ff0 = (C0543Ff0) abstractC2902ai1;
        c0543Ff0.b0.a.n(c0543Ff0);
        C0335Df0 c0335Df0 = this.b;
        c0543Ff0.b0 = c0335Df0;
        c0335Df0.a.c(c0543Ff0);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.b + ')';
    }
}
