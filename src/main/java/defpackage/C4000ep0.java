package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.Locale;

/* JADX INFO: renamed from: ep0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4000ep0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4804hp0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4000ep0(C4804hp0 c4804hp0, int i) {
        super(2);
        this.P = i;
        this.Q = c4804hp0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String upperCase;
        UG2 ug2 = UG2.a;
        int iCharCount = 0;
        C4804hp0 c4804hp0 = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C8427vM c8427vM = c4804hp0.d;
                    if (c8427vM != null) {
                        QW1 qw1B = RW1.b(AbstractC0039Aj0.v0);
                        AbstractC1837Rr.a(C4401gJ2.b(AbstractC0039Aj0.w0, C0247Cj0.m, a.b(d.l(C2527Yh1.b, AbstractC0039Aj0.u0), c8427vM.a, qw1B), qw1B), c7639sQ, 0);
                    }
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String str = c4804hp0.a;
                    while (true) {
                        if (iCharCount < str.length()) {
                            int iCodePointAt = str.codePointAt(iCharCount);
                            if (Character.isLetterOrDigit(iCodePointAt)) {
                                upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                            } else {
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                        } else {
                            upperCase = "?";
                        }
                    }
                    String str2 = upperCase;
                    AbstractC6349nb3.a(str2, c4804hp0.c, C0247Cj0.m, EnumC2550Yn0.V, null, null, c7639sQ2, 3072, 48);
                }
                break;
        }
        return ug2;
    }
}
