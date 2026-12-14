package defpackage;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class S1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5124j2 T;
    public final /* synthetic */ String U = "/auth/devices";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S1(C5124j2 c5124j2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5124j2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((S1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        S1 s1 = new S1(this.T, interfaceC4174fU);
        s1.S = obj;
        return s1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C8289uq0 c8289uq0 = C5124j2.f;
        C5124j2 c5124j2 = this.T;
        String string = c5124j2.h().getString("access", null);
        if (string == null) {
            return null;
        }
        String str = this.U;
        C5911ly1 c5911ly1C = C5124j2.c(c5124j2, "GET", str, null, string);
        if (c5911ly1C != null && ((Number) c5911ly1C.O).intValue() == 401) {
            String strO = c5124j2.o();
            if (strO == null) {
                return null;
            }
            c5911ly1C = C5124j2.c(c5124j2, "GET", str, null, strO);
        }
        if (c5911ly1C == null) {
            return null;
        }
        int iIntValue = ((Number) c5911ly1C.O).intValue();
        String str2 = (String) c5911ly1C.P;
        if (iIntValue / 100 != 2 || str2 == null) {
            return null;
        }
        try {
            nu1 = new JSONArray(str2);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (JSONArray) (nu1 instanceof NU1 ? null : nu1);
    }
}
