package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: gR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4433gR2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public Iterator T;
    public int U;
    public final /* synthetic */ C5503kR2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4433gR2(C5503kR2 c5503kR2, String str, String str2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c5503kR2;
        this.W = str;
        this.X = str2;
        this.Y = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4433gR2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4433gR2(this.V, this.W, this.X, this.Y, interfaceC4174fU);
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
            if (i != 1 && i != 2) {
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
                    YQ2 yq2 = YQ2.APP_OPENS;
                    String str = this.X;
                    String str2 = this.W;
                    YQ2 yq3 = zq2.b;
                    if (yq3 == yq2 && Yf3.c(zq2.d, str2, str)) {
                        if (str == null) {
                            str = str2;
                        }
                        String strJ = AbstractC3708dj.j(str, " khul gaya");
                        this.T = it;
                        this.S = jCurrentTimeMillis;
                        this.U = 1;
                        if (C5503kR2.a(c5503kR2, zq2, strJ, this) == xu) {
                            return xu;
                        }
                    } else if (yq3 == YQ2.SCREEN_CHANGE && str2 != null && !AbstractC8011tn2.o(str2) && !this.Y) {
                        if (str == null) {
                            str = str2;
                        }
                        String strE = AbstractC6079mb1.e("screen badal gayi — ab ", str, " saamne hai");
                        this.T = it;
                        this.S = jCurrentTimeMillis;
                        this.U = 2;
                        if (C5503kR2.a(c5503kR2, zq2, strE, this) == xu) {
                            return xu;
                        }
                    }
                }
            }
        }
        return UG2.a;
    }
}
