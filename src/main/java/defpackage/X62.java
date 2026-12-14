package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class X62 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X62(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws IOException {
        X62 x62 = (X62) r((InterfaceC4174fU) obj2, (C3179bk1) obj);
        UG2 ug2 = UG2.a;
        x62.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        X62 x62 = new X62(this.T, interfaceC4174fU);
        x62.S = obj;
        return x62;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws IOException {
        Gg3.i(obj);
        C3179bk1 c3179bk1 = (C3179bk1) this.S;
        C3066bK1 c3066bK1 = S72.v0;
        StringBuilder sb = new StringBuilder();
        String str = this.T;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            string = "91";
        }
        c3179bk1.e(c3066bK1, string);
        return UG2.a;
    }
}
