package androidx.compose.foundation.text.input.internal;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C0006Ab;
import defpackage.C3875eM0;
import defpackage.C4901iA2;
import defpackage.ZL0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifier;", "Lhi1;", "LZL0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class LegacyAdaptingPlatformTextInputModifier extends AbstractC4776hi1 {
    public final C0006Ab b;
    public final C3875eM0 c;
    public final C4901iA2 d;

    public LegacyAdaptingPlatformTextInputModifier(C0006Ab c0006Ab, C3875eM0 c3875eM0, C4901iA2 c4901iA2) {
        this.b = c0006Ab;
        this.c = c3875eM0;
        this.d = c4901iA2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return AbstractC2894ag3.b(this.b, legacyAdaptingPlatformTextInputModifier.b) && AbstractC2894ag3.b(this.c, legacyAdaptingPlatformTextInputModifier.c) && AbstractC2894ag3.b(this.d, legacyAdaptingPlatformTextInputModifier.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new ZL0(this.b, this.c, this.d);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        ZL0 zl0 = (ZL0) abstractC2902ai1;
        if (zl0.a0) {
            zl0.b0.g();
            zl0.b0.k(zl0);
        }
        C0006Ab c0006Ab = this.b;
        zl0.b0 = c0006Ab;
        if (zl0.a0) {
            if (c0006Ab.a != null) {
                throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
            }
            c0006Ab.a = zl0;
        }
        zl0.c0 = this.c;
        zl0.d0 = this.d;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.b + ", legacyTextFieldState=" + this.c + ", textFieldSelectionManager=" + this.d + ')';
    }
}
