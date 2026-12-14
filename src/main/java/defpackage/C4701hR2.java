package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: hR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4701hR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public Iterator T;
    public int U;
    public final /* synthetic */ C5503kR2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4701hR2(C5503kR2 c5503kR2, String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c5503kR2;
        this.W = str;
        this.X = str2;
        this.Y = str3;
        this.Z = str4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4701hR2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4701hR2(this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jCurrentTimeMillis;
        Iterator it;
        XU xu = XU.O;
        int i = this.U;
        C5503kR2 c5503kR2 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            it = c5503kR2.d.a(jCurrentTimeMillis).iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.S;
            it = this.T;
            Gg3.i(obj);
        }
        while (it.hasNext()) {
            ZQ2 zq2 = (ZQ2) it.next();
            if (jCurrentTimeMillis < zq2.h) {
                long j = zq2.j;
                if (j == 0 || jCurrentTimeMillis - j >= 60000) {
                    YQ2 yq2 = YQ2.NOTIFICATION;
                    YQ2 yq3 = zq2.b;
                    String str = this.Z;
                    String str2 = this.Y;
                    String str3 = this.X;
                    String str4 = this.W;
                    boolean zJ = false;
                    if (yq3 == yq2) {
                        String str5 = zq2.e;
                        if (!(!AbstractC8011tn2.o(str5)) || Yf3.c(str5, str4, str3)) {
                            String str6 = zq2.d;
                            zJ = AbstractC8011tn2.o(str6) ? true : Yf3.j(str6, AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{str2, str}), " ", null, null, null, 62));
                        }
                    }
                    if (zJ) {
                        if (str3 == null) {
                            str3 = str4;
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str == null) {
                            str = "";
                        }
                        String strK = AbstractC1258Mc0.k(str3, " ka notification: ", str2, " — ", AbstractC5868ln2.p0(120, str));
                        this.T = it;
                        this.S = jCurrentTimeMillis;
                        this.U = 1;
                        if (C5503kR2.a(c5503kR2, zq2, strK, this) == xu) {
                            return xu;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return UG2.a;
    }
}
