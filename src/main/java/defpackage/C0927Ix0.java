package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: renamed from: Ix0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0927Ix0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ S72 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0927Ix0(int i, int i2, InterfaceC6123mk1 interfaceC6123mk1, S72 s72) {
        super(1);
        this.P = i2;
        this.Q = interfaceC6123mk1;
        this.R = i;
        this.S = s72;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        switch (this.P) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                List list = (List) interfaceC6123mk1.getValue();
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    C0615Fx0 c0615Fx0 = (C0615Fx0) obj2;
                    if (i == this.R) {
                        c0615Fx0 = new C0615Fx0(c0615Fx0.a, c0615Fx0.b, c0615Fx0.c, c0615Fx0.d, c0615Fx0.e, c0615Fx0.f, zBooleanValue);
                    }
                    arrayList.add(c0615Fx0);
                    i = i2;
                }
                AbstractC5297jf3.d(this.S, interfaceC6123mk1, arrayList);
                return UG2.a;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                List list2 = (List) interfaceC6123mk2.getValue();
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list2, 10));
                int i3 = 0;
                for (Object obj3 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    C0265Cn2 c0265Cn2 = (C0265Cn2) obj3;
                    if (i3 == this.R) {
                        c0265Cn2 = new C0265Cn2(c0265Cn2.a, c0265Cn2.b, c0265Cn2.c, c0265Cn2.d, c0265Cn2.e, c0265Cn2.f, zBooleanValue2);
                    }
                    arrayList2.add(c0265Cn2);
                    i3 = i4;
                }
                D63.f(this.S, interfaceC6123mk2, arrayList2);
                return UG2.a;
        }
    }
}
