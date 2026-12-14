package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: sW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7663sW extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ PW Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7663sW(PW pw, int i) {
        super(0);
        this.P = i;
        this.Q = pw;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return ((C6147mq1) this.Q.W.getValue()).c;
            default:
                C5343jq1 c5343jq1 = (C5343jq1) this.Q.O;
                String strP = ((C0516Ey1) c5343jq1.d.getValue()).O.p();
                synchronized (C5343jq1.f) {
                    LinkedHashSet linkedHashSet = C5343jq1.e;
                    if (!(!linkedHashSet.contains(strP))) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strP + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    linkedHashSet.add(strP);
                }
                return new C6147mq1((QE0) c5343jq1.a, (C0516Ey1) c5343jq1.d.getValue(), (C1252Ma2) c5343jq1.b.j((C0516Ey1) c5343jq1.d.getValue(), c5343jq1.a), new C5076iq1(c5343jq1, 1));
        }
    }
}
