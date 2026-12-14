package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K2 implements InterfaceC5485kN0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ K2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        switch (this.O) {
            case 0:
                EnumC3077bN0 enumC3077bN1 = EnumC3077bN0.ON_START;
                C8967xN c8967xN = (C8967xN) this.P;
                LinkedHashMap linkedHashMap = c8967xN.e;
                String str = (String) this.Q;
                if (enumC3077bN1 == enumC3077bN0) {
                    H2 h2 = (H2) this.R;
                    I2 i2 = (I2) this.S;
                    linkedHashMap.put(str, new L2(h2, i2));
                    LinkedHashMap linkedHashMap2 = c8967xN.f;
                    if (linkedHashMap2.containsKey(str)) {
                        Object obj = linkedHashMap2.get(str);
                        linkedHashMap2.remove(str);
                        h2.a(obj);
                    }
                    Bundle bundle = c8967xN.g;
                    G2 g2 = (G2) AbstractC5297jf3.f(str, bundle);
                    if (g2 != null) {
                        bundle.remove(str);
                        h2.a(i2.l(g2.P, g2.O));
                    }
                } else if (EnumC3077bN0.ON_STOP == enumC3077bN0) {
                    linkedHashMap.remove(str);
                } else if (EnumC3077bN0.ON_DESTROY == enumC3077bN0) {
                    c8967xN.d(str);
                }
                break;
            default:
                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                    AbstractC5030if3.f((WU) this.P, null, 0, new C2749a82(null, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.S, (Context) this.Q), 3);
                }
                break;
        }
    }
}
