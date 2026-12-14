package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: renamed from: kt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5621kt extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C4410gM S;
    public int T;
    public final /* synthetic */ C1668Qa2 U;
    public final /* synthetic */ BrowserActivity V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5621kt(C1668Qa2 c1668Qa2, BrowserActivity browserActivity, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c1668Qa2;
        this.V = browserActivity;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5621kt) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5621kt(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C4410gM c4410gM;
        C3064bK c3064bK;
        HK hk;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        BrowserActivity browserActivity = this.V;
        if (i == 0) {
            Gg3.i(obj);
            C1668Qa2 c1668Qa2 = this.U;
            if (c1668Qa2 == null) {
                C2713a11 c2713a11 = C2713a11.a;
                this.T = 1;
                return c2713a11.h(this, browserActivity, this.W) == xu ? xu : ug2;
            }
            c4410gM = new C4410gM(browserActivity.getApplicationContext());
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5353jt c5353jt = new C5353jt(c4410gM, c1668Qa2, null);
            this.S = c4410gM;
            this.T = 2;
            obj = AbstractC5030if3.h(executorC8203uX, c5353jt, this);
            if (obj == xu) {
                return xu;
            }
            c3064bK = (C3064bK) obj;
            if (c3064bK == null) {
                return ug2;
            }
            hk = new HK(browserActivity.getApplicationContext(), c4410gM);
            this.S = null;
            this.T = 3;
            if (hk.g(c3064bK, this) == xu) {
                return xu;
            }
        } else {
            if (i == 1) {
                Gg3.i(obj);
            }
            if (i == 2) {
                c4410gM = this.S;
                Gg3.i(obj);
                c3064bK = (C3064bK) obj;
                if (c3064bK == null) {
                    return ug2;
                }
                hk = new HK(browserActivity.getApplicationContext(), c4410gM);
                this.S = null;
                this.T = 3;
                if (hk.g(c3064bK, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        }
        return ug2;
    }
}
