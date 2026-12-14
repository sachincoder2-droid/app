package androidx.compose.foundation.relocation;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C0490Es;
import defpackage.C0594Fs;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterElement;", "Lhi1;", "LFs;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final class BringIntoViewRequesterElement extends AbstractC4776hi1 {
    public final C0490Es b;

    public BringIntoViewRequesterElement(C0490Es c0490Es) {
        this.b = c0490Es;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BringIntoViewRequesterElement) {
                if (AbstractC2894ag3.b(this.b, ((BringIntoViewRequesterElement) obj).b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C0594Fs c0594Fs = new C0594Fs();
        c0594Fs.b0 = this.b;
        return c0594Fs;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C0594Fs c0594Fs = (C0594Fs) abstractC2902ai1;
        C0490Es c0490Es = c0594Fs.b0;
        if (c0490Es instanceof C0490Es) {
            c0490Es.a.n(c0594Fs);
        }
        C0490Es c0490Es2 = this.b;
        if (c0490Es2 instanceof C0490Es) {
            c0490Es2.a.c(c0594Fs);
        }
        c0594Fs.b0 = c0490Es2;
    }
}
