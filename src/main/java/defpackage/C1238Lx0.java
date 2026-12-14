package defpackage;

import java.util.List;
import org.json.JSONException;

/* JADX INFO: renamed from: Lx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1238Lx0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ S72 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1238Lx0(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, S72 s72) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = s72;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                AbstractC5297jf3.d(this.R, interfaceC6123mk1, AbstractC6552oM.d0((C0615Fx0) obj, (List) interfaceC6123mk1.getValue()));
                this.S.setValue(Boolean.FALSE);
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                D63.f(this.R, interfaceC6123mk2, AbstractC6552oM.d0((C0265Cn2) obj, (List) interfaceC6123mk2.getValue()));
                this.S.setValue(Boolean.FALSE);
                break;
        }
        return UG2.a;
    }
}
