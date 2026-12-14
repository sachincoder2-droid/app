package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: dR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3630dR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C5503kR2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3630dR2(String str, C5503kR2 c5503kR2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c5503kR2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3630dR2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3630dR2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int size;
        String string;
        Gg3.i(obj);
        if (AbstractC8011tn2.o(this.S) || AbstractC2894ag3.b(this.S, "*") || AbstractC8011tn2.n(this.S, "all") || AbstractC8011tn2.n(this.S, "sab")) {
            C6039mR2 c6039mR2 = this.T.d;
            synchronized (c6039mR2.b) {
                c6039mR2.b();
                size = c6039mR2.c.size();
                c6039mR2.c.clear();
                c6039mR2.c();
            }
        } else {
            C6039mR2 c6039mR3 = this.T.d;
            String str = this.S;
            synchronized (c6039mR3.b) {
                c6039mR3.b();
                size = 0;
                if (AbstractC8011tn2.o(str)) {
                    string = "";
                } else {
                    StringBuilder sb = new StringBuilder(str.length());
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    int length = lowerCase.length();
                    boolean z = true;
                    for (int i = 0; i < length; i++) {
                        char cCharAt = lowerCase.charAt(i);
                        if (Character.isLetterOrDigit(cCharAt)) {
                            sb.append(cCharAt);
                            z = false;
                        } else if (!z) {
                            sb.append(' ');
                            z = true;
                        }
                    }
                    string = AbstractC5868ln2.s0(sb.toString()).toString();
                }
                if (string.length() != 0) {
                    int size2 = c6039mR3.c.size();
                    AbstractC8159uM.w(c6039mR3.c, new C7419rb2(str, 20), true);
                    size = size2 - c6039mR3.c.size();
                    if (size > 0) {
                        c6039mR3.c();
                    }
                }
            }
        }
        return new Integer(size);
    }
}
