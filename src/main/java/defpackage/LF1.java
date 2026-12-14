package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class LF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MF1 T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ HS2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LF1(MF1 mf1, C5730lH1 c5730lH1, HS2 hs2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mf1;
        this.U = c5730lH1;
        this.V = hs2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LF1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        LF1 lf1 = new LF1(this.T, this.U, this.V, interfaceC4174fU);
        lf1.S = obj;
        return lf1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        MF1 mf1 = this.T;
        int i = mf1.a;
        C5730lH1 c5730lH1 = this.U;
        int i2 = c5730lH1.G;
        UG2 ug2 = UG2.a;
        HS2 hs2 = this.V;
        if (i != i2) {
            try {
                ((C7098qO1) hs2).c(1000, "stale");
            } catch (Throwable unused) {
            }
            return ug2;
        }
        int iIncrementAndGet = c5730lH1.S.incrementAndGet();
        C4682hN c4682hNA = Th3.a();
        Integer numValueOf = Integer.valueOf(iIncrementAndGet);
        ConcurrentHashMap concurrentHashMap = c5730lH1.T;
        concurrentHashMap.put(numValueOf, c4682hNA);
        List list = KH1.a;
        if (((C7098qO1) hs2).j(KH1.p("hello", iIncrementAndGet, new C5911ly1("token", mf1.b), new C5911ly1("app", "5.2.73"), new C5911ly1("since", 0L), new C5911ly1("caps", new JSONArray((Collection) KH1.a))))) {
            AbstractC5030if3.f(c5730lH1.w, null, 0, new WG1(c5730lH1, iIncrementAndGet, c4682hNA, i, null), 3);
        } else {
            concurrentHashMap.remove(Integer.valueOf(iIncrementAndGet));
            c5730lH1.O(0);
        }
        return ug2;
    }
}
