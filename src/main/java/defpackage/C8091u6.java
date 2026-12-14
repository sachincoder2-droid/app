package defpackage;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: u6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8091u6 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ H7 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8091u6(H7 h7, int i) {
        super(1);
        this.P = i;
        this.Q = h7;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.n0(new C9474zF2(true, AbstractC2018Tk0.f((String) obj)));
                return UG2.a;
            case 1:
                H7.J(this.Q, (byte[]) obj);
                return UG2.a;
            case 2:
                this.Q.k.j((String) obj);
                return UG2.a;
            case 3:
                H7.J(this.Q, (byte[]) obj);
                return UG2.a;
            case 4:
                return (JSONObject) ((Map) ((C3208br2) this.Q.e.P).getValue()).get((String) obj);
            default:
                this.Q.E0 = ((Number) obj).longValue();
                return UG2.a;
        }
    }
}
