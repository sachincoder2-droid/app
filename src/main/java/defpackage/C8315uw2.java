package defpackage;

import java.util.List;

/* JADX INFO: renamed from: uw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8315uw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public final /* synthetic */ String U;
    public final /* synthetic */ List V;
    public final /* synthetic */ C8322uy1 W;
    public final /* synthetic */ int X;
    public final /* synthetic */ C8322uy1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8315uw2(String str, List list, C8322uy1 c8322uy1, int i, C8322uy1 c8322uy2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = list;
        this.W = c8322uy1;
        this.X = i;
        this.Y = c8322uy2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8315uw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8315uw2(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:1: B:18:0x0042->B:41:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jLongValue;
        C8047tw2 c8047tw2;
        long jLongValue2;
        C8322uy1 c8322uy1;
        int iH;
        List list;
        C5283jd c5283jd;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else if (i == 2) {
                jLongValue = this.S;
                Gg3.i(obj);
                while (this.W.h() < this.U.length()) {
                    c8047tw2 = new C8047tw2(this.U, jLongValue, this.X, this.W);
                    this.S = jLongValue;
                    this.T = 2;
                    if (X53.f(c8047tw2, this) == xu) {
                        return xu;
                    }
                }
                C2248Vp2 c2248Vp2 = C2248Vp2.j0;
                this.T = 3;
                obj = X53.f(c2248Vp2, this);
                if (obj == xu) {
                    return xu;
                }
                jLongValue2 = ((Number) obj).longValue();
            } else if (i == 3) {
                Gg3.i(obj);
                jLongValue2 = ((Number) obj).longValue();
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jLongValue2 = this.S;
                Gg3.i(obj);
            }
            do {
                c8322uy1 = this.Y;
                iH = c8322uy1.h();
                list = this.V;
                if (iH < list.size()) {
                    return UG2.a;
                }
                c5283jd = new C5283jd(jLongValue2, list, c8322uy1, 5);
                this.S = jLongValue2;
                this.T = 4;
            } while (X53.f(c5283jd, this) != xu);
            return xu;
        }
        Gg3.i(obj);
        C2248Vp2 c2248Vp3 = C2248Vp2.i0;
        this.T = 1;
        obj = X53.f(c2248Vp3, this);
        if (obj == xu) {
            return xu;
        }
        jLongValue = ((Number) obj).longValue();
        while (this.W.h() < this.U.length()) {
            c8047tw2 = new C8047tw2(this.U, jLongValue, this.X, this.W);
            this.S = jLongValue;
            this.T = 2;
            if (X53.f(c8047tw2, this) == xu) {
                return xu;
            }
        }
        C2248Vp2 c2248Vp4 = C2248Vp2.j0;
        this.T = 3;
        obj = X53.f(c2248Vp4, this);
        if (obj == xu) {
            return xu;
        }
        jLongValue2 = ((Number) obj).longValue();
        do {
            c8322uy1 = this.Y;
            iH = c8322uy1.h();
            list = this.V;
            if (iH < list.size()) {
                return UG2.a;
            }
            c5283jd = new C5283jd(jLongValue2, list, c8322uy1, 5);
            this.S = jLongValue2;
            this.T = 4;
        } while (X53.f(c5283jd, this) != xu);
        return xu;
    }
}
