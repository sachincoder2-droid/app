package defpackage;

import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: we2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8774we2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC4414gN V;
    public final /* synthetic */ C0853Ie2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8774we2(String str, C4682hN c4682hN, C0853Ie2 c0853Ie2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = c4682hN;
        this.W = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8774we2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8774we2 c8774we2 = new C8774we2(this.U, (C4682hN) this.V, this.W, interfaceC4174fU);
        c8774we2.T = obj;
        return c8774we2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        C5911ly1 c5911ly1;
        PU pu;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                nu1 = (Map) obj;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                Map map = (Map) nu1;
                c5911ly1 = map != null ? (C5911ly1) map.get(this.U.toLowerCase(Locale.ROOT)) : null;
                if (c5911ly1 != null) {
                    pu = this.V;
                    if (!((C5181jE0) pu).h0()) {
                        ((C4682hN) pu).j0(c5911ly1.O);
                    }
                }
                return UG2.a;
            }
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(1200L, this) == xu) {
                return xu;
            }
            C0853Ie2 c0853Ie2 = this.W;
            this.T = null;
            this.S = 2;
            obj = C0853Ie2.j(60000L, this, c0853Ie2);
            if (obj == xu) {
                return xu;
            }
            nu1 = (Map) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Map map2 = (Map) nu1;
        if (map2 != null) {
        }
        if (c5911ly1 != null) {
            pu = this.V;
            if (!((C5181jE0) pu).h0()) {
                ((C4682hN) pu).j0(c5911ly1.O);
            }
        }
        return UG2.a;
    }
}
