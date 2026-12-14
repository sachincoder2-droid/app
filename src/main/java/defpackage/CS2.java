package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CS2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CS2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
    }

    public static final int x(LT1 lt1) {
        try {
            GU1 gu1F = FS2.a().b(lt1).f();
            try {
                int i = gu1F.R;
                AbstractC8254uh3.a(gu1F, null);
                return i;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CS2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CS2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = AbstractC7226qs0.a;
        String str = this.S;
        AbstractC6958ps0 abstractC6958ps0A = AbstractC7226qs0.a(str);
        if (!(abstractC6958ps0A instanceof C6422ns0)) {
            return abstractC6958ps0A instanceof C6690os0 ? new Integer(0) : new Integer(-1);
        }
        KT1 kt1A = FS2.b(str).a();
        kt1A.d("HEAD", null);
        int iX = x(kt1A.a());
        if (200 > iX || iX >= 400) {
            KT1 kt1A2 = FS2.b(str).a();
            kt1A2.c.g("Range", "bytes=0-1023");
            iX = x(kt1A2.a());
            if (iX == 206) {
                iX = 200;
            }
        }
        return new Integer(iX);
    }
}
